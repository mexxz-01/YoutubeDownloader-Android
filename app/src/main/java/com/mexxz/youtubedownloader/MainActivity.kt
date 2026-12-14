package com.mexxz.youtubedownloader

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.core.content.ContextCompat
import com.mexxz.youtubedownloader.ui.MainScreen
import com.mexxz.youtubedownloader.ui.MainViewModel
import com.mexxz.youtubedownloader.ui.theme.YoutubeDownloaderTheme

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { _ -> }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        requestRequiredPermissions()
        handleIncomingIntent(intent)

        setContent {
            val settings by viewModel.settings.collectAsState()
            val uiState by viewModel.uiState.collectAsState()
            val tasks by viewModel.tasks.collectAsState()

            YoutubeDownloaderTheme(themeMode = settings.themeMode) {
                MainScreen(
                    uiState = uiState,
                    settings = settings,
                    tasks = tasks,
                    onQueryChange = viewModel::updateQuery,
                    onSubmitQuery = { viewModel.submitQuery() },
                    onOpenSettings = viewModel::openSettings,
                    onOpenAuth = viewModel::openAuthSetup,
                    onDismissDialog = viewModel::dismissDialog,
                    onClearBanner = viewModel::clearBanner,
                    onStartSingle = viewModel::startSingleDownload,
                    onStartMultiple = viewModel::startMultipleDownloads,
                    onCancelTask = viewModel::cancelTask,
                    onRetryTask = viewModel::retryTask,
                    onRemoveTask = viewModel::removeTask,
                    onClearFinished = viewModel::clearFinishedTasks,
                    onOpenFile = viewModel::openDownloadedFile,
                    onShareFile = viewModel::shareDownloadedFile,
                    onThemeChange = viewModel::updateThemeMode,
                    onParallelChange = viewModel::updateParallelLimit,
                    onTemplateChange = viewModel::updateFileNameTemplate,
                    onSkipExistingChange = viewModel::updateSkipExisting,
                    onSubtitlesChange = viewModel::updateDefaultSubtitles,
                    onMetadataChange = viewModel::updateDefaultMetadata,
                    onSaveAuthCookies = viewModel::saveAuthCookies
                )
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleIncomingIntent(intent)
    }

    private fun handleIncomingIntent(intent: Intent?) {
        if (intent == null) return
        val incoming = when (intent.action) {
            Intent.ACTION_SEND -> intent.getStringExtra(Intent.EXTRA_TEXT)
            Intent.ACTION_VIEW -> intent.dataString
            else -> null
        }?.trim()

        if (!incoming.isNullOrEmpty()) {
            viewModel.submitQuery(incoming)
        }
    }

    private fun requestRequiredPermissions() {
        val needed = mutableListOf<String>()
        // Android 9 (API 28) requires WRITE_EXTERNAL_STORAGE for public Downloads access
        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.P) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.WRITE_EXTERNAL_STORAGE
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                needed += Manifest.permission.WRITE_EXTERNAL_STORAGE
            }
        }
        // Android 13+ (API 33+) requires POST_NOTIFICATIONS for foreground download notification
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                needed += Manifest.permission.POST_NOTIFICATIONS
            }
        }
        if (needed.isNotEmpty()) {
            permissionLauncher.launch(needed.toTypedArray())
        }
    }
}
