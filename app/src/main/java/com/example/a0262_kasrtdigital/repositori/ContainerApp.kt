package com.example.a0262_kasrtdigital.repositori

import android.content.Context
import com.example.a0262_kasrtdigital.model.PembaruToken
import com.example.a0262_kasrtdigital.model.PenyimpananBukti
import com.example.a0262_kasrtdigital.model.PenyimpananSesi
import com.example.a0262_kasrtdigital.model.ServiceApiDashboard
import com.example.a0262_kasrtdigital.model.ServiceApiKasRT
import com.example.a0262_kasrtdigital.model.ServiceApiSesi
import kotlinx.coroutines.runBlocking
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

const val BASE_URL = "http://paw.tailcd0c5e.ts.net:3000/"

interface ContainerApp {
    val client: OkHttpClient
    val repositoriAuth: RepositoriAuth
    val repositoriIuran: RepositoriIuran
    val repositoriWarga: RepositoriWarga
    val repositoriTagihan: RepositoriTagihan
    val repositoriPembayaran: RepositoriPembayaran
    val repositoriDashboard: RepositoriDashboard
}

class ContainerAplikasi(context: Context) : ContainerApp {

    private val sesi = PenyimpananSesi(context)

    private fun buatRetrofit(client: OkHttpClient) = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    // Client polos agar proses refresh tidak memicu dirinya sendiri
    private val apiSesi = buatRetrofit(OkHttpClient()).create(ServiceApiSesi::class.java)

    override val client = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val token = runBlocking { sesi.ambilToken() }
            val request = chain.request().newBuilder()
            if (token != null) request.header("Authorization", "Bearer $token")
            chain.proceed(request.build())
        }
        .authenticator(PembaruToken(sesi, apiSesi))
        // BASIC tidak mencatat password maupun token
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        })
        .build()

    private val retrofit = buatRetrofit(client)
    private val api = retrofit.create(ServiceApiKasRT::class.java)

    override val repositoriAuth: RepositoriAuth by lazy {
        JaringanRepositoriAuth(api, apiSesi, sesi)
    }
    override val repositoriIuran: RepositoriIuran by lazy { JaringanRepositoriIuran(api) }
    override val repositoriWarga: RepositoriWarga by lazy { JaringanRepositoriWarga(api) }
    override val repositoriTagihan: RepositoriTagihan by lazy {
        JaringanRepositoriTagihan(api, PenyimpananBukti(context))
    }
    override val repositoriPembayaran: RepositoriPembayaran by lazy {
        JaringanRepositoriPembayaran(api)
    }
    override val repositoriDashboard: RepositoriDashboard by lazy {
        JaringanRepositoriDashboard(retrofit.create(ServiceApiDashboard::class.java))
    }
}