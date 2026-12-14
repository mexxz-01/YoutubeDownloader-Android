package com.mexxz.youtubedownloader.download

import android.content.Context
import com.mexxz.youtubedownloader.core.AndroidMediaMuxer
import com.mexxz.youtubedownloader.core.DownloadContainer
import com.mexxz.youtubedownloader.core.DownloadStatus
import com.mexxz.youtubedownloader.core.DownloadTask
import com.mexxz.youtubedownloader.core.FileNameTemplate
import com.mexxz.youtubedownloader.core.HistoryRepository
import com.mexxz.youtubedownloader.core.MediaStorageHelper
import com.mexxz.youtubedownloader.core.OkHttpNewPipeDownloader
import com.mexxz.youtubedownloader.core.SettingsRepository
import com.mexxz.youtubedownloader.core.StreamSource
import com.mexxz.youtubedownloader.core.VideoDownloadOption
import com.mexxz.youtubedownloader.core.VideoDownloadResolver
import com.mexxz.youtubedownloader.core.formatBytes
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.ConcurrentHashMap
import kotlin.coroutines.coroutineContext

class DownloadManager(
    private val context: Context,
    private val settingsRepository: SettingsRepository,
    private val historyRepository: HistoryRepository,
    private val httpClient: OkHttpClient
) {
    private val exceptionHandler = CoroutineExceptionHandler { _, _ -> }
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO + exceptionHandler)
    private val activeJobs = ConcurrentHashMap<String, Job>()

    private val _tasks = MutableStateFlow<List<DownloadTask>>(emptyList())
    val tasks: StateFlow<List<DownloadTask>> = _tasks.asStateFlow()

    fun enqueueSingle(
        task: DownloadTask
    ) {
        _tasks.update { listOf(task) + it }
        dispatchQueue()
    }

    fun enqueueBatch(newTasks: List<DownloadTask>) {
        if (newTasks.isEmpty()) return
        _tasks.update { newTasks + it }
        dispatchQueue()
    }

    fun cancel(taskId: String) {
        activeJobs.remove(taskId)?.cancel()
        updateTask(taskId) {
            it.copy(
                status = DownloadStatus.CANCELED,
                statusDetail = "Canceled",
                errorMessage = null
            )
        }
        syncForegroundNotification()
        dispatchQueue()
    }

    fun cancelAll() {
        val ids = _tasks.value
            .filter {
                it.status == DownloadStatus.ENQUEUED ||
                    it.status == DownloadStatus.STARTED ||
                    it.status == DownloadStatus.MUXING
            }
            .map { it.id }
        ids.forEach { id ->
            activeJobs.remove(id)?.cancel()
            updateTask(id) {
                it.copy(
                    status = DownloadStatus.CANCELED,
                    statusDetail = "Canceled",
                    errorMessage = null
                )
            }
        }
        syncForegroundNotification()
    }

    fun retry(taskId: String) {
        val current = _tasks.value.firstOrNull { it.id == taskId } ?: return
        if (current.status == DownloadStatus.STARTED || current.status == DownloadStatus.MUXING) return
        updateTask(taskId) {
            it.copy(
                status = DownloadStatus.ENQUEUED,
                progress = 0f,
                downloadedBytes = 0L,
                statusDetail = "Queued",
                errorMessage = null
            )
        }
        dispatchQueue()
    }

    fun remove(taskId: String) {
        activeJobs.remove(taskId)?.cancel()
        _tasks.update { list -> list.filterNot { it.id == taskId } }
        syncForegroundNotification()
        dispatchQueue()
    }

    fun clearFinished() {
        _tasks.update { list ->
            list.filter {
                it.status == DownloadStatus.ENQUEUED ||
                    it.status == DownloadStatus.STARTED ||
                    it.status == DownloadStatus.MUXING
            }
        }
    }

    fun openTask(task: DownloadTask): Boolean {
        val uri = task.outputUriString ?: return false
        return MediaStorageHelper.openMedia(context, uri, task.container.mimeType)
    }

    fun shareTask(task: DownloadTask): Boolean {
        val uri = task.outputUriString ?: return false
        return MediaStorageHelper.shareMedia(
            context,
            uri,
            task.container.mimeType,
            task.video.title
        )
    }

    @Synchronized
    private fun dispatchQueue() {
        val limit = settingsRepository.settings.value.parallelLimit.coerceIn(1, 5)
        val runningCount = activeJobs.size
        if (runningCount >= limit) return

        val availableSlots = limit - runningCount
        val candidates = _tasks.value
            .filter { it.status == DownloadStatus.ENQUEUED && !activeJobs.containsKey(it.id) }
            .takeLast(availableSlots)
            .reversed()

        for (task in candidates) {
            val job = scope.launch {
                runDownloadTask(task.id)
            }
            activeJobs[task.id] = job
        }
        if (activeJobs.isEmpty()) {
            syncForegroundNotification(force = true)
        }
    }

    private suspend fun runDownloadTask(taskId: String) {
        val tempDir = File(context.cacheDir, "ytdl_tmp_${taskId.take(8)}").apply { mkdirs() }
        try {
            val initialTask = _tasks.value.firstOrNull { it.id == taskId } ?: return
            val settings = settingsRepository.settings.value

            if (settings.shouldSkipExistingFiles &&
                MediaStorageHelper.existsInDownloads(context, initialTask.fileName)
            ) {
                updateTask(taskId) {
                    it.copy(
                        status = DownloadStatus.COMPLETED,
                        progress = 1f,
                        statusDetail = "Skipped (already in Downloads)"
                    )
                }
                return
            }

            updateTask(taskId) {
                it.copy(
                    status = DownloadStatus.STARTED,
                    progress = 0.02f,
                    statusDetail = "Preparing streams..."
                )
            }
            syncForegroundNotification()

            val resolvedDetails = if (initialTask.option == null || initialTask.downloadSubtitles) {
                VideoDownloadResolver.getDownloadDetails(initialTask.video)
            } else null

            val selectedOption: VideoDownloadOption = initialTask.option
                ?: VideoDownloadResolver.selectBestOption(
                    options = resolvedDetails!!.options,
                    container = initialTask.container,
                    preference = initialTask.qualityPreference
                )

            val finalContainer = selectedOption.container
            val finalFileName = if (finalContainer != initialTask.container) {
                FileNameTemplate.apply(
                    template = settings.fileNameTemplate,
                    video = initialTask.video,
                    extension = finalContainer.extension
                )
            } else {
                initialTask.fileName
            }

            updateTask(taskId) {
                it.copy(
                    container = finalContainer,
                    qualityLabel = selectedOption.qualityLabel,
                    fileName = finalFileName,
                    totalBytes = selectedOption.estimatedBytes
                )
            }

            val outputTempFile = File(tempDir, "final.${finalContainer.extension}")

            if (selectedOption.isMuxedAlready) {
                val singleStream = selectedOption.videoStream ?: selectedOption.audioStream
                    ?: error("Stream URL missing.")
                downloadStreamToFile(
                    stream = singleStream,
                    destFile = outputTempFile,
                    onProgress = { downloaded, total ->
                        val frac = if (total > 0) (downloaded.toFloat() / total.toFloat()).coerceIn(0f, 0.96f) else 0.5f
                        updateTask(taskId) {
                            it.copy(
                                status = DownloadStatus.STARTED,
                                progress = frac,
                                downloadedBytes = downloaded,
                                totalBytes = if (total > 0) total else it.totalBytes,
                                statusDetail = if (total > 0) {
                                    "${formatBytes(downloaded)} / ${formatBytes(total)}"
                                } else {
                                    formatBytes(downloaded)
                                }
                            )
                        }
                    }
                )
            } else {
                val vStream = selectedOption.videoStream ?: error("Video stream missing.")
                val aStream = selectedOption.audioStream ?: error("Audio stream missing.")

                val videoTemp = File(tempDir, "video.${vStream.formatSuffix}")
                val audioTemp = File(tempDir, "audio.${aStream.formatSuffix}")

                val estTotal = (vStream.contentLength.coerceAtLeast(0L) +
                    aStream.contentLength.coerceAtLeast(0L))

                downloadStreamToFile(
                    stream = vStream,
                    destFile = videoTemp,
                    onProgress = { downloaded, vTotal ->
                        val vFrac = if (vTotal > 0) downloaded.toFloat() / vTotal.toFloat() else 0.5f
                        updateTask(taskId) {
                            it.copy(
                                status = DownloadStatus.STARTED,
                                progress = (vFrac * 0.68f).coerceIn(0.02f, 0.68f),
                                downloadedBytes = downloaded,
                                totalBytes = if (estTotal > 0) estTotal else vTotal,
                                statusDetail = "Video: ${formatBytes(downloaded)}"
                            )
                        }
                    }
                )

                val vActualSize = videoTemp.length()
                downloadStreamToFile(
                    stream = aStream,
                    destFile = audioTemp,
                    onProgress = { downloaded, aTotal ->
                        val aFrac = if (aTotal > 0) downloaded.toFloat() / aTotal.toFloat() else 0.5f
                        updateTask(taskId) {
                            it.copy(
                                status = DownloadStatus.STARTED,
                                progress = (0.68f + aFrac * 0.20f).coerceIn(0.68f, 0.88f),
                                downloadedBytes = vActualSize + downloaded,
                                totalBytes = vActualSize + (if (aTotal > 0) aTotal else 0L),
                                statusDetail = "Audio: ${formatBytes(downloaded)}"
                            )
                        }
                    }
                )

                updateTask(taskId) {
                    it.copy(
                        status = DownloadStatus.MUXING,
                        progress = 0.89f,
                        statusDetail = "Muxing video & audio..."
                    )
                }
                syncForegroundNotification()

                muxWithFallback(
                    videoTemp = videoTemp,
                    audioTemp = audioTemp,
                    outputTempFile = outputTempFile,
                    container = finalContainer,
                    taskId = taskId
                )
            }

            updateTask(taskId) {
                it.copy(
                    progress = 0.98f,
                    statusDetail = "Saving to Downloads..."
                )
            }

            val saved = MediaStorageHelper.saveToDownloads(
                context = context,
                sourceFile = outputTempFile,
                fileName = finalFileName,
                mimeType = finalContainer.mimeType
            )

            // Optional subtitles sidecar
            if (initialTask.downloadSubtitles && resolvedDetails != null) {
                val sub = resolvedDetails.subtitles.firstOrNull { !it.isAutoGenerated }
                    ?: resolvedDetails.subtitles.firstOrNull()
                if (sub != null) {
                    runCatching {
                        val subFile = File(tempDir, "sub.${sub.extension}")
                        downloadUrlToFile(sub.url, subFile)
                        val stem = finalFileName.substringBeforeLast('.')
                        MediaStorageHelper.saveToDownloads(
                            context = context,
                            sourceFile = subFile,
                            fileName = "$stem.${sub.languageTag}.${sub.extension}",
                            mimeType = "text/plain"
                        )
                    }
                }
            }

            updateTask(taskId) {
                it.copy(
                    status = DownloadStatus.COMPLETED,
                    progress = 1f,
                    statusDetail = "Saved • ${saved.displayPath}",
                    outputUriString = saved.uri.toString(),
                    outputFilePath = saved.rawFilePath,
                    errorMessage = null
                )
            }
            _tasks.value.firstOrNull { it.id == taskId }?.let { historyRepository.record(it) }
            DownloadForegroundService.notifyFinished(
                context = context,
                taskId = taskId,
                title = initialTask.video.title,
                success = true,
                detail = "Saved to ${saved.displayPath}",
                uriString = saved.uri.toString(),
                mimeType = finalContainer.mimeType
            )
        } catch (_: CancellationException) {
            updateTask(taskId) {
                it.copy(
                    status = DownloadStatus.CANCELED,
                    statusDetail = "Canceled"
                )
            }
        } catch (t: Throwable) {
            updateTask(taskId) {
                it.copy(
                    status = DownloadStatus.FAILED,
                    statusDetail = "Failed",
                    errorMessage = t.message ?: "Download failed"
                )
            }
            _tasks.value.firstOrNull { it.id == taskId }?.let { historyRepository.record(it) }
            DownloadForegroundService.notifyFinished(
                context = context,
                taskId = taskId,
                title = _tasks.value.firstOrNull { it.id == taskId }?.video?.title ?: "Download",
                success = false,
                detail = t.message ?: "Download failed",
                uriString = null,
                mimeType = "*/*"
            )
        } finally {
            activeJobs.remove(taskId)
            runCatching { tempDir.deleteRecursively() }
            syncForegroundNotification(force = true)
            dispatchQueue()
        }
    }

    private suspend fun muxWithFallback(
        videoTemp: File,
        audioTemp: File,
        outputTempFile: File,
        container: DownloadContainer,
        taskId: String
    ) {
        AndroidMediaMuxer.mux(
            videoFile = videoTemp,
            audioFile = audioTemp,
            outputFile = outputTempFile,
            container = container,
            onProgress = { frac ->
                updateTask(taskId) {
                    it.copy(
                        status = DownloadStatus.MUXING,
                        progress = (0.89f + frac * 0.09f).coerceIn(0.89f, 0.98f),
                        statusDetail = "Muxing ${(frac * 100).toInt()}%"
                    )
                }
            }
        )
    }

    private suspend fun downloadStreamToFile(
        stream: StreamSource,
        destFile: File,
        onProgress: (downloaded: Long, total: Long) -> Unit
    ) {
        val total = stream.contentLength
        if (total > 0L) {
            // Download in 4MB Range chunks so YouTube never throttles progressive streams
            val chunkSize = 4L * 1024L * 1024L
            var offset = 0L
            FileOutputStream(destFile, false).use { out ->
                while (offset < total) {
                    coroutineContext.ensureActive()
                    val end = minOf(offset + chunkSize - 1L, total - 1L)
                    val req = Request.Builder()
                        .url(stream.url)
                        .header("User-Agent", OkHttpNewPipeDownloader.USER_AGENT)
                        .header("Range", "bytes=$offset-$end")
                        .build()

                    httpClient.newCall(req).execute().use { resp ->
                        if (!resp.isSuccessful && resp.code != 206) {
                            error("HTTP ${resp.code} while downloading media")
                        }
                        val body = resp.body ?: error("Empty HTTP response body")
                        val buffer = ByteArray(32 * 1024)
                        body.byteStream().use { input ->
                            var lastUiTick = System.currentTimeMillis()
                            while (true) {
                                coroutineContext.ensureActive()
                                val read = input.read(buffer)
                                if (read == -1) break
                                out.write(buffer, 0, read)
                                offset += read
                                val now = System.currentTimeMillis()
                                if (now - lastUiTick >= 150L) {
                                    lastUiTick = now
                                    onProgress(offset, total)
                                }
                            }
                        }
                    }
                }
                out.flush()
            }
            onProgress(offset, total)
        } else {
            downloadUrlToFile(stream.url, destFile, onProgress)
        }
    }

    private suspend fun downloadUrlToFile(
        url: String,
        destFile: File,
        onProgress: ((downloaded: Long, total: Long) -> Unit)? = null
    ) {
        val req = Request.Builder()
            .url(url)
            .header("User-Agent", OkHttpNewPipeDownloader.USER_AGENT)
            .build()
        httpClient.newCall(req).execute().use { resp ->
            if (!resp.isSuccessful) error("HTTP ${resp.code} while downloading")
            val body = resp.body ?: error("Empty response body")
            val total = body.contentLength()
            var downloaded = 0L
            val buffer = ByteArray(32 * 1024)
            FileOutputStream(destFile, false).use { out ->
                body.byteStream().use { input ->
                    var lastUiTick = System.currentTimeMillis()
                    while (true) {
                        coroutineContext.ensureActive()
                        val read = input.read(buffer)
                        if (read == -1) break
                        out.write(buffer, 0, read)
                        downloaded += read
                        val now = System.currentTimeMillis()
                        if (onProgress != null && now - lastUiTick >= 150L) {
                            lastUiTick = now
                            onProgress(downloaded, total)
                        }
                    }
                }
                out.flush()
            }
            onProgress?.invoke(downloaded, total)
        }
    }

    private var lastNotificationTick = 0L

    private fun updateTask(taskId: String, transform: (DownloadTask) -> DownloadTask) {
        _tasks.update { list ->
            list.map { if (it.id == taskId) transform(it) else it }
        }
        val now = System.currentTimeMillis()
        if (now - lastNotificationTick >= 600L) {
            syncForegroundNotification(force = false)
        }
    }

    private fun syncForegroundNotification(force: Boolean = true) {
        val now = System.currentTimeMillis()
        if (!force && now - lastNotificationTick < 600L) return
        lastNotificationTick = now

        val active = _tasks.value.filter {
            it.status == DownloadStatus.STARTED || it.status == DownloadStatus.MUXING
        }
        if (active.isEmpty()) {
            DownloadForegroundService.stop(context)
        } else {
            val lead = active.first()
            val pct = (lead.progress * 100f).toInt().coerceIn(0, 100)
            DownloadForegroundService.update(
                context = context,
                activeCount = active.size,
                title = lead.video.title,
                detail = lead.statusDetail,
                progress = pct
            )
        }
    }
}
