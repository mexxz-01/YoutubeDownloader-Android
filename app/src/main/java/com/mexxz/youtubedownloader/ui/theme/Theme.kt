package com.mexxz.youtubedownloader.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.mexxz.youtubedownloader.core.ThemeMode

// High-contrast Midnight Navy-Slate + Electric Crimson + Sky Cyan palette (NO black/gold)
val CrimsonAccent = Color(0xFFFF2E54)
val SkyCyan = Color(0xFF38BDF8)
val IndigoAccent = Color(0xFF818CF8)
val NavyBg = Color(0xFF101828)
val NavySurface = Color(0xFF1B263B)
val NavyCard = Color(0xFF24344D)
val SuccessGreen = Color(0xFF22C55E)
val WarningSky = Color(0xFF38BDF8)
val ErrorRed = Color(0xFFFF5A6E)

private val DarkColors = darkColorScheme(
    primary = CrimsonAccent,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF5C1023),
    onPrimaryContainer = Color(0xFFFFD9E0),
    secondary = SkyCyan,
    onSecondary = Color(0xFF082F49),
    secondaryContainer = Color(0xFF123B58),
    onSecondaryContainer = Color(0xFFE0F2FE),
    tertiary = IndigoAccent,
    onTertiary = Color.White,
    background = NavyBg,
    onBackground = Color.White,
    surface = NavySurface,
    onSurface = Color.White,
    surfaceVariant = NavyCard,
    onSurfaceVariant = Color(0xFFE2E8F0),
    outline = Color(0xFF425574)
)

private val LightColors = lightColorScheme(
    primary = Color(0xFFE11D48),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFE4E6),
    onPrimaryContainer = Color(0xFF4C0519),
    secondary = Color(0xFF0284C7),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE0F2FE),
    onSecondaryContainer = Color(0xFF082F49),
    tertiary = Color(0xFF4F46E5),
    onTertiary = Color.White,
    background = Color(0xFFF1F5F9),
    onBackground = Color(0xFF0F172A),
    surface = Color.White,
    onSurface = Color(0xFF0F172A),
    surfaceVariant = Color(0xFFE2E8F0),
    onSurfaceVariant = Color(0xFF334155),
    outline = Color(0xFF94A3B8)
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
