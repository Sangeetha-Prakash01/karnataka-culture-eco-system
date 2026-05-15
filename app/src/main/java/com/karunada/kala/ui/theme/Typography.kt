package com.karunada.kala.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val Typography = Typography(

    /* ============================= */
    /* 🔥 APP TITLE (TOP BAR)        */
    /* ============================= */
    displayLarge = TextStyle(
        fontFamily = Playfair,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,           // 🔥 FIXED (was too big)
        letterSpacing = 2.sp        // 🔥 FIXED (was breaking text)
    ),

    /* ============================= */
    /* 🔥 HERO TITLE                 */
    /* ============================= */
    headlineLarge = TextStyle(
        fontFamily = Playfair,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        lineHeight = 28.sp,         // 🔥 CRITICAL (prevents overlap)
        letterSpacing = 0.sp        // 🔥 NO spacing → avoids break
    ),

    /* ============================= */
    /* 🔥 SECTION TITLES             */
    /* ============================= */
    titleMedium = TextStyle(
        fontFamily = Playfair,
        fontWeight = FontWeight.Medium,
        fontSize = 18.sp
    ),

    /* ============================= */
    /* 🔥 SMALL LABEL (HERITAGE...)  */
    /* ============================= */
    labelSmall = TextStyle(
        fontFamily = Montserrat,
        fontWeight = FontWeight.SemiBold,
        fontSize = 10.sp,
        letterSpacing = 1.sp        // 🔥 FIXED (was 2.sp → breaking)
    ),

    /* ============================= */
    /* 🔥 BODY TEXT (DESCRIPTIONS)   */
    /* ============================= */
    bodyMedium = TextStyle(
        fontFamily = Montserrat,
        fontSize = 13.sp,
        lineHeight = 18.sp          // 🔥 CRITICAL readability
    ),

    /* ============================= */
    /* 🔥 BUTTON TEXT                */
    /* ============================= */
    labelMedium = TextStyle(
        fontFamily = Montserrat,
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
        letterSpacing = 1.sp
    )
)