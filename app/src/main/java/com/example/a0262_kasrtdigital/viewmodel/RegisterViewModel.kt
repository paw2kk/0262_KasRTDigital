package com.example.a0262_kasrtdigital.viewmodel

import androidx.annotation.StringRes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.model.RegisterRequest
import com.example.a0262_kasrtdigital.repositori.RepositoriAuth
import java.io.IOException
import kotlinx.coroutines.launch
import retrofit2.HttpException

data class RegisterUiState(
    val nik: String = "",
    val nama: String = "",
    val noHp: String = "",
    val password: String = "",
    val diperiksa: Boolean = false,
    val loading: Boolean = false,
    val pesanServer: String? = null,
    @StringRes val pesanLokal: Int? = null,
    val pesanSukses: String? = null
) {
    val errorNik get() = diperiksa && nik.length != 16
    val errorNama get() = diperiksa && nama.isBlank()
    val errorNoHp get() = diperiksa && noHp.length !in 9..15
    val errorPassword
        get() = diperiksa && (password.length < 8 || password.toByteArray().size > 72)
    val adaError get() = errorNik || errorNama || errorNoHp || errorPassword
}

class RegisterViewModel(private val repositori: RepositoriAuth) : ViewModel() {

    var uiState by mutableStateOf(RegisterUiState())
        private set

    fun ubahNik(nilai: String) {
        uiState = uiState.copy(nik = nilai.filter { it in '0'..'9' }.take(16))
    }

    fun ubahNama(nilai: String) {
        uiState = uiState.copy(nama = nilai.take(120))
    }

    fun ubahNoHp(nilai: String) {
        uiState = uiState.copy(noHp = nilai.filter { it in '0'..'9' }.take(15))
    }

    fun ubahPassword(nilai: String) {
        uiState = uiState.copy(password = nilai)
    }

    fun daftar() {
        if (uiState.loading) return
        uiState = uiState.copy(diperiksa = true, pesanServer = null, pesanLokal = null)
        if (uiState.adaError) return

        uiState = uiState.copy(loading = true)
        viewModelScope.launch {
            uiState = try {
                val data = uiState
                val pesan = repositori.register(
                    RegisterRequest(data.nik, data.nama.trim(), data.noHp, data.password)
                )
                RegisterUiState(pesanSukses = pesan)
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