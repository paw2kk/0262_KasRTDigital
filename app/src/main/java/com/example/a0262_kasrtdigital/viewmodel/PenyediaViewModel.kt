package com.example.a0262_kasrtdigital.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.a0262_kasrtdigital.AplikasiKasRT

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { AuthViewModel(aplikasiKasRT().container.repositoriAuth) }
        initializer { RegisterViewModel(aplikasiKasRT().container.repositoriAuth) }
        initializer { BerandaViewModel(aplikasiKasRT().container.repositoriAuth) }
        initializer { ProfilViewModel(aplikasiKasRT().container.repositoriAuth) }
        initializer {
            IuranViewModel(
                aplikasiKasRT().container.repositoriIuran,
                aplikasiKasRT().container.repositoriAuth
            )
        }
        initializer { WargaViewModel(aplikasiKasRT().container.repositoriWarga) }
        initializer { TagihanViewModel(aplikasiKasRT().container.repositoriTagihan) }
        initializer {
            BuatTagihanViewModel(
                aplikasiKasRT().container.repositoriTagihan,
                aplikasiKasRT().container.repositoriIuran
            )
        }
        initializer { BuktiViewModel(aplikasiKasRT().container.repositoriTagihan) }
        initializer { VerifikasiViewModel(aplikasiKasRT().container.repositoriPembayaran) }
        initializer { DashboardViewModel(aplikasiKasRT().container.repositoriDashboard) }
        initializer { SesiViewModel(aplikasiKasRT().container.repositoriAuth) }
    }
}

fun CreationExtras.aplikasiKasRT(): AplikasiKasRT =
    this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiKasRT