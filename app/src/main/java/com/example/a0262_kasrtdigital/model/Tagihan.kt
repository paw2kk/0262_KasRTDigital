package com.example.a0262_kasrtdigital.model

import com.google.gson.annotations.SerializedName

data class Tagihan(
    val id: String,
    @SerializedName("nama_iuran") val namaIuran: String,
    @SerializedName("periode_bulan") val bulan: Int,
    @SerializedName("periode_tahun") val tahun: Int,
    @SerializedName("nominal_tagihan") val nominal: Double,
    @SerializedName("status_tagihan") val status: String,
    @SerializedName("alasan_penolakan") val alasanPenolakan: String?,
    @SerializedName("bukti_filename") val buktiFilename: String?,
    @SerializedName("bukti_local_path") val buktiLocalPath: String?
)
data class TagihanMassalRequest(
    @SerializedName("jenis_iuran_id") val jenisIuranId: String,
    @SerializedName("periode_bulan") val bulan: Int,
    @SerializedName("periode_tahun") val tahun: Int
)

data class TagihanMassalResponse(
    @SerializedName("jumlah_dibuat") val jumlahDibuat: Int
)