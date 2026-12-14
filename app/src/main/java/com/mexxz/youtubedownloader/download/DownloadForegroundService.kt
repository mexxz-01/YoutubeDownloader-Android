package com.mexxz.youtubedownloader.download

import android.app.Notification
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.net.Uri
import android.os.Build
import android.os.IBinder
import android.os.PowerManager
import androidx.core.app.NotificationCompat
import com.mexxz.youtubedownloader.MainActivity
import com.mexxz.youtubedownloader.R
import com.mexxz.youtubedownloader.YoutubeDownloaderApp

class DownloadForegroundService : Service() {

    private var wakeLock: PowerManager.WakeLock? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_CANCEL_ALL -> {
                (application as? YoutubeDownloaderApp)?.downloadManager?.cancelAll()
                releaseWakeLock()
                stopForeground(STOP_FOREGROUND_REMOVE)
                stopSelf()
                return START_NOT_STICKY
            }
            ACTION_STOP -> {
                releaseWakeLock()
                stopForeground(STOP_FOREGROUND_REMOVE)
                stopSelf()
                return START_NOT_STICKY
            }
            else -> {
                acquireWakeLock()
                val activeCount = intent?.getIntExtra(EXTRA_ACTIVE_COUNT, 1) ?: 1
                val title = intent?.getStringExtra(EXTRA_TITLE) ?: "Downloading media..."
                val detail = intent?.getStringExtra(EXTRA_DETAIL) ?: "Working in background..."
                val progress = intent?.getIntExtra(EXTRA_PROGRESS, -1) ?: -1
                val notification = buildProgressNotification(title, detail, activeCount, progress)
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    startForeground(
                        NOTIFICATION_ID,
                        notification,
                        ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC
                    )
                } else {
                    startForeground(NOTIFICATION_ID, notification)
                }
            }
        }
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        releaseWakeLock()
        super.onDestroy()
    }

    private fun acquireWakeLock() {
        if (wakeLock?.isHeld == true) return
        val pm = getSystemService(PowerManager::class.java) ?: return
        wakeLock = pm.newWakeLock(
            PowerManager.PARTIAL_WAKE_LOCK,
            "YoutubeDownloader:BackgroundDownload"
        ).apply {
            setReferenceCounted(false)
            acquire(30 * 60 * 1000L)
        }
    }

    private fun releaseWakeLock() {
        runCatching {
            if (wakeLock?.isHeld == true) {
                wakeLock?.release()
            }
        }
        wakeLock = null
    }

    private fun buildProgressNotification(
        title: String,
        detail: String,
        activeCount: Int,
        progress: Int
    ): Notification {
        val openIntent = PendingIntent.getActivity(
            this,
            0,
            Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
            },
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val cancelIntent = PendingIntent.getService(
            this,
            1,
            Intent(this, DownloadForegroundService::class.java).apply {
                action = ACTION_CANCEL_ALL
            },
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val contentText = buildString {
            if (activeCount > 1) append("[$activeCount active] ")
            append(detail)
            if (progress in 0..100) append(" • $progress%")
        }

        return NotificationCompat.Builder(this, YoutubeDownloaderApp.DOWNLOAD_CHANNEL_ID)
            .setSmallIcon(android.R.drawable.stat_sys_download)
            .setContentTitle(title)
            .setContentText(contentText)
            .setSubText(getString(R.string.watermark_text))
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setContentIntent(openIntent)
            .addAction(android.R.drawable.ic_menu_close_clear_cancel, "Cancel", cancelIntent)
            .apply {
                if (progress in 0..100) {
                    setProgress(100, progress, false)
                } else {
                    setProgress(0, 0, true)
                }
            }
            .build()
    }

    companion object {
        private const val NOTIFICATION_ID = 4109
        private const val ACTION_START_OR_UPDATE = "com.mexxz.youtubedownloader.ACTION_UPDATE_FG"
        private const val ACTION_STOP = "com.mexxz.youtubedownloader.ACTION_STOP_FG"
        private const val ACTION_CANCEL_ALL = "com.mexxz.youtubedownloader.ACTION_CANCEL_ALL"
        private const val EXTRA_ACTIVE_COUNT = "active_count"
        private const val EXTRA_TITLE = "title"
        private const val EXTRA_DETAIL = "detail"
        private const val EXTRA_PROGRESS = "progress"

        fun update(
            context: Context,
            activeCount: Int,
            title: String,
            detail: String,
            progress: Int
        ) {
            val intent = Intent(context, DownloadForegroundService::class.java).apply {
                action = ACTION_START_OR_UPDATE
                putExtra(EXTRA_ACTIVE_COUNT, activeCount)
                putExtra(EXTRA_TITLE, title)
                putExtra(EXTRA_DETAIL, detail)
                putExtra(EXTRA_PROGRESS, progress)
            }
            runCatching {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    context.startForegroundService(intent)
                } else {
                    context.startService(intent)
                }
            }
        }

        fun stop(context: Context) {
            val intent = Intent(context, DownloadForegroundService::class.java).apply {
                action = ACTION_STOP
            }
            runCatching { context.startService(intent) }
        }

        fun notifyFinished(
            context: Context,
            taskId: String,
            title: String,
            success: Boolean,
            detail: String,
            uriString: String?,
            mimeType: String
        ) {
            runCatching {
                val nm = context.getSystemService(NotificationManager::class.java) ?: return
                val tapIntent = if (success && !uriString.isNullOrBlank()) {
                    Intent(Intent.ACTION_VIEW).apply {
                        setDataAndType(Uri.parse(uriString), mimeType)
                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                } else {
                    Intent(context, MainActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
                    }
                }
                val pending = PendingIntent.getActivity(
                    context,
                    taskId.hashCode(),
                    tapIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                val notif = NotificationCompat.Builder(context, YoutubeDownloaderApp.COMPLETED_CHANNEL_ID)
                    .setSmallIcon(
                        if (success) android.R.drawable.stat_sys_download_done
                        else android.R.drawable.stat_notify_error
                    )
                    .setContentTitle(if (success) "Saved: $title" else "Failed: $title")
                    .setContentText(detail)
                    .setSubText(context.getString(R.string.watermark_text))
                    .setAutoCancel(true)
                    .setContentIntent(pending)
                    .build()
                nm.notify(taskId.hashCode(), notif)
            }
        }

        fun notifyUpdateAvailable(context: Context, version: String, apkName: String) {
            runCatching {
                val nm = context.getSystemService(NotificationManager::class.java) ?: return
                val tapIntent = Intent(context, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
                }
                val pending = PendingIntent.getActivity(
                    context,
                    9921,
                    tapIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                val notif = NotificationCompat.Builder(context, YoutubeDownloaderApp.COMPLETED_CHANNEL_ID)
                    .setSmallIcon(android.R.drawable.stat_sys_download)
                    .setContentTitle("New Update Found: v$version")
                    .setContentText("Tap to download & install $apkName")
                    .setSubText(context.getString(R.string.watermark_text))
                    .setAutoCancel(true)
                    .setContentIntent(pending)
                    .build()
                nm.notify(9921, notif)
            }
        }
    }
}
