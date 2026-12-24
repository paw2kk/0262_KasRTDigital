package com.example.a0262_kasrtdigital.model

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "sesi")

class PenyimpananSesi(private val context: Context) {

    private val kunciToken = stringPreferencesKey("token")
    private val kunciRefresh = stringPreferencesKey("refresh_token")
    private val kunciRole = stringPreferencesKey("role")
    private val kunciWajib = booleanPreferencesKey("wajib_ganti")

    val role = context.dataStore.data.map { it[kunciRole] }

    val status = context.dataStore.data.map {
        when {
            it[kunciToken] == null -> StatusSesi.KELUAR
            it[kunciWajib] == true -> StatusSesi.WAJIB_GANTI
            else -> StatusSesi.MASUK
        }
    }.distinctUntilChanged()

    suspend fun ambilToken(): String? = context.dataStore.data.first()[kunciToken]

    suspend fun ambilRefresh(): String? = context.dataStore.data.first()[kunciRefresh]

    suspend fun simpan(response: LoginResponse) {
        context.dataStore.edit {
            it[kunciToken] = response.token
            it[kunciRole] = response.user.role
            it[kunciWajib] = response.user.wajibGantiPassword
            val refresh = response.refreshToken
            if (refresh != null) it[kunciRefresh] = refresh else it.remove(kunciRefresh)
        }
    }

    suspend fun simpanToken(token: String, refresh: String?) {
        context.dataStore.edit {
            it[kunciToken] = token
            if (refresh != null) it[kunciRefresh] = refresh else it.remove(kunciRefresh)
        }
    }

    suspend fun simpanWajibGanti(wajib: Boolean) {
        context.dataStore.edit { it[kunciWajib] = wajib }
    }

    suspend fun hapus() {
        context.dataStore.edit { it.clear() }
    }
}