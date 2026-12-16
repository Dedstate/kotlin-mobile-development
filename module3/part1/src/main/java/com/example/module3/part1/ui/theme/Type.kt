package com.example.module3.part1.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import com.example.module3.part1.R

private val abel = FontFamily(Font(R.font.abel_regular))
private val defaults = Typography()

internal val CourseTypography = Typography(
    displayLarge = defaults.displayLarge.copy(fontFamily = abel),
    displayMedium = defaults.displayMedium.copy(fontFamily = abel),
    displaySmall = defaults.displaySmall.copy(fontFamily = abel),
    headlineLarge = defaults.headlineLarge.copy(fontFamily = abel),
    headlineMedium = defaults.headlineMedium.copy(fontFamily = abel),
    headlineSmall = defaults.headlineSmall.copy(fontFamily = abel),
    titleLarge = defaults.titleLarge.copy(fontFamily = abel),
    titleMedium = defaults.titleMedium.copy(fontFamily = abel),
    titleSmall = defaults.titleSmall.copy(fontFamily = abel),
    bodyLarge = defaults.bodyLarge.copy(fontFamily = abel),
    bodyMedium = defaults.bodyMedium.copy(fontFamily = abel),
    bodySmall = defaults.bodySmall.copy(fontFamily = abel),
    labelLarge = defaults.labelLarge.copy(fontFamily = abel),
    labelMedium = defaults.labelMedium.copy(fontFamily = abel),
    labelSmall = defaults.labelSmall.copy(fontFamily = abel)
)
