package com.example.a0262_kasrtdigital.repositori

import com.example.a0262_kasrtdigital.model.LoginRequest
import com.example.a0262_kasrtdigital.model.PenyimpananSesi
import com.example.a0262_kasrtdigital.model.RegisterRequest
import com.example.a0262_kasrtdigital.model.ServiceApiKasRT
import com.example.a0262_kasrtdigital.model.User
import kotlinx.coroutines.flow.Flow

interface RepositoriAuth {
    val role: Flow<String?>
    suspend fun login(request: LoginRequest): User
    suspend fun register(request: RegisterRequest): String
    suspend fun logout()
}

class JaringanRepositoriAuth(
    private val api: ServiceApiKasRT,
    private val sesi: PenyimpananSesi
) : RepositoriAuth {

    override val role = sesi.role

    override suspend fun login(request: LoginRequest): User {
        val response = api.login(request)
        sesi.simpan(response)
        return response.user
    }

    override suspend fun register(request: RegisterRequest) = api.register(request).message

    override suspend fun logout() = sesi.hapus()
}