package com.adm.newsapp.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.FontFamily
import com.adm.newsapp.R
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Body FontFamily
val bodyFontFamily = FontFamily(
    Font(R.font.poppins_regular, FontWeight.Normal),
    Font(R.font.poppins_bold, FontWeight.Bold)
)

// Display FontFamily
val displayFontFamily = FontFamily(
    Font(R.font.poppins_bold, FontWeight.Bold)
)

// Default Material3 Typography
val baseline = Typography()

val AppTypography = Typography(
    displayLarge = baseline.displayLarge.copy(fontFamily = displayFontFamily, fontSize = 50.sp),
    displayMedium = baseline.displayMedium.copy(fontFamily = displayFontFamily, fontSize = 40.sp),
    displaySmall = baseline.displaySmall.copy(fontFamily = displayFontFamily, fontSize = 30.sp),
    headlineLarge = baseline.headlineLarge.copy(fontFamily = displayFontFamily, fontSize = 24.sp),
    headlineMedium = baseline.headlineMedium.copy(fontFamily = displayFontFamily, fontSize = 20.sp),
    headlineSmall = baseline.headlineSmall.copy(fontFamily = displayFontFamily, fontSize = 18.sp),
    titleLarge = baseline.titleLarge.copy(fontFamily = displayFontFamily, fontSize = 16.sp),
    titleMedium = baseline.titleMedium.copy(fontFamily = displayFontFamily, fontSize = 14.sp),
    titleSmall = baseline.titleSmall.copy(fontFamily = displayFontFamily, fontSize = 12.sp),
    bodyLarge = baseline.bodyLarge.copy(fontFamily = bodyFontFamily, fontSize = 16.sp),
    bodyMedium = baseline.bodyMedium.copy(fontFamily = bodyFontFamily, fontSize = 14.sp),
    bodySmall = baseline.bodySmall.copy(fontFamily = bodyFontFamily, fontSize = 12.sp),
    labelLarge = baseline.labelLarge.copy(fontFamily = bodyFontFamily, fontSize = 14.sp),
    labelMedium = baseline.labelMedium.copy(fontFamily = bodyFontFamily, fontSize = 12.sp),
    labelSmall = baseline.labelSmall.copy(fontFamily = bodyFontFamily, fontSize = 10.sp),
)
