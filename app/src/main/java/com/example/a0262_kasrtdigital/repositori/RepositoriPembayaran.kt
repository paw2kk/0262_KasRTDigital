package com.example.a0262_kasrtdigital.repositori

import com.example.a0262_kasrtdigital.model.Pembayaran
import com.example.a0262_kasrtdigital.model.ServiceApiKasRT
import com.example.a0262_kasrtdigital.model.VerifikasiRequest

interface RepositoriPembayaran {
    suspend fun ambil(status: String): List<Pembayaran>
    suspend fun setujui(pembayaran: Pembayaran)
    suspend fun tolak(pembayaran: Pembayaran, alasan: String)
    fun urlFoto(pembayaran: Pembayaran): String
}

class JaringanRepositoriPembayaran(private val api: ServiceApiKasRT) : RepositoriPembayaran {
    override suspend fun ambil(status: String) = api.ambilPembayaran(status)

    override suspend fun setujui(pembayaran: Pembayaran) {
        api.setujuiPembayaran(pembayaran.id, VerifikasiRequest(pembayaran.buktiFilename))
    }

    override suspend fun tolak(pembayaran: Pembayaran, alasan: String) {
        api.tolakPembayaran(
            pembayaran.id, VerifikasiRequest(pembayaran.buktiFilename, alasan)
        )
    }

    override fun urlFoto(pembayaran: Pembayaran) =
        "${BASE_URL}api/tagihan/${pembayaran.tagihanId}/bukti?v=${pembayaran.buktiFilename}"
}