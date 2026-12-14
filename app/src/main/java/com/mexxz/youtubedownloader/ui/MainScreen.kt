package com.mexxz.youtubedownloader.ui

import android.content.ClipboardManager
import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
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
import com.mexxz.youtubedownloader.ui.theme.AmberGoldBright
import com.mexxz.youtubedownloader.ui.theme.CrimsonAccent
import com.mexxz.youtubedownloader.ui.theme.ErrorRed
import com.mexxz.youtubedownloader.ui.theme.SuccessGreen
import com.mexxz.youtubedownloader.ui.theme.WarningAmber

@Composable
fun AnimatedBrandIcon(
    size: Dp = 44.dp,
    isActive: Boolean = false
) {
    val infinite = rememberInfiniteTransition(label = "brandIcon")
    val orbitAngle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = if (isActive) 2200 else 7500,
                easing = LinearEasing
            )
        ),
        label = "orbitAngle"
    )
    val arrowBob by infinite.animateFloat(
        initialValue = -1.8f,
        targetValue = 2.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 950, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "arrowBob"
    )
    val glowAlpha by infinite.animateFloat(
        initialValue = 0.28f,
        targetValue = 0.55f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowAlpha"
    )

    Box(
        modifier = Modifier
            .size(size)
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0xFF0D0F14)),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            val cx = w / 2f
            val cy = h / 2f

            // Ambient neon glow
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        CrimsonAccent.copy(alpha = glowAlpha),
                        AmberGoldBright.copy(alpha = glowAlpha * 0.35f),
                        Color.Transparent
                    ),
                    center = Offset(cx, cy),
                    radius = w * 0.52f
                ),
                radius = w * 0.52f,
                center = Offset(cx, cy)
            )

            // Smooth rotating outer energy halo
            val haloR = w * 0.42f
            rotate(degrees = orbitAngle, pivot = Offset(cx, cy)) {
                drawArc(
                    brush = Brush.sweepGradient(
                        listOf(
                            Color.Transparent,
                            CrimsonAccent.copy(alpha = 0.75f),
                            AmberGoldBright.copy(alpha = 0.85f),
                            Color.Transparent
                        )
                    ),
                    startAngle = 0f,
                    sweepAngle = 220f,
                    useCenter = false,
                    topLeft = Offset(cx - haloR, cy - haloR),
                    size = Size(haloR * 2f, haloR * 2f),
                    style = Stroke(width = w * 0.036f, cap = StrokeCap.Round)
                )
            }

            // Sleek black YouTube pill badge with brushed-titanium rim
            val hw = w * 0.34f
            val hh = h * 0.24f
            val bulgeY = hh * 0.09f
            val bulgeX = hw * 0.045f
            val c = 0.28f
            val ytPill = Path().apply {
                moveTo(cx, cy - hh - bulgeY)
                cubicTo(cx + hw * (1 - c), cy - hh - bulgeY, cx + hw + bulgeX * 0.3f, cy - hh + hh * 0.08f, cx + hw + bulgeX, cy)
                cubicTo(cx + hw + bulgeX * 0.3f, cy + hh - hh * 0.08f, cx + hw * (1 - c), cy + hh + bulgeY, cx, cy + hh + bulgeY)
                cubicTo(cx - hw * (1 - c), cy + hh + bulgeY, cx - hw - bulgeX * 0.3f, cy + hh - hh * 0.08f, cx - hw - bulgeX, cy)
                cubicTo(cx - hw - bulgeX * 0.3f, cy - hh + hh * 0.08f, cx - hw * (1 - c), cy - hh - bulgeY, cx, cy - hh - bulgeY)
                close()
            }
            drawPath(
                path = ytPill,
                brush = Brush.linearGradient(listOf(Color(0xFF1F232C), Color(0xFF0A0B0F)))
            )
            drawPath(
                path = ytPill,
                brush = Brush.linearGradient(
                    listOf(Color(0xFFD8DEE9).copy(alpha = 0.72f), Color(0xFF4C566A).copy(alpha = 0.55f))
                ),
                style = Stroke(width = w * 0.032f, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )

            // Smooth bobbing white download arrow inside black YT badge
            val bobPx = arrowBob * (h / 48f)
            val stemTop = cy - h * 0.11f + bobPx
            val tipY = cy + h * 0.055f + bobPx
            val strokePx = w * 0.064f

            drawLine(
                color = Color.White,
                start = Offset(cx, stemTop),
                end = Offset(cx, tipY),
                strokeWidth = strokePx,
                cap = StrokeCap.Round
            )
            val wingY = cy - h * 0.02f + bobPx
            val wingX = w * 0.095f
            val chevron = Path().apply {
                moveTo(cx - wingX, wingY)
                lineTo(cx, tipY)
                lineTo(cx + wingX, wingY)
            }
            drawPath(
                path = chevron,
                color = Color.White,
                style = Stroke(
                    width = strokePx,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )

            // Glowing amber tray arc
            val arcW = w * 0.24f
            drawArc(
                color = AmberGoldBright,
                startAngle = 20f,
                sweepAngle = 140f,
                useCenter = false,
                topLeft = Offset(cx - arcW / 2f, cy + h * 0.045f),
                size = Size(arcW, h * 0.12f),
                style = Stroke(width = w * 0.046f, cap = StrokeCap.Round)
            )
        }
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

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Aesthetic studio ambient glow behind content
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(CrimsonAccent.copy(alpha = 0.09f), Color.Transparent),
                    center = Offset(size.width * 0.14f, size.height * 0.10f),
                    radius = size.width * 0.72f
                ),
                radius = size.width * 0.72f,
                center = Offset(size.width * 0.14f, size.height * 0.10f)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(AmberGoldBright.copy(alpha = 0.08f), Color.Transparent),
                    center = Offset(size.width * 0.88f, size.height * 0.34f),
                    radius = size.width * 0.75f
                ),
                radius = size.width * 0.75f,
                center = Offset(size.width * 0.88f, size.height * 0.34f)
            )
        }

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                Surface(
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                    tonalElevation = 2.dp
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
                                    text = "YoutubeDownloader",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        letterSpacing = 0.2.sp
                                    )
                                )
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = "MADE BY MEXXZ",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            letterSpacing = 0.9.sp
                                        ),
                                        color = MaterialTheme.colorScheme.primary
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

                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            IconButton(
                                onClick = onOpenAuth,
                                colors = IconButtonDefaults.iconButtonColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AccountCircle,
                                    contentDescription = "YouTube Auth",
                                    tint = if (settings.authCookies.isNotBlank()) {
                                        SuccessGreen
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                )
                            }
                            IconButton(
                                onClick = onOpenSettings,
                                colors = IconButtonDefaults.iconButtonColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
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
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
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
                            style = MaterialTheme.typography.labelSmall,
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

                // Interactive Permissions Setup Card (collapses once all 3 granted)
                AnimatedVisibility(
                    visible = !permissionHealth.allGranted,
                    enter = fadeIn() + expandVertically(),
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
                        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)
                    ),
                    border = BorderStroke(
                        1.dp,
                        Brush.linearGradient(
                            listOf(
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.40f),
                                CrimsonAccent.copy(alpha = 0.26f)
                            )
                        )
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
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
                                Text("Paste YouTube URL, playlist, @channel, or search...")
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Search,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            },
                            trailingIcon = {
                                if (uiState.query.isNotEmpty()) {
                                    IconButton(onClick = { onQueryChange("") }) {
                                        Icon(Icons.Rounded.Clear, contentDescription = "Clear")
                                    }
                                }
                            },
                            maxLines = 4,
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                            keyboardActions = KeyboardActions(onSearch = { onSubmitQuery() }),
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)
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
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant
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
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(46.dp)
                            ) {
                                if (uiState.isResolving) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(18.dp),
                                        strokeWidth = 2.dp,
                                        color = MaterialTheme.colorScheme.onPrimary
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text("Fetching...", fontWeight = FontWeight.Bold)
                                } else {
                                    Text("Fetch & Download", fontWeight = FontWeight.ExtraBold)
                                    Spacer(Modifier.width(6.dp))
                                    Icon(
                                        Icons.AutoMirrored.Rounded.ArrowForward,
                                        contentDescription = null,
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
                        color = if (isError) ErrorRed.copy(alpha = 0.14f) else SuccessGreen.copy(alpha = 0.14f),
                        border = BorderStroke(
                            1.dp,
                            if (isError) ErrorRed.copy(alpha = 0.4f) else SuccessGreen.copy(alpha = 0.4f)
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
                                style = MaterialTheme.typography.bodySmall,
                                color = if (isError) ErrorRed else SuccessGreen,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(onClick = onClearBanner, modifier = Modifier.size(28.dp)) {
                                Icon(
                                    Icons.Rounded.Clear,
                                    contentDescription = "Dismiss",
                                    modifier = Modifier.size(16.dp),
                                    tint = if (isError) ErrorRed else SuccessGreen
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
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                        )
                        if (tasks.any {
                                it.status == DownloadStatus.COMPLETED ||
                                    it.status == DownloadStatus.FAILED ||
                                    it.status == DownloadStatus.CANCELED
                            }
                        ) {
                            TextButton(onClick = onClearFinished) {
                                Icon(Icons.Rounded.DeleteSweep, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Clear finished")
                            }
                        }
                    }
                }

                // Download Queue or Aesthetic Empty Card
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
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.78f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Background & Storage Permissions",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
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
        color = if (granted) SuccessGreen.copy(alpha = 0.14f) else CrimsonAccent.copy(alpha = 0.15f),
        border = BorderStroke(
            1.dp,
            if (granted) SuccessGreen.copy(alpha = 0.45f) else CrimsonAccent.copy(alpha = 0.50f)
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
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = if (granted) SuccessGreen else MaterialTheme.colorScheme.onSurface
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
                containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)
            ),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(26.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AnimatedBrandIcon(size = 72.dp, isActive = false)
                Text(
                    text = "Ready to Download",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold)
                )
                Text(
                    text = "Paste a video link, Shorts URL, playlist, @channel, or search keywords. Downloads run in the background with live notification progress and save straight to 0/Download/ytdownlodeder.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    InfoPill("MP4 / WEBM")
                    InfoPill("M4A / OPUS")
                    InfoPill("Background Service")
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
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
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
        DownloadStatus.CANCELED -> WarningAmber
        DownloadStatus.STARTED, DownloadStatus.MUXING -> MaterialTheme.colorScheme.primary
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
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.42f)),
        modifier = Modifier.animateContentSize()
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
                        .size(width = 100.dp, height = 58.dp)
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
                        color = Color.Black.copy(alpha = 0.75f),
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
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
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

                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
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
                                IconButton(onClick = onOpen, modifier = Modifier.size(34.dp)) {
                                    Icon(Icons.Rounded.PlayArrow, contentDescription = "Open", tint = SuccessGreen, modifier = Modifier.size(22.dp))
                                }
                                IconButton(onClick = onShare, modifier = Modifier.size(34.dp)) {
                                    Icon(Icons.Rounded.Share, contentDescription = "Share", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                                }
                            }
                            IconButton(onClick = onRemove, modifier = Modifier.size(34.dp)) {
                                Icon(Icons.Rounded.DeleteOutline, contentDescription = "Remove", modifier = Modifier.size(18.dp))
                            }
                        }
                        DownloadStatus.FAILED,
                        DownloadStatus.CANCELED -> {
                            IconButton(onClick = onRetry, modifier = Modifier.size(34.dp)) {
                                Icon(Icons.Rounded.Refresh, contentDescription = "Retry", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                            }
                            IconButton(onClick = onRemove, modifier = Modifier.size(34.dp)) {
                                Icon(Icons.Rounded.DeleteOutline, contentDescription = "Remove", modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}
