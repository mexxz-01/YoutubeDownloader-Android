package com.mexxz.youtubedownloader.ui

import android.content.ClipboardManager
import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.displayCutoutPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.BatteryChargingFull
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.ContentPaste
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.mexxz.youtubedownloader.R
import com.mexxz.youtubedownloader.core.AppSettings
import com.mexxz.youtubedownloader.core.DownloadContainer
import com.mexxz.youtubedownloader.core.DownloadStatus
import com.mexxz.youtubedownloader.core.DownloadTask
import com.mexxz.youtubedownloader.core.ThemeMode
import com.mexxz.youtubedownloader.core.VideoDownloadOption
import com.mexxz.youtubedownloader.core.VideoItem
import com.mexxz.youtubedownloader.core.VideoQualityPreference
import com.mexxz.youtubedownloader.ui.components.AuthSetupDialog
import com.mexxz.youtubedownloader.ui.components.ForceUpdateDialog
import com.mexxz.youtubedownloader.ui.components.MultipleDownloadDialog
import com.mexxz.youtubedownloader.ui.components.SettingsDialog
import com.mexxz.youtubedownloader.ui.components.SingleDownloadDialog
import com.mexxz.youtubedownloader.ui.components.WatermarkBadge
import com.mexxz.youtubedownloader.ui.player.BuiltInPlayerScreen
import com.mexxz.youtubedownloader.ui.theme.CrimsonAccent
import com.mexxz.youtubedownloader.ui.theme.ErrorRed
import com.mexxz.youtubedownloader.ui.theme.IndigoAccent
import com.mexxz.youtubedownloader.ui.theme.SkyCyan
import com.mexxz.youtubedownloader.ui.theme.SuccessGreen
import com.mexxz.youtubedownloader.ui.theme.WarningSky

@Composable
fun AnimatedBrandIcon(
    size: Dp = 48.dp,
    isActive: Boolean = false
) {
    val infinite = rememberInfiniteTransition(label = "brandAnim")
    val spinAngle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = if (isActive) 1800 else 6000,
                easing = LinearEasing
            )
        ),
        label = "spinAngle"
    )
    val breatheScale by infinite.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "breathe"
    )

    Box(
        modifier = Modifier.size(size + 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val r = w * 0.46f
            rotate(degrees = spinAngle, pivot = center) {
                drawArc(
                    brush = Brush.sweepGradient(
                        listOf(
                            Color.Transparent,
                            CrimsonAccent,
                            SkyCyan,
                            Color.Transparent
                        )
                    ),
                    startAngle = 0f,
                    sweepAngle = 240f,
                    useCenter = false,
                    topLeft = Offset(center.x - r, center.y - r),
                    size = Size(r * 2f, r * 2f),
                    style = Stroke(width = 2.6.dp.toPx(), cap = StrokeCap.Round)
                )
            }
        }
        Image(
            painter = painterResource(id = R.drawable.app_logo_badge),
            contentDescription = "YT Video Downloader Icon",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(size)
                .scale(breatheScale)
                .clip(RoundedCornerShape(14.dp))
        )
    }
}

