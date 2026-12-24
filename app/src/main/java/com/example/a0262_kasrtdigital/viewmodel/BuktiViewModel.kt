package com.example.a0262_kasrtdigital.viewmodel

import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.model.Tagihan
import com.example.a0262_kasrtdigital.repositori.RepositoriTagihan
import java.io.File
import java.io.IOException
import kotlinx.coroutines.launch
import retrofit2.HttpException

data class BuktiUiState(
    val tagihan: Tagihan,
    val fotoBaru: File? = null,
    val konfirmasiHapus: Boolean = false,
    val memproses: Boolean = false,
    val pesan: Pesan? = null
)

class BuktiViewModel(private val repositori: RepositoriTagihan) : ViewModel() {

    var uiState by mutableStateOf<BuktiUiState?>(null)
        private set

    fun buka(tagihan: Tagihan) {
        uiState = BuktiUiState(tagihan)
    }

    fun tutup() {
        val state = uiState ?: return
        if (state.memproses) return
        repositori.buangFoto(state.fotoBaru?.absolutePath)
        uiState = null
    }

    fun uriKamera() = repositori.uriKamera()

    fun sumberFoto(): Any? = uiState?.let { it.fotoBaru ?: repositori.sumberFoto(it.tagihan) }

    fun mintaHapus(tampil: Boolean) {
        uiState = uiState?.copy(konfirmasiHapus = tampil)
    }

    fun pilihFoto(uri: Uri) = jalankan(R.string.error_photo) { state ->
        val foto = repositori.siapkanFoto(uri)
        repositori.buangFoto(state.fotoBaru?.absolutePath)
        uiState = state.copy(fotoBaru = foto)
    }

    fun unggah(onBerhasil: () -> Unit) = jalankan(R.string.error_network) { state ->
        val foto = state.fotoBaru ?: return@jalankan
        repositori.unggahBukti(state.tagihan, foto)
        uiState = null
        onBerhasil()
    }

    fun hapus(onBerhasil: () -> Unit) = jalankan(R.string.error_network) { state ->
        repositori.hapusBukti(state.tagihan)
        repositori.buangFoto(state.fotoBaru?.absolutePath)
        uiState = null
        onBerhasil()
    }

    private fun jalankan(pesanGagal: Int, aksi: suspend (BuktiUiState) -> Unit) {
        val awal = uiState ?: return
        if (awal.memproses) return
        val state = awal.copy(konfirmasiHapus = false, pesan = null)
        uiState = state.copy(memproses = true)
        viewModelScope.launch {
            try {
                aksi(state)
                uiState = uiState?.copy(memproses = false)
            } catch (e: HttpException) {
                uiState = state.copy(pesan = Pesan(server = e.pesanServer()))
            } catch (e: IOException) {
                uiState = state.copy(pesan = Pesan(lokal = pesanGagal))
            }
        }
    }
}