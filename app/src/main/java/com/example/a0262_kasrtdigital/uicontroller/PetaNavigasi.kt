package com.example.a0262_kasrtdigital.uicontroller

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a0262_kasrtdigital.model.StatusSesi
import com.example.a0262_kasrtdigital.view.HalamanBeranda
import com.example.a0262_kasrtdigital.view.HalamanBuatTagihan
import com.example.a0262_kasrtdigital.view.HalamanIuran
import com.example.a0262_kasrtdigital.view.HalamanLogin
import com.example.a0262_kasrtdigital.view.HalamanProfil
import com.example.a0262_kasrtdigital.view.HalamanRegister
import com.example.a0262_kasrtdigital.view.HalamanTagihan
import com.example.a0262_kasrtdigital.view.HalamanVerifikasi
import com.example.a0262_kasrtdigital.view.HalamanWarga
import com.example.a0262_kasrtdigital.viewmodel.PenyediaViewModel
import com.example.a0262_kasrtdigital.viewmodel.SesiViewModel

@Composable
fun PetaNavigasi(
    sesiViewModel: SesiViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val navController = rememberNavController()
    val statusSesi by sesiViewModel.status.collectAsStateWithLifecycle()
    val status = statusSesi ?: return

    // Ditentukan sekali saat aplikasi dibuka
    val tujuanAwal = rememberSaveable {
        when (status) {
            StatusSesi.MASUK -> DestinasiBeranda.route
            StatusSesi.WAJIB_GANTI -> DestinasiProfil.route
            StatusSesi.KELUAR -> DestinasiLogin.route
        }
    }

    fun buka(route: String) = navController.navigate(route) { launchSingleTop = true }

    fun ganti(dari: String, ke: String) = navController.navigate(ke) {
        popUpTo(dari) { inclusive = true }
    }

    val kembali: () -> Unit = { navController.navigateUp() }

    NavHost(navController = navController, startDestination = tujuanAwal) {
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
                // Perpindahan ke login ditangani pengamat sesi di bawah
                onKeluar = {}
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

    // Logout atau sesi kedaluwarsa mengembalikan pengguna ke login
    LaunchedEffect(status) {
        val rute = navController.currentDestination?.route
        val halamanPublik = listOf(DestinasiLogin.route, DestinasiRegister.route)
        if (status == StatusSesi.KELUAR && rute != null && rute !in halamanPublik) {
            navController.navigate(DestinasiLogin.route) {
                popUpTo(navController.graph.id) { inclusive = true }
            }
        }
    }
}