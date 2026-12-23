package com.example.a0262_kasrtdigital.repositori

import com.example.a0262_kasrtdigital.model.ServiceApiKasRT
import com.example.a0262_kasrtdigital.model.Tagihan
import com.example.a0262_kasrtdigital.model.TagihanMassalRequest

interface RepositoriTagihan {
    suspend fun ambilMilikSaya(cari: String?, bulan: Int?, tahun: Int?, status: String?): List<Tagihan>
    suspend fun buatMassal(request: TagihanMassalRequest): Int
}

class JaringanRepositoriTagihan(private val api: ServiceApiKasRT) : RepositoriTagihan {
    override suspend fun ambilMilikSaya(cari: String?, bulan: Int?, tahun: Int?, status: String?) =
        api.ambilTagihanSaya(cari, bulan, tahun, status)

    override suspend fun buatMassal(request: TagihanMassalRequest) =
        api.buatTagihanMassal(request).jumlahDibuat
}