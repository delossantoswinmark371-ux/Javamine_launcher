package com.javamine.launcher

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkScheme = darkColorScheme(
    primary = Color(0xFFA5B4FC),
    secondary = Color(0xFF22C55E),
    background = Color(0xFF0B1020),
    surface = Color(0xFF171D31),
)

@Composable
fun JavamineTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkScheme,
        content = content
    )
}
