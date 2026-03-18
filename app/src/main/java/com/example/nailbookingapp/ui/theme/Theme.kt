package com.example.nailbookingapp

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Custom color practice
val NailPink = Color(0xFFD4577B)
val NailPinkLight = Color(0xFFFCE4EC)
val NailPinkDark = Color(0xFF9C1E4A)
val NailGold = Color(0xFFC8A951)
val NailGoldLight = Color(0xFFFFF8E1)
val NailCream = Color(0xFFFFF9F5)
val NailOnSurface = Color(0xFF2C1A23)
val NailSurfaceVariant = Color(0xFFF5E6EB)

private val NailSalonColorScheme = lightColorScheme(
    primary = NailPink,
    onPrimary = Color.White,
    primaryContainer = NailPinkLight,
    onPrimaryContainer = NailPinkDark,
    secondary = NailGold,
    onSecondary = Color.White,
    secondaryContainer = NailGoldLight,
    onSecondaryContainer = Color(0xFF4A3C10),
    background = NailCream,
    onBackground = NailOnSurface,
    surface = Color.White,
    onSurface = NailOnSurface,
    surfaceVariant = NailSurfaceVariant,
    outline = Color(0xFFBBA8AE),
    error = Color(0xFFBA1A1A),
    onError = Color.White
)

@Composable
fun NailSalonTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = NailSalonColorScheme,
        content = content
    )
}