package com.example.a0262_kasrtdigital.model

import com.google.gson.annotations.SerializedName
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

data class RefreshRequest(@SerializedName("refresh_token") val refreshToken: String)

data class TokenResponse(
    val token: String,
    @SerializedName("refresh_token") val refreshToken: String
)

enum class StatusSesi { KELUAR, MASUK, WAJIB_GANTI }

interface ServiceApiSesi {
    @POST("api/auth/refresh")
    fun refresh(@Body request: RefreshRequest): Call<TokenResponse>

    @POST("api/auth/logout")
    suspend fun logout(@Body request: RefreshRequest): Response<Unit>
}