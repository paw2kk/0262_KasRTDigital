package com.example.a0262_kasrtdigital.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0262_kasrtdigital.repositori.RepositoriAuth
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BerandaViewModel(private val repositori: RepositoriAuth) : ViewModel() {

    val role = repositori.role.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), null
    )

    var sudahKeluar by mutableStateOf(false)
        private set

    fun keluar() {
        viewModelScope.launch {
            repositori.logout()
            sudahKeluar = true
        }
    }
}