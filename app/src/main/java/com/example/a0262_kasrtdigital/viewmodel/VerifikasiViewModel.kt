package com.example.a0262_kasrtdigital.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.model.Pembayaran
import com.example.a0262_kasrtdigital.repositori.RepositoriPembayaran
import java.io.IOException
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import retrofit2.HttpException

data class Tinjauan(
    val pembayaran: Pembayaran,
    val menolak: Boolean = false,
    val alasan: String = "",
    val diperiksa: Boolean = false,
    val memproses: Boolean = false,
    val pesan: Pesan? = null
) {
    val errorAlasan get() = diperiksa && alasan.isBlank()
}

data class VerifikasiUiState(
    val status: String = "MENUNGGU_VERIFIKASI",
    val cari: String = "",
    val daftar: List<Pembayaran> = emptyList(),
    val loading: Boolean = true,
    val pesan: Pesan? = null,
    val tinjauan: Tinjauan? = null
) {
    val hasil: List<Pembayaran>
        get() = daftar.filter {
            it.namaWarga.contains(cari.trim(), ignoreCase = true) ||
                    it.namaIuran.contains(cari.trim(), ignoreCase = true)
        }
}

class VerifikasiViewModel(private val repositori: RepositoriPembayaran) : ViewModel() {

    var uiState by mutableStateOf(VerifikasiUiState())
        private set

    private var pemuatan: Job? = null

    init {
        muat()
    }

    fun ubahStatus(status: String) {
        uiState = uiState.copy(status = status)
        muat()
    }

    fun ubahCari(kata: String) {
        uiState = uiState.copy(cari = kata)
    }

    fun muat() {
        pemuatan?.cancel()
        pemuatan = viewModelScope.launch {
            uiState = uiState.copy(loading = true, pesan = null)
            uiState = try {
                val data = repositori.ambil(uiState.status)
                uiState.copy(daftar = data, loading = false)
            } catch (e: HttpException) {
                uiState.copy(loading = false, pesan = Pesan(server = e.pesanServer()))
            } catch (e: IOException) {
                uiState.copy(loading = false, pesan = Pesan(lokal = R.string.error_network))
            }
        }
    }

    fun urlFoto(pembayaran: Pembayaran) = repositori.urlFoto(pembayaran)

    fun tinjau(pembayaran: Pembayaran) {
        uiState = uiState.copy(tinjauan = Tinjauan(pembayaran))
    }

    fun ubahTinjauan(baru: Tinjauan) {
        uiState = uiState.copy(tinjauan = baru)
    }

    fun tutup() {
        if (uiState.tinjauan?.memproses != true) uiState = uiState.copy(tinjauan = null)
    }

    fun setujui() {
        val target = uiState.tinjauan ?: return
        kirim(target) { repositori.setujui(target.pembayaran) }
    }

    fun tolak() {
        val target = uiState.tinjauan ?: return
        // Tekanan pertama menampilkan kolom alasan
        if (!target.menolak) {
            ubahTinjauan(target.copy(menolak = true))
            return
        }
        val diperiksa = target.copy(diperiksa = true)
        ubahTinjauan(diperiksa)
        if (diperiksa.errorAlasan) return
        kirim(diperiksa) {
            repositori.tolak(diperiksa.pembayaran, diperiksa.alasan.trim())
        }
    }

    private fun kirim(target: Tinjauan, aksi: suspend () -> Unit) {
        if (target.memproses) return
        uiState = uiState.copy(tinjauan = target.copy(memproses = true, pesan = null))
        viewModelScope.launch {
            try {
                aksi()
                uiState = uiState.copy(tinjauan = null)
                muat()
            } catch (e: HttpException) {
                val pesan = Pesan(server = e.pesanServer())
                uiState = uiState.copy(tinjauan = target.copy(pesan = pesan))
                muat()
            } catch (e: IOException) {
                val pesan = Pesan(lokal = R.string.error_network)
                uiState = uiState.copy(tinjauan = target.copy(pesan = pesan))
            }
        }
    }
}