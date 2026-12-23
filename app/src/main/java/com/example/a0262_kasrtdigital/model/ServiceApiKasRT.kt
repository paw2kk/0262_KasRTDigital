package com.example.a0262_kasrtdigital.model

import retrofit2.http.Body
import retrofit2.http.POST

interface ServiceApiKasRT {

    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): PesanResponse
}