package com.mexxz.youtubedownloader

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import com.mexxz.youtubedownloader.core.OkHttpNewPipeDownloader
import com.mexxz.youtubedownloader.core.SettingsRepository
import com.mexxz.youtubedownloader.download.DownloadManager
import org.schabi.newpipe.extractor.NewPipe
import org.schabi.newpipe.extractor.localization.Localization

class YoutubeDownloaderApp : Application() {

    lateinit var settingsRepository: SettingsRepository
        private set

    lateinit var downloader: OkHttpNewPipeDownloader
        private set

    lateinit var downloadManager: DownloadManager
        private set

    override fun onCreate() {
        super.onCreate()
        settingsRepository = SettingsRepository(this)
        downloader = OkHttpNewPipeDownloader { settingsRepository.settings.value.authCookies }
        NewPipe.init(downloader, Localization.DEFAULT)

        createNotificationChannel()
        downloadManager = DownloadManager(
            context = this,
            settingsRepository = settingsRepository,
            httpClient = downloader.client
        )
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                DOWNLOAD_CHANNEL_ID,
                getString(R.string.download_channel_name),
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = getString(R.string.download_channel_desc)
                setShowBadge(false)
            }
            val nm = getSystemService(NotificationManager::class.java)
            nm?.createNotificationChannel(channel)
        }
    }

    companion object {
        const val DOWNLOAD_CHANNEL_ID = "ytdl_downloads"
    }
}
