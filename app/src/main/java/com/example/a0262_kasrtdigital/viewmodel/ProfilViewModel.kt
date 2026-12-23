package com.example.a0262_kasrtdigital.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.model.Profil
import com.example.a0262_kasrtdigital.model.ProfilRequest
import com.example.a0262_kasrtdigital.repositori.RepositoriAuth
import java.io.IOException
import kotlinx.coroutines.launch
import retrofit2.HttpException

data class ProfilUiState(
    val profil: Profil? = null,
    val nama: String = "",
    val noHp: String = "",
    val passwordLama: String = "",
    val passwordBaru: String = "",
    val diperiksa: Boolean = false,
    val memproses: Boolean = true,
    val pesan: Pesan? = null,
    val tersimpan: Boolean = false,
    val selesaiWajib: Boolean = false
) {
    val wajib get() = profil?.wajibGantiPassword == true
    private val gantiPassword
        get() = wajib || passwordLama.isNotEmpty() || passwordBaru.isNotEmpty()

    val errorNama get() = diperiksa && nama.isBlank()
    val errorNoHp get() = diperiksa && noHp.removePrefix("+").length !in 9..15
    val errorLama get() = diperiksa && gantiPassword && passwordLama.isEmpty()
    val errorBaru
        get() = diperiksa && gantiPassword &&
                (passwordBaru.length < 8 || passwordBaru.toByteArray().size > 72 ||
                        passwordBaru == passwordLama)
    val adaError get() = errorNama || errorNoHp || errorLama || errorBaru
}

class ProfilViewModel(private val repositori: RepositoriAuth) : ViewModel() {

    var uiState by mutableStateOf(ProfilUiState())
        private set

    init {
        muat()
    }

    fun muat() {
        uiState = uiState.copy(memproses = true, pesan = null)
        viewModelScope.launch {
            uiState = try {
                val profil = repositori.ambilProfil()
                uiState.copy(
                    profil = profil,
                    nama = profil.namaLengkap,
                    noHp = profil.noHp,
                    memproses = false
                )
            } catch (e: HttpException) {
                uiState.copy(memproses = false, pesan = Pesan(server = e.pesanServer()))
            } catch (e: IOException) {
                uiState.copy(memproses = false, pesan = Pesan(lokal = R.string.error_network))
            }
        }
    }

    fun ubahForm(baru: ProfilUiState) {
        uiState = baru.copy(tersimpan = false)
    }

    fun simpan() {
        if (uiState.memproses) return
        val form = uiState.copy(diperiksa = true, pesan = null, tersimpan = false)
        uiState = form
        if (form.adaError) return

        uiState = form.copy(memproses = true)
        viewModelScope.launch {
            uiState = try {
                val profil = repositori.ubahProfil(
                    ProfilRequest(
                        namaLengkap = form.nama.trim(),
                        noHp = form.noHp,
                        passwordLama = form.passwordLama.ifEmpty { null },
                        passwordBaru = form.passwordBaru.ifEmpty { null }
                    )
                )
                ProfilUiState(
                    profil = profil,
                    nama = profil.namaLengkap,
                    noHp = profil.noHp,
                    memproses = false,
                    tersimpan = true,
                    selesaiWajib = form.wajib
                )
            } catch (e: HttpException) {
                form.copy(memproses = false, pesan = Pesan(server = e.pesanServer()))
            } catch (e: IOException) {
                form.copy(memproses = false, pesan = Pesan(lokal = R.string.error_network))
            }
        }
    }
}