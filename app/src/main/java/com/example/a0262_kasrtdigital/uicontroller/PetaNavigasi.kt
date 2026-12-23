package com.example.a0262_kasrtdigital.uicontroller

import com.example.a0262_kasrtdigital.view.HalamanBuatTagihan
import com.example.a0262_kasrtdigital.view.HalamanTagihan
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a0262_kasrtdigital.view.HalamanBeranda
import com.example.a0262_kasrtdigital.view.HalamanIuran
import com.example.a0262_kasrtdigital.view.HalamanLogin
import com.example.a0262_kasrtdigital.view.HalamanProfil
import com.example.a0262_kasrtdigital.view.HalamanRegister
import com.example.a0262_kasrtdigital.view.HalamanWarga

@Composable
fun PetaNavigasi() {
    val navController = rememberNavController()

    fun buka(route: String) = navController.navigate(route) { launchSingleTop = true }

    fun ganti(dari: String, ke: String) = navController.navigate(ke) {
        popUpTo(dari) { inclusive = true }
    }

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
        composable(DestinasiRegister.route) {
            HalamanRegister(onKembali = { navController.navigateUp() })
        }
        composable(DestinasiBeranda.route) {
            HalamanBeranda(
                onBukaWarga = { buka(DestinasiWarga.route) },
                onBukaIuran = { buka(DestinasiIuran.route) },
                onBukaProfil = { buka(DestinasiProfil.route) },
                onKeluar = { ganti(DestinasiBeranda.route, DestinasiLogin.route) } ,
                onBukaTagihan = { bendahara -> buka(if (bendahara) DestinasiBuatTagihan.route else DestinasiTagihan.route) }
            )
        }

        composable(DestinasiIuran.route) {
            HalamanIuran(onKembali = { navController.navigateUp() })
        }

        composable(DestinasiWarga.route) {
            HalamanWarga(onKembali = { navController.navigateUp() })
        }

        composable(DestinasiProfil.route) {
            HalamanProfil(
                onKembali = { navController.navigateUp() },
                onSelesaiWajib = { ganti(DestinasiProfil.route, DestinasiBeranda.route) }
            )
        }

        composable(DestinasiTagihan.route) {
            HalamanTagihan(onKembali = { navController.navigateUp() })
        }
        composable(DestinasiBuatTagihan.route) {
            HalamanBuatTagihan(onKembali = { navController.navigateUp() })
        }
    }
}