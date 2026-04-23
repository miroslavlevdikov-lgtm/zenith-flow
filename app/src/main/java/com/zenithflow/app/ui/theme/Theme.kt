package com.zenithflow.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val SpiritbeColorScheme = lightColorScheme(
    primary = BlueAccent,
    onPrimary = BackgroundWhite,
    primaryContainer = BlueLight.copy(alpha = 0.15f),
    onPrimaryContainer = NavyDeep,
    secondary = NavyDeep,
    onSecondary = BackgroundWhite,
    background = BackgroundWhite,
    onBackground = DarkSlate,
    surface = SurfaceAlt,
    onSurface = DarkSlate,
    surfaceVariant = SurfaceAlt,
    onSurfaceVariant = MutedSlate,
    outline = LightBorder,
    error = ErrorRed,
    onError = BackgroundWhite,
)

@Composable
fun ServiceAppSPRBTTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SpiritbeColorScheme,
        typography = Typography,
        content = content,
    )
}

@Composable
fun ServiceZNFLTheme(content: @Composable () -> Unit) = ServiceAppSPRBTTheme(content = content)
