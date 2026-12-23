package com.example.a0262_kasrtdigital.viewmodel

import androidx.annotation.StringRes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.model.JenisIuran
import com.example.a0262_kasrtdigital.model.JenisIuranRequest
import com.example.a0262_kasrtdigital.repositori.RepositoriAuth
import com.example.a0262_kasrtdigital.repositori.RepositoriIuran
import java.io.IOException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import retrofit2.HttpException

data class Pesan(val server: String? = null, @StringRes val lokal: Int? = null)

data class FormIuran(
    val id: String? = null,
    val nama: String = "",
    val nominal: String = "",
    val periode: String = "Bulanan",
    val deskripsi: String = "",
    val diperiksa: Boolean = false,
    val menyimpan: Boolean = false,
    val pesan: Pesan? = null
) {
    val errorNama get() = diperiksa && nama.isBlank()
    val errorNominal get() = diperiksa && (nominal.toLongOrNull() ?: 0) <= 0
    val errorPeriode get() = diperiksa && periode.isBlank()
    val adaError get() = errorNama || errorNominal || errorPeriode
}

data class HapusIuran(
    val iuran: JenisIuran,
    val memproses: Boolean = false,
    val pesan: Pesan? = null
)

data class IuranUiState(
    val cari: String = "",
    val daftar: List<JenisIuran> = emptyList(),
    val loading: Boolean = true,
    val pesan: Pesan? = null,
    val form: FormIuran? = null,
    val hapus: HapusIuran? = null
)

class IuranViewModel(
    private val repositori: RepositoriIuran,
    repositoriAuth: RepositoriAuth
) : ViewModel() {

    var uiState by mutableStateOf(IuranUiState())
        private set

    val role = repositoriAuth.role.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), null
    )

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

    fun bukaTambah() {
        uiState = uiState.copy(form = FormIuran())
    }

    fun bukaUbah(iuran: JenisIuran) {
        uiState = uiState.copy(
            form = FormIuran(
                id = iuran.id,
                nama = iuran.namaIuran,
                nominal = iuran.nominal.toLong().toString(),
                periode = iuran.periode,
                deskripsi = iuran.deskripsi.orEmpty()
            )
        )
    }

    fun ubahForm(form: FormIuran) {
        uiState = uiState.copy(form = form)
    }

    fun tutupForm() {
        if (uiState.form?.menyimpan != true) uiState = uiState.copy(form = null)
    }

    fun simpan() {
        val awal = uiState.form ?: return
        if (awal.menyimpan) return
        val form = awal.copy(diperiksa = true, pesan = null)
        uiState = uiState.copy(form = form)
        if (form.adaError) return

        uiState = uiState.copy(form = form.copy(menyimpan = true))
        viewModelScope.launch {
            try {
                repositori.simpan(
                    form.id,
                    JenisIuranRequest(
                        namaIuran = form.nama.trim(),
                        nominal = form.nominal.toLong(),
                        periode = form.periode.trim(),
                        deskripsi = form.deskripsi.trim().ifEmpty { null }
                    )
                )
                uiState = uiState.copy(form = null)
                muat()
            } catch (e: HttpException) {
                val pesan = Pesan(server = e.pesanServer())
                uiState = uiState.copy(form = form.copy(pesan = pesan))
            } catch (e: IOException) {
                val pesan = Pesan(lokal = R.string.error_network)
                uiState = uiState.copy(form = form.copy(pesan = pesan))
            }
        }
    }

    fun mintaHapus(iuran: JenisIuran) {
        uiState = uiState.copy(hapus = HapusIuran(iuran))
    }

    fun batalHapus() {
        if (uiState.hapus?.memproses != true) uiState = uiState.copy(hapus = null)
    }

    fun hapus() {
        val target = uiState.hapus ?: return
        if (target.memproses) return
        uiState = uiState.copy(hapus = target.copy(memproses = true, pesan = null))
        viewModelScope.launch {
            try {
                repositori.hapus(target.iuran.id)
                uiState = uiState.copy(hapus = null)
                muat()
            } catch (e: HttpException) {
                val pesan = Pesan(server = e.pesanServer())
                uiState = uiState.copy(hapus = target.copy(pesan = pesan))
            } catch (e: IOException) {
                val pesan = Pesan(lokal = R.string.error_network)
                uiState = uiState.copy(hapus = target.copy(pesan = pesan))
            }
        }
    }
}