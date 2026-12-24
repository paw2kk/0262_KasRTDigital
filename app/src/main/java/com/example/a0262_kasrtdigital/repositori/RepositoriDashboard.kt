package com.example.a0262_kasrtdigital.repositori

import com.example.a0262_kasrtdigital.model.Penunggak
import com.example.a0262_kasrtdigital.model.Ringkasan
import com.example.a0262_kasrtdigital.model.ServiceApiDashboard

interface RepositoriDashboard {
    suspend fun ringkasan(): Ringkasan
    suspend fun penunggak(): List<Penunggak>
}

class JaringanRepositoriDashboard(private val api: ServiceApiDashboard) : RepositoriDashboard {
    override suspend fun ringkasan() = api.ambilRingkasan()
    override suspend fun penunggak() = api.ambilPenunggak()
}