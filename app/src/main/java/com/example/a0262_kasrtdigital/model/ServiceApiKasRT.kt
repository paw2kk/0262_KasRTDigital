package com.example.a0262_kasrtdigital.model

import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

interface ServiceApiKasRT {

    // Autentikasi dan profil
    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): PesanResponse

    @GET("api/profile")
    suspend fun ambilProfil(): Profil

    @PATCH("api/profile")
    suspend fun ubahProfil(@Body request: ProfilRequest): ProfilResponse

    // Jenis iuran
    @GET("api/jenis-iuran")
    suspend fun ambilJenisIuran(@Query("q") cari: String): List<JenisIuran>

    @POST("api/jenis-iuran")
    suspend fun tambahJenisIuran(@Body request: JenisIuranRequest): JenisIuran

    @PUT("api/jenis-iuran/{id}")
    suspend fun ubahJenisIuran(
        @Path("id") id: String,
        @Body request: JenisIuranRequest
    ): JenisIuran

    @DELETE("api/jenis-iuran/{id}")
    suspend fun hapusJenisIuran(@Path("id") id: String): Response<Unit>

    // Warga
    @GET("api/warga")
    suspend fun ambilWarga(@Query("q") cari: String): List<Warga>

    @POST("api/warga")
    suspend fun tambahWarga(@Body request: WargaRequest): WargaBaruResponse

    @PATCH("api/warga/{id}")
    suspend fun ubahWarga(@Path("id") id: String, @Body request: WargaRequest): Warga

    @POST("api/warga/{id}/{aksi}")
    suspend fun ubahStatusWarga(@Path("id") id: String, @Path("aksi") aksi: String): Warga

    // Tagihan dan bukti pembayaran
    @GET("api/tagihan/saya")
    suspend fun ambilTagihanSaya(
        @Query("q") cari: String?,
        @Query("bulan") bulan: Int?,
        @Query("tahun") tahun: Int?,
        @Query("status") status: String?
    ): List<Tagihan>

    @POST("api/tagihan/massal")
    suspend fun buatTagihanMassal(@Body request: TagihanMassalRequest): TagihanMassalResponse

    @Multipart
    @POST("api/tagihan/{id}/bukti")
    suspend fun unggahBukti(
        @Path("id") id: String,
        @Part bukti: MultipartBody.Part,
        @Part("bukti_local_path") path: RequestBody
    ): PesanResponse

    @Multipart
    @PUT("api/tagihan/{id}/bukti")
    suspend fun gantiBukti(
        @Path("id") id: String,
        @Part bukti: MultipartBody.Part,
        @Part("bukti_local_path") path: RequestBody
    ): PesanResponse

    @DELETE("api/tagihan/{id}/bukti")
    suspend fun hapusBukti(@Path("id") id: String): Response<Unit>

    // Verifikasi
    @GET("api/pembayaran")
    suspend fun ambilPembayaran(@Query("status") status: String): List<Pembayaran>

    @POST("api/pembayaran/{id}/setujui")
    suspend fun setujuiPembayaran(
        @Path("id") id: String,
        @Body request: VerifikasiRequest
    ): VerifikasiResponse

    @POST("api/pembayaran/{id}/tolak")
    suspend fun tolakPembayaran(
        @Path("id") id: String,
        @Body request: VerifikasiRequest
    ): VerifikasiResponse
}