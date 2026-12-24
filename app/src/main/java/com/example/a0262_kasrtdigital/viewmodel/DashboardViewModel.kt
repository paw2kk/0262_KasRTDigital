package com.example.a0262_kasrtdigital.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.model.Penunggak
import com.example.a0262_kasrtdigital.model.Ringkasan
import com.example.a0262_kasrtdigital.repositori.RepositoriDashboard
import java.io.IOException
import retrofit2.HttpException

data class DashboardUiState(
    val ringkasan: Ringkasan? = null,
    val penunggak: List<Penunggak> = emptyList(),
    val tampilDaftar: Boolean = false,
    val pesan: Pesan? = null
)

class DashboardViewModel(private val repositori: RepositoriDashboard) : ViewModel() {

    var uiState by mutableStateOf(DashboardUiState())
        private set

    suspend fun muat() {
        try {
            val ringkasan = repositori.ringkasan()
            val penunggak = repositori.penunggak()
            uiState = uiState.copy(ringkasan = ringkasan, penunggak = penunggak, pesan = null)
        } catch (e: HttpException) {
            uiState = uiState.copy(pesan = Pesan(server = e.pesanServer()))
        } catch (e: IOException) {
            uiState = uiState.copy(pesan = Pesan(lokal = R.string.error_network))
        }
    }

    fun ubahTampilDaftar() {
        uiState = uiState.copy(tampilDaftar = !uiState.tampilDaftar)
    }
}