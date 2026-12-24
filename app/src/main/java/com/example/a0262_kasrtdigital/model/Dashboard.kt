package com.example.a0262_kasrtdigital.model

import com.google.gson.annotations.SerializedName

data class Ringkasan(
    @SerializedName("warga_menunggak") val wargaMenunggak: Int,
    @SerializedName("menunggu_verifikasi") val menungguVerifikasi: Int
)

data class Penunggak(
    val id: String,
    @SerializedName("nama_lengkap") val namaLengkap: String,
    @SerializedName("no_hp") val noHp: String,
    @SerializedName("jumlah_tagihan") val jumlahTagihan: Int,
    @SerializedName("total_tunggakan") val totalTunggakan: Double
)