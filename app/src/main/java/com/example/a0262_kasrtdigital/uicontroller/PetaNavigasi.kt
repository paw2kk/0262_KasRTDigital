package com.example.a0262_kasrtdigital.uicontroller

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a0262_kasrtdigital.view.HalamanBeranda
import com.example.a0262_kasrtdigital.view.HalamanBuatTagihan
import com.example.a0262_kasrtdigital.view.HalamanIuran
import com.example.a0262_kasrtdigital.view.HalamanLogin
import com.example.a0262_kasrtdigital.view.HalamanProfil
import com.example.a0262_kasrtdigital.view.HalamanRegister
import com.example.a0262_kasrtdigital.view.HalamanTagihan
import com.example.a0262_kasrtdigital.view.HalamanVerifikasi
import com.example.a0262_kasrtdigital.view.HalamanWarga

@Composable
fun PetaNavigasi() {
    val navController = rememberNavController()

    fun buka(route: String) = navController.navigate(route) { launchSingleTop = true }

    fun ganti(dari: String, ke: String) = navController.navigate(ke) {
        popUpTo(dari) { inclusive = true }
    }

    val kembali: () -> Unit = { navController.navigateUp() }

    NavHost(navController = navController, startDestination = DestinasiLogin.route) {
        composable(DestinasiLogin.route) {
            Scaffold { innerPadding ->
                HalamanLogin(
                    onDaftarClick = { buka(DestinasiRegister.route) },
                    onLoginBerhasil = { wajibGanti ->
                        ganti(
                            DestinasiLogin.route,
                            if (wajibGanti) DestinasiProfil.route else DestinasiBeranda.route
                        )
                    },
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
        composable(DestinasiRegister.route) { HalamanRegister(onKembali = kembali) }
        composable(DestinasiBeranda.route) {
            HalamanBeranda(
                onBukaWarga = { buka(DestinasiWarga.route) },
                onBukaIuran = { buka(DestinasiIuran.route) },
                onBukaTagihan = { bendahara ->
                    buka(
                        if (bendahara) DestinasiBuatTagihan.route
                        else DestinasiTagihan.route
                    )
                },
                onBukaVerifikasi = { buka(DestinasiVerifikasi.route) },
                onBukaProfil = { buka(DestinasiProfil.route) },
                onKeluar = { ganti(DestinasiBeranda.route, DestinasiLogin.route) }
            )
        }
        composable(DestinasiWarga.route) { HalamanWarga(onKembali = kembali) }
        composable(DestinasiIuran.route) { HalamanIuran(onKembali = kembali) }
        composable(DestinasiTagihan.route) { HalamanTagihan(onKembali = kembali) }
        composable(DestinasiBuatTagihan.route) { HalamanBuatTagihan(onKembali = kembali) }
        composable(DestinasiVerifikasi.route) { HalamanVerifikasi(onKembali = kembali) }
        composable(DestinasiProfil.route) {
            HalamanProfil(
                onKembali = kembali,
                onSelesaiWajib = { ganti(DestinasiProfil.route, DestinasiBeranda.route) }
            )
        }
    }
}