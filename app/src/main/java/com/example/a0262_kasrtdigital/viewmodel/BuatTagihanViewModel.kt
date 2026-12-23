package com.example.a0262_kasrtdigital.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.model.JenisIuran
import com.example.a0262_kasrtdigital.model.TagihanMassalRequest
import com.example.a0262_kasrtdigital.repositori.RepositoriIuran
import com.example.a0262_kasrtdigital.repositori.RepositoriTagihan
import java.io.IOException
import java.time.LocalDate
import kotlinx.coroutines.launch
import retrofit2.HttpException

data class BuatTagihanUiState(
    val daftarJenis: List<JenisIuran> = emptyList(),
    val jenis: JenisIuran? = null,
    val bulan: Int = LocalDate.now().monthValue,
    val tahun: Int = LocalDate.now().year,
    val konfirmasi: Boolean = false,
    val memproses: Boolean = false,
    val jumlahDibuat: Int? = null,
    val pesan: Pesan? = null
)

class BuatTagihanViewModel(
    private val repositoriTagihan: RepositoriTagihan,
    private val repositoriIuran: RepositoriIuran
) : ViewModel() {

    var uiState by mutableStateOf(BuatTagihanUiState())
        private set

    init {
        muatJenis()
    }

    fun muatJenis() = jalankan {
        uiState = uiState.copy(daftarJenis = repositoriIuran.ambilSemua(""))
    }

    fun ubah(baru: BuatTagihanUiState) {
        uiState = baru.copy(jumlahDibuat = null, pesan = null)
    }

    fun buat() {
        val jenis = uiState.jenis ?: return
        uiState = uiState.copy(konfirmasi = false)
        jalankan {
            val jumlah = repositoriTagihan.buatMassal(
                TagihanMassalRequest(jenis.id, uiState.bulan, uiState.tahun)
            )
            uiState = uiState.copy(jumlahDibuat = jumlah)
        }
    }

    // Satu tempat untuk status proses dan penanganan error
    private fun jalankan(aksi: suspend () -> Unit) {
        if (uiState.memproses) return
        uiState = uiState.copy(memproses = true, pesan = null)
        viewModelScope.launch {
            try {
                aksi()
            } catch (e: HttpException) {
                uiState = uiState.copy(pesan = Pesan(server = e.pesanServer()))
            } catch (e: IOException) {
                uiState = uiState.copy(pesan = Pesan(lokal = R.string.error_network))
            }
            uiState = uiState.copy(memproses = false)
        }
    }
}