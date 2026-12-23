package com.example.a0262_kasrtdigital.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.viewmodel.BuatTagihanViewModel
import com.example.a0262_kasrtdigital.viewmodel.PenyediaViewModel
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanBuatTagihan(
    onKembali: () -> Unit,
    viewModel: BuatTagihanViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState
    val bulan = stringArrayResource(R.array.months)
    val pilih = stringResource(R.string.option_choose)
    val tahunIni = LocalDate.now().year

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.action_create_bills)) },
                navigationIcon = {
                    TextButton(onClick = onKembali) {
                        Text(stringResource(R.string.action_back))
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(dimensionResource(R.dimen.spacing_l)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_m))
        ) {
            Pilihan(
                label = stringResource(R.string.menu_dues),
                terpilih = state.jenis?.namaIuran ?: pilih,
                opsi = state.daftarJenis,
                teks = { it.namaIuran },
                onPilih = { viewModel.ubah(state.copy(jenis = it)) },
                modifier = Modifier.fillMaxWidth()
            )
            Pilihan(
                label = stringResource(R.string.label_month),
                terpilih = bulan[state.bulan - 1],
                opsi = (1..12).toList(),
                teks = { bulan[it - 1] },
                onPilih = { viewModel.ubah(state.copy(bulan = it)) },
                modifier = Modifier.fillMaxWidth()
            )
            Pilihan(
                label = stringResource(R.string.label_year),
                terpilih = state.tahun.toString(),
                opsi = (tahunIni - 1..tahunIni + 1).toList(),
                teks = { it.toString() },
                onPilih = { viewModel.ubah(state.copy(tahun = it)) },
                modifier = Modifier.fillMaxWidth()
            )

            state.pesan?.let {
                Text(teksPesan(it), color = MaterialTheme.colorScheme.error)
                if (state.daftarJenis.isEmpty()) {
                    TextButton(onClick = { viewModel.muatJenis() }) {
                        Text(stringResource(R.string.action_retry))
                    }
                }
            }
            state.jumlahDibuat?.let {
                Text(
                    stringResource(R.string.bills_created, it),
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Button(
                onClick = { viewModel.ubah(state.copy(konfirmasi = true)) },
                enabled = state.jenis != null && !state.memproses,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(dimensionResource(R.dimen.button_height))
            ) {
                Text(stringResource(R.string.action_create_bills))
            }
        }
    }

    val jenis = state.jenis
    if (state.konfirmasi && jenis != null) {
        AlertDialog(
            onDismissRequest = { viewModel.ubah(state.copy(konfirmasi = false)) },
            title = { Text(stringResource(R.string.action_create_bills)) },
            text = {
                Text(
                    stringResource(
                        R.string.confirm_bills,
                        jenis.namaIuran, bulan[state.bulan - 1], state.tahun
                    )
                )
            },
            confirmButton = {
                TextButton(onClick = viewModel::buat) {
                    Text(stringResource(R.string.action_save))
                }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.ubah(state.copy(konfirmasi = false)) }) {
                    Text(stringResource(R.string.action_cancel))
                }
            }
        )
    }
}