package com.example.a0262_kasrtdigital.viewmodel

import androidx.annotation.StringRes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.model.LoginRequest
import com.example.a0262_kasrtdigital.model.PesanResponse
import com.example.a0262_kasrtdigital.model.User
import com.example.a0262_kasrtdigital.repositori.RepositoriAuth
import com.google.gson.Gson
import com.google.gson.JsonParseException
import java.io.IOException
import kotlinx.coroutines.launch
import retrofit2.HttpException

data class LoginUiState(
    val nik: String = "",
    val password: String = "",
    val errorNik: Boolean = false,
    val errorPassword: Boolean = false,
    val loading: Boolean = false,
    val pesanServer: String? = null,
    @StringRes val pesanLokal: Int? = null,
    val user: User? = null
)

class AuthViewModel(private val repositori: RepositoriAuth) : ViewModel() {

    var uiState by mutableStateOf(LoginUiState())
        private set

    fun ubahNik(nilai: String) {
        uiState = uiState.copy(
            nik = nilai.filter { it in '0'..'9' }.take(16),
            errorNik = false
        )
    }

    fun ubahPassword(nilai: String) {
        uiState = uiState.copy(password = nilai, errorPassword = false)
    }

    fun login() {
        if (uiState.loading) return

        val errorNik = uiState.nik.length != 16
        val errorPassword = uiState.password.isBlank()
        uiState = uiState.copy(
            errorNik = errorNik,
            errorPassword = errorPassword,
            pesanServer = null,
            pesanLokal = null
        )
        if (errorNik || errorPassword) return

        uiState = uiState.copy(loading = true)
        viewModelScope.launch {
            uiState = try {
                val user = repositori.login(LoginRequest(uiState.nik, uiState.password))
                uiState.copy(loading = false, password = "", user = user)
            } catch (e: HttpException) {
                val pesan = bacaPesan(e)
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

    // Mengambil "message" dari respons error backend
    private fun bacaPesan(e: HttpException): String? = try {
        Gson().fromJson(e.response()?.errorBody()?.string(), PesanResponse::class.java)?.message
    } catch (ex: JsonParseException) {
        null
    }
}