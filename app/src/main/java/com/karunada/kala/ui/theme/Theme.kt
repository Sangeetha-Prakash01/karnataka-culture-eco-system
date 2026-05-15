package com.karunada.kala.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// 🔥 IMPORT CORRECT COLORS
import com.karunada.kala.ui.theme.GoldPrimary
import com.karunada.kala.ui.theme.BackgroundDark

// ==============================
// 🔥 DARK THEME (CINEMATIC STYLE)
// ==============================
private val DarkColorScheme = darkColorScheme(
    primary = GoldPrimary,
    secondary = GoldPrimary,

    background = BackgroundDark,   // ✅ FIXED
    surface = BackgroundDark,      // ✅ FIXED

    onPrimary = Color.Black,
    onBackground = Color.White,
    onSurface = Color.White
)

// ==============================
// 🔥 MAIN THEME
// ==============================
@Composable
fun KarunadaKalaTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}