@Composable
fun MainScreen(
    uiState: MainUiState,
    settings: AppSettings,
    tasks: List<DownloadTask>,
    permissionHealth: PermissionHealth,
    onRequestNotificationPermission: () -> Unit,
    onRequestStoragePermission: () -> Unit,
    onRequestBatteryUnrestricted: () -> Unit,
    onQueryChange: (String) -> Unit,
    onSubmitQuery: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenAuth: () -> Unit,
    onDismissDialog: () -> Unit,
    onClearBanner: () -> Unit,
    onStartSingle: (
        VideoItem,
        VideoDownloadOption,
        String,
        Boolean,
        Boolean
    ) -> Unit,
    onStartMultiple: (
        List<VideoItem>,
        DownloadContainer,
        VideoQualityPreference,
        Boolean
    ) -> Unit,
    onCancelTask: (String) -> Unit,
    onRetryTask: (String) -> Unit,
    onRemoveTask: (String) -> Unit,
    onClearFinished: () -> Unit,
    onOpenFile: (DownloadTask) -> Unit,
    onOpenExternally: (DownloadTask) -> Unit,
    onClosePlayer: () -> Unit,
    onShareFile: (DownloadTask) -> Unit,
    onThemeChange: (ThemeMode) -> Unit,
    onParallelChange: (Int) -> Unit,
    onTemplateChange: (String) -> Unit,
    onSkipExistingChange: (Boolean) -> Unit,
    onSubtitlesChange: (Boolean) -> Unit,
    onMetadataChange: (Boolean) -> Unit,
    onSaveAuthCookies: (String) -> Unit,
    onCheckForUpdates: () -> Unit,
    onForceUpdateNow: () -> Unit,
    onExitApp: () -> Unit
) {
    val context = LocalContext.current
    val hasActiveDownload = tasks.any {
        it.status == DownloadStatus.STARTED || it.status == DownloadStatus.MUXING
    }

    // Animated drifting aurora background (Navy-Slate + Crimson + Sky-Cyan)
    val auroraTransition = rememberInfiniteTransition(label = "aurora")
    val drift by auroraTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 7000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "auroraDrift"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val c1 = Offset(size.width * (0.12f + 0.14f * drift), size.height * (0.10f + 0.06f * drift))
            val c2 = Offset(size.width * (0.88f - 0.12f * drift), size.height * (0.36f - 0.08f * drift))
            val c3 = Offset(size.width * (0.45f + 0.10f * drift), size.height * 0.85f)

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(CrimsonAccent.copy(alpha = 0.16f), Color.Transparent),
                    center = c1,
                    radius = size.width * 0.78f
                ),
                radius = size.width * 0.78f,
                center = c1
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(SkyCyan.copy(alpha = 0.13f), Color.Transparent),
                    center = c2,
                    radius = size.width * 0.78f
                ),
                radius = size.width * 0.78f,
                center = c2
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(IndigoAccent.copy(alpha = 0.10f), Color.Transparent),
                    center = c3,
                    radius = size.width * 0.70f
                ),
                radius = size.width * 0.70f,
                center = c3
            )
        }

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                Surface(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
                    tonalElevation = 4.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .displayCutoutPadding()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            AnimatedBrandIcon(
                                size = 46.dp,
                                isActive = hasActiveDownload || uiState.isResolving
                            )
                            Column {
                                Text(
                                    text = "YOUTUBEDOWNLOADER",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        letterSpacing = 0.7.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    Text(
                                        text = "MADE BY MEXXZ",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            letterSpacing = 1.0.sp
                                        ),
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                    Icon(
                                        imageVector = Icons.Rounded.Favorite,
                                        contentDescription = null,
                                        tint = CrimsonAccent,
                                        modifier = Modifier.size(12.dp)
                                    )
                                }
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            IconButton(
                                onClick = onOpenAuth,
                                colors = IconButtonDefaults.iconButtonColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AccountCircle,
                                    contentDescription = "YouTube Auth",
                                    tint = if (settings.authCookies.isNotBlank()) {
                                        SuccessGreen
                                    } else {
                                        MaterialTheme.colorScheme.onSurface
                                    }
                                )
                            }
                            IconButton(
                                onClick = onOpenSettings,
                                colors = IconButtonDefaults.iconButtonColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Settings,
                                    contentDescription = "Settings",
                                    tint = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            },
            bottomBar = {
                Surface(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f),
                    tonalElevation = 4.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = 16.dp, vertical = 9.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "0/Download/ytdownlodeder",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        WatermarkBadge()
                    }
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Spacer(Modifier.height(2.dp))

                // Interactive Permissions Setup Card
                AnimatedVisibility(
                    visible = !permissionHealth.allGranted,
                    enter = fadeIn() + expandVertically(spring(stiffness = Spring.StiffnessMediumLow)),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    PermissionSetupCard(
                        health = permissionHealth,
                        onNotificationsClick = onRequestNotificationPermission,
                        onStorageClick = onRequestStoragePermission,
                        onBatteryClick = onRequestBatteryUnrestricted
                    )
                }

                // Elevated Query Card
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    border = BorderStroke(
                        1.2.dp,
                        Brush.linearGradient(
                            listOf(
                                CrimsonAccent.copy(alpha = 0.65f),
                                SkyCyan.copy(alpha = 0.55f)
                            )
                        )
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .padding(14.dp)
                            .animateContentSize(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = uiState.query,
                            onValueChange = onQueryChange,
                            placeholder = {
                                Text(
                                    "Paste YouTube URL, playlist, @channel, or search...",
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Search,
                                    contentDescription = null,
                                    tint = SkyCyan
                                )
                            },
                            trailingIcon = {
                                if (uiState.query.isNotEmpty()) {
                                    IconButton(onClick = { onQueryChange("") }) {
                                        Icon(
                                            Icons.Rounded.Clear,
                                            contentDescription = "Clear",
                                            tint = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            },
                            maxLines = 4,
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                            keyboardActions = KeyboardActions(onSearch = { onSubmitQuery() }),
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = MaterialTheme.colorScheme.onSurface,
                                unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                                focusedBorderColor = SkyCyan,
                                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                                focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                            ),
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            FilledTonalIconButton(
                                onClick = {
                                    val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
                                    val clipText = cm?.primaryClip?.getItemAt(0)?.coerceToText(context)?.toString()
                                    if (!clipText.isNullOrBlank()) {
                                        onQueryChange(clipText.trim())
                                    }
                                },
                                colors = IconButtonDefaults.filledTonalIconButtonColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                    contentColor = MaterialTheme.colorScheme.onSurface
                                ),
                                modifier = Modifier.size(46.dp)
                            ) {
                                Icon(Icons.Rounded.ContentPaste, contentDescription = "Paste")
                            }

                            Button(
                                onClick = onSubmitQuery,
                                enabled = !uiState.isResolving,
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = CrimsonAccent,
                                    contentColor = Color.White
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(46.dp)
                            ) {
                                if (uiState.isResolving) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(18.dp),
                                        strokeWidth = 2.dp,
                                        color = Color.White
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text("Fetching...", fontWeight = FontWeight.Bold, color = Color.White)
                                } else {
                                    Text("Fetch & Download", fontWeight = FontWeight.ExtraBold, color = Color.White)
                                    Spacer(Modifier.width(6.dp))
                                    Icon(
                                        Icons.AutoMirrored.Rounded.ArrowForward,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Error or status banner
                AnimatedVisibility(
                    visible = uiState.errorMessage != null || uiState.statusBanner != null,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    val isError = uiState.errorMessage != null
                    val msg = uiState.errorMessage ?: uiState.statusBanner.orEmpty()
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (isError) ErrorRed.copy(alpha = 0.20f) else SuccessGreen.copy(alpha = 0.20f),
                        border = BorderStroke(
                            1.dp,
                            if (isError) ErrorRed.copy(alpha = 0.65f) else SuccessGreen.copy(alpha = 0.65f)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = msg,
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(onClick = onClearBanner, modifier = Modifier.size(28.dp)) {
                                Icon(
                                    Icons.Rounded.Clear,
                                    contentDescription = "Dismiss",
                                    modifier = Modifier.size(16.dp),
                                    tint = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                // Queue Header
                if (tasks.isNotEmpty()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Downloads (${tasks.size})",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        if (tasks.any {
                                it.status == DownloadStatus.COMPLETED ||
                                    it.status == DownloadStatus.FAILED ||
                                    it.status == DownloadStatus.CANCELED
                            }
                        ) {
                            TextButton(onClick = onClearFinished) {
                                Icon(
                                    Icons.Rounded.DeleteSweep,
                                    contentDescription = null,
                                    tint = SkyCyan,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text("Clear finished", color = SkyCyan)
                            }
                        }
                    }
                }

                // Download Queue or Animated Empty Card
                if (tasks.isEmpty()) {
                    EmptyDashboardCard(modifier = Modifier.weight(1f))
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(bottom = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(tasks, key = { it.id }) { task ->
                            DownloadTaskCard(
                                task = task,
                                onCancel = { onCancelTask(task.id) },
                                onRetry = { onRetryTask(task.id) },
                                onRemove = { onRemoveTask(task.id) },
                                onOpen = { onOpenFile(task) },
                                onShare = { onShareFile(task) }
                            )
                        }
                    }
                }
            }
        }

        // Fullscreen Built-in MX-style Video & Audio Player Overlay
        AnimatedVisibility(
            visible = uiState.activePlayerTask != null,
            enter = fadeIn(tween(220)) + scaleIn(initialScale = 0.96f),
            exit = fadeOut(tween(180)) + scaleOut(targetScale = 0.96f)
        ) {
            uiState.activePlayerTask?.let { playerTask ->
                BuiltInPlayerScreen(
                    task = playerTask,
                    onClose = onClosePlayer,
                    onOpenExternally = onOpenExternally
                )
            }
        }
    }

    when (val dialog = uiState.activeDialog) {
        is ActiveDialog.SingleSetup -> SingleDownloadDialog(
            details = dialog.details,
            settings = settings,
            onDismiss = onDismissDialog,
            onConfirm = onStartSingle
        )
        is ActiveDialog.MultipleSetup -> MultipleDownloadDialog(
            result = dialog.result,
            settings = settings,
            onDismiss = onDismissDialog,
            onConfirm = onStartMultiple
        )
        ActiveDialog.Settings -> SettingsDialog(
            settings = settings,
            onDismiss = onDismissDialog,
            onThemeChange = onThemeChange,
            onParallelChange = onParallelChange,
            onTemplateChange = onTemplateChange,
            onSkipExistingChange = onSkipExistingChange,
            onSubtitlesChange = onSubtitlesChange,
            onMetadataChange = onMetadataChange,
            onOpenAuth = onOpenAuth,
            onCheckForUpdates = onCheckForUpdates
        )
        ActiveDialog.AuthSetup -> AuthSetupDialog(
            currentCookies = settings.authCookies,
            onDismiss = onDismissDialog,
            onSaveCookies = onSaveAuthCookies
        )
        null -> Unit
    }

    if (uiState.forceUpdate.updateInfo != null) {
        ForceUpdateDialog(
            state = uiState.forceUpdate,
            onUpdateNow = onForceUpdateNow,
            onExitApp = onExitApp
        )
    }
}

@Composable
private fun PermissionSetupCard(
    health: PermissionHealth,
    onNotificationsClick: () -> Unit,
    onStorageClick: () -> Unit,
    onBatteryClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, SkyCyan.copy(alpha = 0.55f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Background & Storage Permissions",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = SkyCyan
            )
            Text(
                text = "Enable these so downloads run nonstop in the background, appear in your notification panel, and save to 0/Download/ytdownlodeder.",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PermissionChip(
                    label = "Notifications",
                    granted = health.notificationsGranted,
                    icon = Icons.Rounded.NotificationsActive,
                    onClick = onNotificationsClick
                )
                PermissionChip(
                    label = "Storage",
                    granted = health.storageGranted,
                    icon = Icons.Rounded.Folder,
                    onClick = onStorageClick
                )
                PermissionChip(
                    label = "Unrestricted Battery",
                    granted = health.batteryUnrestricted,
                    icon = Icons.Rounded.BatteryChargingFull,
                    onClick = onBatteryClick
                )
            }
        }
    }
}

@Composable
private fun PermissionChip(
    label: String,
    granted: Boolean,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = if (granted) SuccessGreen.copy(alpha = 0.22f) else CrimsonAccent.copy(alpha = 0.24f),
        border = BorderStroke(
            1.dp,
            if (granted) SuccessGreen.copy(alpha = 0.7f) else CrimsonAccent.copy(alpha = 0.75f)
        ),
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = if (granted) Icons.Rounded.CheckCircle else icon,
                contentDescription = null,
                tint = if (granted) SuccessGreen else CrimsonAccent,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = if (granted) "$label ✓" else "Allow $label",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun EmptyDashboardCard(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)
            ),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AnimatedBrandIcon(size = 86.dp, isActive = false)
                Text(
                    text = "Ready to Download & Play",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Paste a video link, Shorts URL, playlist, @channel, or search keywords. Videos download in the background to 0/Download/ytdownlodeder and play right inside the built-in MX-style player.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    InfoPill("Built-in Player")
                    InfoPill("MP4 / WEBM")
                    InfoPill("M4A / OPUS")
                    InfoPill("Android 9+")
                }
            }
        }
    }
}

