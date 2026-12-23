package com.example.a0262_kasrtdigital.viewmodel

import com.example.a0262_kasrtdigital.model.PesanResponse
import com.google.gson.Gson
import com.google.gson.JsonParseException
import retrofit2.HttpException

fun HttpException.pesanServer(): String? = try {
    Gson().fromJson(response()?.errorBody()?.string(), PesanResponse::class.java)?.message
} catch (e: JsonParseException) {
    null
}