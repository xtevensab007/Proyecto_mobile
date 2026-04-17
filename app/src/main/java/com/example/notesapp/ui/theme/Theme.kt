package com.example.notesapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Blue500   = Color(0xFF1976D2)
val Blue600   = Color(0xFF1565C0)
val Blue100   = Color(0xFFBBDEFB)
val BlueBg    = Color(0xFFF0F6FF)

private val AppColors = lightColorScheme(
    primary          = Blue600,
    onPrimary        = Color.White,
    primaryContainer = Blue100,
    secondary        = Blue500,
    background       = BlueBg,
    surface          = Color.White,
    error            = Color(0xFFB00020),
    onBackground     = Color(0xFF1A1A2E),
    onSurface        = Color(0xFF1A1A2E),
)

@Composable
fun NotesAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = AppColors, content = content)
}
