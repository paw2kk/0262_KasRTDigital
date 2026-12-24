package com.example.a0262_kasrtdigital.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.util.formatRupiah
import com.example.a0262_kasrtdigital.viewmodel.DashboardViewModel
import com.example.a0262_kasrtdigital.viewmodel.PenyediaViewModel
import kotlinx.coroutines.delay

@Composable
fun RingkasanDashboard(
    onBukaVerifikasi: () -> Unit,
    viewModel: DashboardViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState
    val pemilik = LocalLifecycleOwner.current

    // Hanya berjalan selama halaman terlihat
    LaunchedEffect(pemilik) {
        pemilik.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            while (true) {
                viewModel.muat()
                delay(30_000)
            }
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_s))) {
        state.pesan?.let {
            Text(teksPesan(it), color = MaterialTheme.colorScheme.error)
        }

        Card(onClick = viewModel::ubahTampilDaftar, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(dimensionResource(R.dimen.spacing_m))) {
                Text(stringResource(R.string.label_overdue_residents))
                Text(
                    state.ringkasan?.wargaMenunggak?.toString() ?: "-",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    stringResource(
                        if (state.tampilDaftar) R.string.action_hide else R.string.action_show
                    )
                )
            }
        }

        if (state.tampilDaftar) {
            if (state.penunggak.isEmpty()) Text(stringResource(R.string.empty_data))
            state.penunggak.forEach {
                Column(Modifier.padding(horizontal = dimensionResource(R.dimen.spacing_m))) {
                    Text(it.namaLengkap, style = MaterialTheme.typography.titleMedium)
                    Text(it.noHp)
                    Text(
                        stringResource(
                            R.string.overdue_detail,
                            it.jumlahTagihan,
                            formatRupiah(it.totalTunggakan)
                        )
                    )
                }
            }
        }

        Card(onClick = onBukaVerifikasi, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(dimensionResource(R.dimen.spacing_m))) {
                Text(stringResource(R.string.label_waiting_verification))
                Text(
                    state.ringkasan?.menungguVerifikasi?.toString() ?: "-",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
                Text(stringResource(R.string.action_open_verification))
            }
        }
    }
}