@Composable
private fun InfoPill(text: String) {
    Surface(
        shape = RoundedCornerShape(50),
        color = MaterialTheme.colorScheme.surfaceVariant,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun DownloadTaskCard(
    task: DownloadTask,
    onCancel: () -> Unit,
    onRetry: () -> Unit,
    onRemove: () -> Unit,
    onOpen: () -> Unit,
    onShare: () -> Unit
) {
    val statusColor = when (task.status) {
        DownloadStatus.COMPLETED -> SuccessGreen
        DownloadStatus.FAILED -> ErrorRed
        DownloadStatus.CANCELED -> WarningSky
        DownloadStatus.STARTED, DownloadStatus.MUXING -> SkyCyan
        DownloadStatus.ENQUEUED -> MaterialTheme.colorScheme.onSurfaceVariant
    }

    val animatedProgress by animateFloatAsState(
        targetValue = task.progress.coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = 280, easing = FastOutSlowInEasing),
        label = "downloadProgress"
    )

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .animateContentSize(spring(stiffness = Spring.StiffnessMediumLow))
            .clickable(enabled = task.status == DownloadStatus.COMPLETED && task.outputUriString != null) {
                onOpen()
            }
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(width = 104.dp, height = 60.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    AsyncImage(
                        model = task.video.thumbnailUrl,
                        contentDescription = task.video.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Surface(
                        color = Color(0xCC0F172A),
                        shape = RoundedCornerShape(5.dp),
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(4.dp)
                    ) {
                        Text(
                            text = task.video.formattedDuration,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                        )
                    }
                }

                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(
                        text = task.video.title,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${task.container.extension.uppercase()} • ${task.qualityLabel}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                    Text(
                        text = task.errorMessage ?: task.statusDetail,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = statusColor,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            if (task.status == DownloadStatus.STARTED ||
                task.status == DownloadStatus.MUXING ||
                task.status == DownloadStatus.ENQUEUED
            ) {
                LinearProgressIndicator(
                    progress = { animatedProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(50)),
                    color = statusColor,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = task.fileName,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )

                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    when (task.status) {
                        DownloadStatus.ENQUEUED,
                        DownloadStatus.STARTED,
                        DownloadStatus.MUXING -> {
                            IconButton(onClick = onCancel, modifier = Modifier.size(34.dp)) {
                                Icon(Icons.Rounded.Cancel, contentDescription = "Cancel", tint = ErrorRed, modifier = Modifier.size(20.dp))
                            }
                        }
                        DownloadStatus.COMPLETED -> {
                            if (task.outputUriString != null) {
                                IconButton(
                                    onClick = onOpen,
                                    colors = IconButtonDefaults.iconButtonColors(
                                        containerColor = SuccessGreen.copy(alpha = 0.2f)
                                    ),
                                    modifier = Modifier.size(34.dp)
                                ) {
                                    Icon(Icons.Rounded.PlayArrow, contentDescription = "Play", tint = SuccessGreen, modifier = Modifier.size(22.dp))
                                }
                                IconButton(onClick = onShare, modifier = Modifier.size(34.dp)) {
                                    Icon(Icons.Rounded.Share, contentDescription = "Share", tint = SkyCyan, modifier = Modifier.size(18.dp))
                                }
                            }
                            IconButton(onClick = onRemove, modifier = Modifier.size(34.dp)) {
                                Icon(
                                    Icons.Rounded.DeleteOutline,
                                    contentDescription = "Remove",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        DownloadStatus.FAILED,
                        DownloadStatus.CANCELED -> {
                            IconButton(onClick = onRetry, modifier = Modifier.size(34.dp)) {
                                Icon(Icons.Rounded.Refresh, contentDescription = "Retry", tint = SkyCyan, modifier = Modifier.size(20.dp))
                            }
                            IconButton(onClick = onRemove, modifier = Modifier.size(34.dp)) {
                                Icon(
                                    Icons.Rounded.DeleteOutline,
                                    contentDescription = "Remove",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
