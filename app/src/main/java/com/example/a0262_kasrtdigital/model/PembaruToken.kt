package com.example.a0262_kasrtdigital.model

import java.io.IOException
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route

// Dipanggil OkHttp saat server menjawab 401
class PembaruToken(
    private val sesi: PenyimpananSesi,
    private val api: ServiceApiSesi
) : Authenticator {

    // Refresh token hanya sekali pakai, jadi tidak boleh ditukar bersamaan
    @Synchronized
    override fun authenticate(route: Route?, response: Response): Request? {
        val request = response.request
        if (request.url.encodedPath.startsWith("/api/auth/")) return null
        if (response.priorResponse != null) return null

        return runBlocking {
            val terpakai = request.header("Authorization")?.removePrefix("Bearer ")
            val sekarang = sesi.ambilToken() ?: return@runBlocking null
            // Kalau token sudah diperbarui permintaan lain, langsung pakai
            val baru = if (sekarang != terpakai) sekarang else perbarui()

            baru?.let { request.newBuilder().header("Authorization", "Bearer $it").build() }
        }
    }

    private suspend fun perbarui(): String? {
        val refresh = sesi.ambilRefresh()
        if (refresh == null) {
            sesi.hapus()
            return null
        }
        return try {
            val hasil = api.refresh(RefreshRequest(refresh)).execute()
            val body = hasil.body()
            if (body != null) {
                sesi.simpanToken(body.token, body.refreshToken)
                body.token
            } else {
                if (hasil.code() == 401) sesi.hapus()
                null
            }
        } catch (e: IOException) {
            // Jaringan putus bukan alasan untuk mengeluarkan pengguna
            null
        }
    }
}