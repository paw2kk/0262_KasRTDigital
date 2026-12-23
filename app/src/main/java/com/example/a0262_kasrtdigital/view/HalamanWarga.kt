package com.example.a0262_kasrtdigital.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.model.AksiStatus
import com.example.a0262_kasrtdigital.model.Warga
import com.example.a0262_kasrtdigital.viewmodel.PenyediaViewModel
import com.example.a0262_kasrtdigital.viewmodel.WargaViewModel

private fun labelAksi(aksi: AksiStatus) = when (aksi) {
    AksiStatus.SETUJUI -> R.string.action_approve
    AksiStatus.NONAKTIFKAN -> R.string.action_deactivate
    AksiStatus.AKTIFKAN -> R.string.action_activate
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanWarga(
    onKembali: () -> Unit,
    viewModel: WargaViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.menu_residents)) },
                navigationIcon = {
                    TextButton(onClick = onKembali) {
                        Text(stringResource(R.string.action_back))
                    }
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(onClick = viewModel::bukaTambah) {
                Text(stringResource(R.string.action_add))
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = dimensionResource(R.dimen.spacing_m)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_s)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = state.cari,
                onValueChange = viewModel::ubahCari,
                label = { Text(stringResource(R.string.search_resident)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            val pesan = state.pesan
            when {
                state.loading -> CircularProgressIndicator()
                pesan != null -> {
                    Text(teksPesan(pesan), color = MaterialTheme.colorScheme.error)
                    TextButton(onClick = { viewModel.muat() }) {
                        Text(stringResource(R.string.action_retry))
                    }
                }
                state.daftar.isEmpty() -> Text(stringResource(R.string.empty_data))
                else -> LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(
                        dimensionResource(R.dimen.spacing_s)
                    ),
                    contentPadding = PaddingValues(
                        bottom = dimensionResource(R.dimen.logo_size)
                    )
                ) {
                    items(state.daftar, key = { it.id }) { warga ->
                        KartuWarga(
                            warga = warga,
                            onUbah = { viewModel.bukaUbah(warga) },
                            onAksi = { aksi -> viewModel.minta(warga, aksi) }
                        )
                    }
                }
            }
        }
    }

    state.form?.let {
        DialogFormWarga(it, viewModel::ubahForm, viewModel::simpan, viewModel::tutupForm)
    }
    state.passwordSementara?.let {
        DialogPasswordSementara(it, viewModel::tutupPassword)
    }
    state.konfirmasi?.let { target ->
        AlertDialog(
            onDismissRequest = viewModel::batal,
            title = { Text(stringResource(labelAksi(target.aksi))) },
            text = {
                Column {
                    Text(
                        stringResource(
                            R.string.confirm_status,
                            stringResource(labelAksi(target.aksi)),
                            target.warga.namaLengkap
                        )
                    )
                    target.pesan?.let {
                        Text(teksPesan(it), color = MaterialTheme.colorScheme.error)
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = viewModel::jalankan, enabled = !target.memproses) {
                    Text(stringResource(labelAksi(target.aksi)))
                }
            },
            dismissButton = {
                TextButton(onClick = viewModel::batal, enabled = !target.memproses) {
                    Text(stringResource(R.string.action_cancel))
                }
            }
        )
    }
}

@Composable
private fun KartuWarga(warga: Warga, onUbah: () -> Unit, onAksi: (AksiStatus) -> Unit) {
    val (status, aksi) = when (warga.statusAkun) {
        "AKTIF" -> R.string.status_active to AksiStatus.NONAKTIFKAN
        "NONAKTIF" -> R.string.status_inactive to AksiStatus.AKTIFKAN
        else -> R.string.status_pending to AksiStatus.SETUJUI
    }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(dimensionResource(R.dimen.spacing_m))) {
            Text(warga.namaLengkap, style = MaterialTheme.typography.titleMedium)
            Text(warga.nik)
            Text(warga.noHp)
            Text(stringResource(status), color = MaterialTheme.colorScheme.secondary)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = onUbah) {
                    Text(stringResource(R.string.action_edit))
                }
                TextButton(onClick = { onAksi(aksi) }) {
                    Text(stringResource(labelAksi(aksi)))
                }
            }
        }
    }
}