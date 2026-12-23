package com.example.a0262_kasrtdigital.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.model.AksiStatus
import com.example.a0262_kasrtdigital.model.Warga
import com.example.a0262_kasrtdigital.repositori.RepositoriWarga
import java.io.IOException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import retrofit2.HttpException

data class KonfirmasiStatus(
    val warga: Warga,
    val aksi: AksiStatus,
    val memproses: Boolean = false,
    val pesan: Pesan? = null
)

data class WargaUiState(
    val cari: String = "",
    val daftar: List<Warga> = emptyList(),
    val loading: Boolean = true,
    val pesan: Pesan? = null,
    val konfirmasi: KonfirmasiStatus? = null
)

class WargaViewModel(private val repositori: RepositoriWarga) : ViewModel() {

    var uiState by mutableStateOf(WargaUiState())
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
        pencarian?.cancel()
        pencarian = viewModelScope.launch {
            delay(tunda)
            uiState = uiState.copy(loading = true, pesan = null)
            uiState = try {
                val hasil = repositori.ambilSemua(uiState.cari.trim())
                uiState.copy(daftar = hasil, loading = false)
            } catch (e: HttpException) {
                uiState.copy(loading = false, pesan = Pesan(server = e.pesanServer()))
            } catch (e: IOException) {
                uiState.copy(loading = false, pesan = Pesan(lokal = R.string.error_network))
            }
        }
    }

    fun minta(warga: Warga, aksi: AksiStatus) {
        uiState = uiState.copy(konfirmasi = KonfirmasiStatus(warga, aksi))
    }

    fun batal() {
        if (uiState.konfirmasi?.memproses != true) uiState = uiState.copy(konfirmasi = null)
    }

    fun jalankan() {
        val target = uiState.konfirmasi ?: return
        if (target.memproses) return
        uiState = uiState.copy(konfirmasi = target.copy(memproses = true, pesan = null))
        viewModelScope.launch {
            try {
                repositori.ubahStatus(target.warga.id, target.aksi)
                uiState = uiState.copy(konfirmasi = null)
                muat()
            } catch (e: HttpException) {
                val pesan = Pesan(server = e.pesanServer())
                uiState = uiState.copy(konfirmasi = target.copy(pesan = pesan))
            } catch (e: IOException) {
                val pesan = Pesan(lokal = R.string.error_network)
                uiState = uiState.copy(konfirmasi = target.copy(pesan = pesan))
            }
        }
    }
}