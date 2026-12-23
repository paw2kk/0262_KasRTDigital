package com.example.a0262_kasrtdigital.util

import java.text.NumberFormat
import java.util.Locale

fun formatRupiah(nilai: Double): String =
    NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID")).apply {
        minimumFractionDigits = 0
        maximumFractionDigits = 2
    }.format(nilai)