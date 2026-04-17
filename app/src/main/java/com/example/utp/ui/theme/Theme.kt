package com.example.utp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DefaultColorScheme = lightColorScheme(
    primary = Pinky,
    secondary = PinkSecondary,
    tertiary = PinkCard,
    background = AppBackground,
    surface = AppBackground,
    surfaceVariant = PinkCard
)

@Composable
fun UTPTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DefaultColorScheme,
        typography = Typography,
        content = content
    )
}
