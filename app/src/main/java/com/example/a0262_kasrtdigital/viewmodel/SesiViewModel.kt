package com.example.a0262_kasrtdigital.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0262_kasrtdigital.repositori.RepositoriAuth
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn

class SesiViewModel(repositori: RepositoriAuth) : ViewModel() {
    // null berarti sesi masih dibaca
    val status = repositori.status.stateIn(viewModelScope, SharingStarted.Eagerly, null)
}