package com.example.a0262_kasrtdigital

import android.app.Application
import coil3.ImageLoader
import coil3.PlatformContext
import coil3.SingletonImageLoader
import coil3.network.okhttp.OkHttpNetworkFetcherFactory
import com.example.a0262_kasrtdigital.repositori.ContainerAplikasi
import com.example.a0262_kasrtdigital.repositori.ContainerApp

class AplikasiKasRT : Application(), SingletonImageLoader.Factory {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = ContainerAplikasi(this)
    }

    override fun newImageLoader(context: PlatformContext): ImageLoader =
        ImageLoader.Builder(context)
            .components { add(OkHttpNetworkFetcherFactory(callFactory = { container.client })) }
            .build()
}