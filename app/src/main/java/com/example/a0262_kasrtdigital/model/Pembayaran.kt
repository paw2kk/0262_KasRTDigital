package com.example.a0262_kasrtdigital.model

import com.google.gson.annotations.SerializedName

data class Pembayaran(
    val id: String,
    @SerializedName("tagihan_id") val tagihanId: String,
    @SerializedName("bukti_filename") val buktiFilename: String,
    @SerializedName("status_verifikasi") val status: String,
    @SerializedName("alasan_penolakan") val alasanPenolakan: String?,
    @SerializedName("nama_lengkap") val namaWarga: String,
    @SerializedName("nama_iuran") val namaIuran: String,
    @SerializedName("periode_bulan") val bulan: Int,
    @SerializedName("periode_tahun") val tahun: Int,
    @SerializedName("nominal_tagihan") val nominal: Double
)

data class VerifikasiRequest(
    @SerializedName("bukti_filename") val buktiFilename: String,
    @SerializedName("alasan_penolakan") val alasanPenolakan: String? = null
)

data class VerifikasiResponse(
    @SerializedName("status_tagihan") val statusTagihan: String
)