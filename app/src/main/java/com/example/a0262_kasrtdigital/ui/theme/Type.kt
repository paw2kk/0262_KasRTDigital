package com.example.a0262_kasrtdigital.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.FontWeight

private val Dasar = Typography()

val Typography = Typography(
    headlineMedium = Dasar.headlineMedium.copy(fontWeight = FontWeight.Bold),
    titleLarge = Dasar.titleLarge.copy(fontWeight = FontWeight.SemiBold),
    titleMedium = Dasar.titleMedium.copy(fontWeight = FontWeight.SemiBold),
    labelLarge = Dasar.labelLarge.copy(fontWeight = FontWeight.SemiBold)
)