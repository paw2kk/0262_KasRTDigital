package com.example.a0262_kasrtdigital

import android.app.Application
import com.example.a0262_kasrtdigital.repositori.ContainerAplikasi
import com.example.a0262_kasrtdigital.repositori.ContainerApp

class AplikasiKasRT : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = ContainerAplikasi(this)
    }
}