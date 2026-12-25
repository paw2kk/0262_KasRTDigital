package com.example.a0262_kasrtdigital.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Warna diambil dari logo KasRT Digital
private val Indigo = Color(0xFF4F46E5)
private val Lavender = Color(0xFFA79BFF)
private val Navy = Color(0xFF141833)
private val Malam = Color(0xFF0B0D1C)
private val Putih = Color(0xFFFFFFFF)
private val PutihKebiruan = Color(0xFFF5F7FF)

private val SkemaTerang = lightColorScheme(
    primary = Indigo,
    onPrimary = Putih,
    primaryContainer = Color(0xFFE5E3FF),
    onPrimaryContainer = Navy,
    secondary = Color(0xFF6D44D9),
    onSecondary = Putih,
    secondaryContainer = Color(0xFFECE4FF),
    onSecondaryContainer = Navy,
    background = Putih,
    onBackground = Navy,
    surface = Putih,
    onSurface = Navy,
    surfaceVariant = Color(0xFFEDEEF8),
    onSurfaceVariant = Color(0xFF4A4E6B),
    surfaceContainerLowest = Putih,
    surfaceContainerLow = Color(0xFFF7F7FD),
    surfaceContainer = PutihKebiruan,
    surfaceContainerHigh = Color(0xFFF0F1FB),
    surfaceContainerHighest = Color(0xFFEAEBF7),
    outline = Color(0xFF777B99),
    outlineVariant = Color(0xFFD5D7EA)
)

private val SkemaGelap = darkColorScheme(
    primary = Lavender,
    onPrimary = Navy,
    primaryContainer = Color(0xFF332D8F),
    onPrimaryContainer = Color(0xFFE5E3FF),
    secondary = Color(0xFFC4ABFF),
    onSecondary = Navy,
    secondaryContainer = Color(0xFF3E2A7A),
    onSecondaryContainer = Color(0xFFECE4FF),
    background = Malam,
    onBackground = PutihKebiruan,
    surface = Malam,
    onSurface = PutihKebiruan,
    surfaceVariant = Color(0xFF22274A),
    onSurfaceVariant = Color(0xFFC3C6E0),
    surfaceContainerLowest = Color(0xFF080A16),
    surfaceContainerLow = Color(0xFF111429),
    surfaceContainer = Navy,
    surfaceContainerHigh = Color(0xFF1B2042),
    surfaceContainerHighest = Color(0xFF22274A),
    outline = Color(0xFF8C90B0),
    outlineVariant = Color(0xFF33385C)
)

@Composable
fun _0262_KasRTDigitalTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) SkemaGelap else SkemaTerang,
        typography = Typography,
        content = content
    )
}