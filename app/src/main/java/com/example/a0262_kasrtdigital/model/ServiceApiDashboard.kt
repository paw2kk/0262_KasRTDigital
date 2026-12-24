package com.example.a0262_kasrtdigital.model

import retrofit2.http.GET

interface ServiceApiDashboard {
    @GET("api/dashboard")
    suspend fun ambilRingkasan(): Ringkasan

    @GET("api/dashboard/menunggak")
    suspend fun ambilPenunggak(): List<Penunggak>
}