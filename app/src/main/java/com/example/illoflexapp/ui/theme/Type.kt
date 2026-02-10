package com.example.illoflexapp.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.illoflexapp.R

val ABeeZeeFamily = FontFamily(
    Font(R.font.abeezee_regular, weight = FontWeight.Normal),
    Font(R.font.abeezee_italic, weight = FontWeight.Normal, style = FontStyle.Italic)
)

// ✅ Renombrado para evitar conflicto de nombres
val AppTypography = Typography(
    bodyLarge = TextStyle(
        fontFamily = ABeeZeeFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),

    headlineSmall = TextStyle(
        fontFamily = ABeeZeeFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp
    ),

    // ✅ Este es el que usas en pantalla (headlineMedium)
    headlineMedium = TextStyle(
        fontFamily = ABeeZeeFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 28.sp,
        lineHeight = 32.sp
    ),

    titleMedium = TextStyle(
        fontFamily = ABeeZeeFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp
    ),

    // ✅ Este es el del botón (titleLarge)
    titleLarge = TextStyle(
        fontFamily = ABeeZeeFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        letterSpacing = 1.2.sp,
        lineHeight = 26.sp
    )
)
