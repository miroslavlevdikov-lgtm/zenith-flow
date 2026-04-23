package com.zenithflow.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val ZenithColorScheme = lightColorScheme(
    primary = ZenithEmerald,
    onPrimary = ZenithNavy,
    primaryContainer = ZenithEmeraldLight,
    onPrimaryContainer = ZenithNavy,
    secondary = ZenithNavy,
    onSecondary = ZenithSurface,
    secondaryContainer = ZenithNavySurface,
    onSecondaryContainer = ZenithEmeraldLight,
    background = ZenithBackground,
    onBackground = ZenithSlate,
    surface = ZenithSurface,
    onSurface = ZenithSlate,
    surfaceVariant = ZenithBackground,
    onSurfaceVariant = ZenithMuted,
    outline = ZenithBorder,
    error = ZenithError,
    onError = ZenithSurface,
)

@Composable
fun ServiceZNFLTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ZenithColorScheme,
        typography = Typography,
        content = content,
    )
}

@Composable
fun ServiceAppSPRBTTheme(content: @Composable () -> Unit) = ServiceZNFLTheme(content = content)
