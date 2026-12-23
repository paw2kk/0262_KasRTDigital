package com.example.a0262_kasrtdigital.model

import com.google.gson.annotations.SerializedName

data class Warga(
    val id: String,
    val nik: String,
    @SerializedName("nama_lengkap") val namaLengkap: String,
    @SerializedName("no_hp") val noHp: String,
    @SerializedName("status_akun") val statusAkun: String
)

data class WargaRequest(
    val nik: String,
    @SerializedName("nama_lengkap") val namaLengkap: String,
    @SerializedName("no_hp") val noHp: String
)

data class WargaBaruResponse(
    @SerializedName("password_sementara") val passwordSementara: String
)

enum class AksiStatus(val path: String) {
    SETUJUI("setujui"),
    NONAKTIFKAN("nonaktifkan"),
    AKTIFKAN("aktifkan")
}