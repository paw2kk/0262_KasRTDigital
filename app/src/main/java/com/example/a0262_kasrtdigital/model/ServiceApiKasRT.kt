package com.example.a0262_kasrtdigital.model

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ServiceApiKasRT {

    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): PesanResponse

    @GET("api/jenis-iuran")
    suspend fun ambilJenisIuran(@Query("q") cari: String): List<JenisIuran>
}