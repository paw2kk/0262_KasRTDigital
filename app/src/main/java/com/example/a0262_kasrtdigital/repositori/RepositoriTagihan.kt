package com.example.a0262_kasrtdigital.repositori

import android.net.Uri
import com.example.a0262_kasrtdigital.model.PenyimpananBukti
import com.example.a0262_kasrtdigital.model.ServiceApiKasRT
import com.example.a0262_kasrtdigital.model.Tagihan
import com.example.a0262_kasrtdigital.model.TagihanMassalRequest
import java.io.File
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.HttpException

interface RepositoriTagihan {
    suspend fun ambilMilikSaya(cari: String?, bulan: Int?, tahun: Int?, status: String?): List<Tagihan>
    suspend fun buatMassal(request: TagihanMassalRequest): Int

    fun uriKamera(): Uri
    suspend fun siapkanFoto(uri: Uri): File
    fun buangFoto(path: String?)
    fun sumberFoto(tagihan: Tagihan): Any?
    suspend fun unggahBukti(tagihan: Tagihan, foto: File)
    suspend fun hapusBukti(tagihan: Tagihan)
}

class JaringanRepositoriTagihan(
    private val api: ServiceApiKasRT,
    private val penyimpanan: PenyimpananBukti
) : RepositoriTagihan {

    override suspend fun ambilMilikSaya(cari: String?, bulan: Int?, tahun: Int?, status: String?) =
        api.ambilTagihanSaya(cari, bulan, tahun, status)

    override suspend fun buatMassal(request: TagihanMassalRequest) =
        api.buatTagihanMassal(request).jumlahDibuat

    override fun uriKamera() = penyimpanan.uriKamera()

    override suspend fun siapkanFoto(uri: Uri) = penyimpanan.simpanSalinan(uri)

    override fun buangFoto(path: String?) = penyimpanan.hapus(path)

    // Utamakan salinan lokal, baru ambil dari server
    override fun sumberFoto(tagihan: Tagihan): Any? {
        val nama = tagihan.buktiFilename ?: return null
        return penyimpanan.baca(tagihan.buktiLocalPath)
            ?: "${BASE_URL}api/tagihan/${tagihan.id}/bukti?v=$nama"
    }

    override suspend fun unggahBukti(tagihan: Tagihan, foto: File) {
        val berkas = MultipartBody.Part.createFormData(
            "bukti", foto.name, foto.asRequestBody("image/jpeg".toMediaType())
        )
        val path = foto.absolutePath.toRequestBody("text/plain".toMediaType())

        if (tagihan.status == "MENUNGGU_VERIFIKASI") {
            api.gantiBukti(tagihan.id, berkas, path)
        } else {
            api.unggahBukti(tagihan.id, berkas, path)
        }
        penyimpanan.hapus(tagihan.buktiLocalPath)
    }

    override suspend fun hapusBukti(tagihan: Tagihan) {
        val response = api.hapusBukti(tagihan.id)
        if (!response.isSuccessful) throw HttpException(response)
        penyimpanan.hapus(tagihan.buktiLocalPath)
    }
}