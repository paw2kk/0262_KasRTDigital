package com.example.a0262_kasrtdigital.repositori

import com.example.a0262_kasrtdigital.model.AksiStatus
import com.example.a0262_kasrtdigital.model.ServiceApiKasRT
import com.example.a0262_kasrtdigital.model.Warga

interface RepositoriWarga {
    suspend fun ambilSemua(cari: String): List<Warga>
    suspend fun ubahStatus(id: String, aksi: AksiStatus)
}

class JaringanRepositoriWarga(private val api: ServiceApiKasRT) : RepositoriWarga {
    override suspend fun ambilSemua(cari: String) = api.ambilWarga(cari)

    override suspend fun ubahStatus(id: String, aksi: AksiStatus) {
        api.ubahStatusWarga(id, aksi.path)
    }
}