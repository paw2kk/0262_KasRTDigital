package com.example.a0262_kasrtdigital.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.a0262_kasrtdigital.R

@Composable
fun LogoAplikasi(modifier: Modifier = Modifier) {
    val logo = if (isSystemInDarkTheme()) R.drawable.logo_kasrt_gelap
    else R.drawable.logo_kasrt_terang

    Image(
        painter = painterResource(logo),
        contentDescription = stringResource(R.string.app_name),
        modifier = modifier.fillMaxWidth(0.85f)
    )
}