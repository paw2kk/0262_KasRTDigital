package com.example.a0262_kasrtdigital.model

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    val nik: String,
    val password: String
)

data class RegisterRequest(
    val nik: String,
    @SerializedName("nama_lengkap") val namaLengkap: String,
    @SerializedName("no_hp") val noHp: String,
    val password: String
)

data class LoginResponse(
    val token: String,
    @SerializedName("refresh_token") val refreshToken: String?,
    val user: User
)

data class User(
    val id: String,
    @SerializedName("nama_lengkap") val namaLengkap: String,
    val role: String,
    @SerializedName("must_change_password") val wajibGantiPassword: Boolean
)

data class PesanResponse(
    val message: String
)