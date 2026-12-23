package com.example.a0262_kasrtdigital.uicontroller


import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a0262_kasrtdigital.view.HalamanBeranda
import com.example.a0262_kasrtdigital.view.HalamanLogin
import com.example.a0262_kasrtdigital.view.HalamanRegister
import com.example.a0262_kasrtdigital.view.HalamanIuran


@Composable
fun PetaNavigasi() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = DestinasiLogin.route) {
        composable(DestinasiLogin.route) {
            Scaffold { innerPadding ->
                HalamanLogin(
                    onDaftarClick = {
                        navController.navigate(DestinasiRegister.route) { launchSingleTop = true }
                    },
                    onLoginBerhasil = {
                        navController.navigate(DestinasiBeranda.route) {
                            popUpTo(DestinasiLogin.route) { inclusive = true }
                        }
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
                onBukaIuran = {
                    navController.navigate(DestinasiIuran.route) { launchSingleTop = true }
                },
                onKeluar = {
                    navController.navigate(DestinasiLogin.route) {
                        popUpTo(DestinasiBeranda.route) { inclusive = true }
                    }
                }
            )
        }
        composable(DestinasiIuran.route) {
            HalamanIuran(onKembali = { navController.navigateUp() })
        }
        }
    }