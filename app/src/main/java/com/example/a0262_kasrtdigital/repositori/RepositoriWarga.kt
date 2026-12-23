package com.example.a0262_kasrtdigital.repositori

import com.example.a0262_kasrtdigital.model.AksiStatus
import com.example.a0262_kasrtdigital.model.ServiceApiKasRT
import com.example.a0262_kasrtdigital.model.Warga
import com.example.a0262_kasrtdigital.model.WargaRequest

interface RepositoriWarga {
    suspend fun ambilSemua(cari: String): List<Warga>
    suspend fun simpan(id: String?, request: WargaRequest): String?
    suspend fun ubahStatus(id: String, aksi: AksiStatus)
}

class JaringanRepositoriWarga(private val api: ServiceApiKasRT) : RepositoriWarga {
    override suspend fun ambilSemua(cari: String) = api.ambilWarga(cari)

    // Mengembalikan password sementara hanya untuk warga baru
    override suspend fun simpan(id: String?, request: WargaRequest): String? {
        if (id == null) return api.tambahWarga(request).passwordSementara
        api.ubahWarga(id, request)
        return null
    }

    override suspend fun ubahStatus(id: String, aksi: AksiStatus) {
        api.ubahStatusWarga(id, aksi.path)
    }
}