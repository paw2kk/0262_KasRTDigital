package com.example.a0262_kasrtdigital.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val SkemaTerang = lightColorScheme(
    primary = Tosca,
    onPrimary = Permukaan,
    primaryContainer = ToscaMuda,
    onPrimaryContainer = ToscaGelap,
    secondary = Amber,
    onSecondary = Permukaan,
    background = Latar,
    onBackground = TeksUtama,
    surface = Permukaan,
    onSurface = TeksUtama
)

private val SkemaGelap = darkColorScheme(
    primary = ToscaTerang,
    onPrimary = ToscaGelap,
    primaryContainer = Tosca,
    onPrimaryContainer = ToscaMuda,
    secondary = AmberTerang,
    onSecondary = TeksUtama,
    background = LatarGelap,
    onBackground = TeksTerang,
    surface = PermukaanGelap,
    onSurface = TeksTerang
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