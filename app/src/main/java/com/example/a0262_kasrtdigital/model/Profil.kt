package com.example.a0262_kasrtdigital.model

import com.google.gson.annotations.SerializedName

data class Profil(
    val nik: String,
    @SerializedName("nama_lengkap") val namaLengkap: String,
    @SerializedName("no_hp") val noHp: String,
    @SerializedName("must_change_password") val wajibGantiPassword: Boolean
)

data class ProfilRequest(
    @SerializedName("nama_lengkap") val namaLengkap: String,
    @SerializedName("no_hp") val noHp: String,
    @SerializedName("password_lama") val passwordLama: String?,
    @SerializedName("password_baru") val passwordBaru: String?
)

data class ProfilResponse(
    val user: Profil,
    val token: String?,
    @SerializedName("refresh_token") val refreshToken: String?
)