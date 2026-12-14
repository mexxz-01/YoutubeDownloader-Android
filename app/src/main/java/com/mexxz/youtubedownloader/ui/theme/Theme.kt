package com.mexxz.youtubedownloader.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.mexxz.youtubedownloader.core.ThemeMode

val AmberGold = Color(0xFFF9A825)
val AmberGoldBright = Color(0xFFFBBF24)
val CrimsonAccent = Color(0xFFFF3358)
val CharcoalSurface = Color(0xFF161922)
val CharcoalCard = Color(0xFF1E222E)
val CharcoalBg = Color(0xFF0D0F14)
val SuccessGreen = Color(0xFF22C55E)
val WarningAmber = Color(0xFFF59E0B)
val ErrorRed = Color(0xFFEF4444)

private val DarkColors = darkColorScheme(
    primary = AmberGoldBright,
    onPrimary = Color(0xFF1C1600),
    primaryContainer = Color(0xFF473300),
    onPrimaryContainer = Color(0xFFFFDF8E),
    secondary = CrimsonAccent,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF561224),
    onSecondaryContainer = Color(0xFFFFD9DF),
    tertiary = Color(0xFF60A5FA),
    background = CharcoalBg,
    onBackground = Color(0xFFF8FAFC),
    surface = CharcoalSurface,
    onSurface = Color(0xFFF8FAFC),
    surfaceVariant = CharcoalCard,
    onSurfaceVariant = Color(0xFF94A3B8),
    outline = Color(0xFF2D3343)
)

private val LightColors = lightColorScheme(
    primary = Color(0xFFD97706),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFEF3C7),
    onPrimaryContainer = Color(0xFF451A03),
    secondary = Color(0xFFE11D48),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE4E6),
    onSecondaryContainer = Color(0xFF4C0519),
    tertiary = Color(0xFF2563EB),
    background = Color(0xFFF4F6FA),
    onBackground = Color(0xFF0F172A),
    surface = Color.White,
    onSurface = Color(0xFF0F172A),
    surfaceVariant = Color(0xFFE8ECF4),
    onSurfaceVariant = Color(0xFF475569),
    outline = Color(0xFFCBD5E1)
)

@Composable
fun YoutubeDownloaderTheme(
    themeMode: ThemeMode,
    content: @Composable () -> Unit
) {
    val isDark = when (themeMode) {
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    MaterialTheme(
        colorScheme = if (isDark) DarkColors else LightColors,
        content = content
    )
}
