package com.example.a0262_kasrtdigital.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.model.Tagihan
import com.example.a0262_kasrtdigital.repositori.RepositoriTagihan
import java.io.IOException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import retrofit2.HttpException

data class TagihanUiState(
    val cari: String = "",
    val bulan: Int? = null,
    val tahun: Int? = null,
    val status: String? = null,
    val daftar: List<Tagihan> = emptyList(),
    val loading: Boolean = true,
    val pesan: Pesan? = null
)

class TagihanViewModel(private val repositori: RepositoriTagihan) : ViewModel() {

    var uiState by mutableStateOf(TagihanUiState())
        private set

    private var pencarian: Job? = null

    init {
        muat()
    }

    fun ubahFilter(baru: TagihanUiState, tunda: Long = 0) {
        uiState = baru
        muat(tunda)
    }

    fun muat(tunda: Long = 0) {
        pencarian?.cancel()
        pencarian = viewModelScope.launch {
            delay(tunda)
            uiState = uiState.copy(loading = true, pesan = null)
            uiState = try {
                val f = uiState
                val hasil = repositori.ambilMilikSaya(
                    f.cari.trim().ifEmpty { null }, f.bulan, f.tahun, f.status
                )
                uiState.copy(daftar = hasil, loading = false)
            } catch (e: HttpException) {
                uiState.copy(loading = false, pesan = Pesan(server = e.pesanServer()))
            } catch (e: IOException) {
                uiState.copy(loading = false, pesan = Pesan(lokal = R.string.error_network))
            }
        }
    }
}