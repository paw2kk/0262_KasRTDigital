package com.example.a0262_kasrtdigital.repositori

import com.example.a0262_kasrtdigital.model.JenisIuran
import com.example.a0262_kasrtdigital.model.JenisIuranRequest
import com.example.a0262_kasrtdigital.model.ServiceApiKasRT
import retrofit2.HttpException

interface RepositoriIuran {
    suspend fun ambilSemua(cari: String): List<JenisIuran>
    suspend fun simpan(id: String?, request: JenisIuranRequest)
    suspend fun hapus(id: String)
}

class JaringanRepositoriIuran(private val api: ServiceApiKasRT) : RepositoriIuran {
    override suspend fun ambilSemua(cari: String) = api.ambilJenisIuran(cari)

    override suspend fun simpan(id: String?, request: JenisIuranRequest) {
        if (id == null) api.tambahJenisIuran(request) else api.ubahJenisIuran(id, request)
    }

    override suspend fun hapus(id: String) {
        val response = api.hapusJenisIuran(id)
        if (!response.isSuccessful) throw HttpException(response)
    }
}