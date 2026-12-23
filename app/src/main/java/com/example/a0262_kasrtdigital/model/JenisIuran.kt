package com.example.a0262_kasrtdigital.model

import com.google.gson.annotations.SerializedName

data class JenisIuran(
    val id: String,
    @SerializedName("nama_iuran") val namaIuran: String,
    val nominal: Double,
    val periode: String,
    val deskripsi: String?
)

data class JenisIuranRequest(
    @SerializedName("nama_iuran") val namaIuran: String,
    val nominal: Long,
    val periode: String,
    val deskripsi: String?
)