package com.example.a0262_kasrtdigital.viewmodel

import androidx.annotation.StringRes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.model.JenisIuran
import com.example.a0262_kasrtdigital.repositori.RepositoriIuran
import java.io.IOException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import retrofit2.HttpException

data class IuranUiState(
    val cari: String = "",
    val daftar: List<JenisIuran> = emptyList(),
    val loading: Boolean = true,
    val pesanServer: String? = null,
    @StringRes val pesanLokal: Int? = null
)

class IuranViewModel(private val repositori: RepositoriIuran) : ViewModel() {

    var uiState by mutableStateOf(IuranUiState())
        private set

    private var pencarian: Job? = null

    init {
        muat()
    }

    fun ubahCari(nilai: String) {
        uiState = uiState.copy(cari = nilai)
        muat(tunda = 300)
    }

    fun muat(tunda: Long = 0) {
        // Membatalkan pencarian lama agar hasilnya tidak menimpa yang baru
        pencarian?.cancel()
        pencarian = viewModelScope.launch {
            delay(tunda)
            uiState = uiState.copy(loading = true, pesanServer = null, pesanLokal = null)
            uiState = try {
                val hasil = repositori.ambilSemua(uiState.cari.trim())
                uiState.copy(daftar = hasil, loading = false)
            } catch (e: HttpException) {
                val pesan = e.pesanServer()
                uiState.copy(
                    loading = false,
                    pesanServer = pesan,
                    pesanLokal = if (pesan == null) R.string.error_server else null
                )
            } catch (e: IOException) {
                uiState.copy(loading = false, pesanLokal = R.string.error_network)
            }
        }
    }
}