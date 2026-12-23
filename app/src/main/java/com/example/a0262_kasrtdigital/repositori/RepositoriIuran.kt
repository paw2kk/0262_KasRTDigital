package com.example.a0262_kasrtdigital.repositori

import com.example.a0262_kasrtdigital.model.JenisIuran
import com.example.a0262_kasrtdigital.model.ServiceApiKasRT

interface RepositoriIuran {
    suspend fun ambilSemua(cari: String): List<JenisIuran>
}

class JaringanRepositoriIuran(private val api: ServiceApiKasRT) : RepositoriIuran {
    override suspend fun ambilSemua(cari: String) = api.ambilJenisIuran(cari)
}