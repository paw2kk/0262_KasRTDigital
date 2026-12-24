package com.example.a0262_kasrtdigital

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.a0262_kasrtdigital.ui.theme._0262_KasRTDigitalTheme
import com.example.a0262_kasrtdigital.uicontroller.PetaNavigasi

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Android 17 ke atas butuh izin untuk mengakses server di jaringan lokal
        if (Build.VERSION.SDK_INT >= 37) {
            requestPermissions(arrayOf("android.permission.ACCESS_LOCAL_NETWORK"), 1)
        }

        enableEdgeToEdge()
        setContent {
            _0262_KasRTDigitalTheme {
                PetaNavigasi()
            }
        }
    }
}