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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.model.JenisIuran
import com.example.a0262_kasrtdigital.util.formatRupiah
import com.example.a0262_kasrtdigital.viewmodel.IuranViewModel
import com.example.a0262_kasrtdigital.viewmodel.PenyediaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanIuran(
    onKembali: () -> Unit,
    viewModel: IuranViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState
    val role by viewModel.role.collectAsStateWithLifecycle()
    val bendahara = role == "BENDAHARA"

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.menu_dues)) },
                navigationIcon = {
                    TextButton(onClick = onKembali) {
                        Text(stringResource(R.string.action_back))
                    }
                }
            )
        },
        floatingActionButton = {
            if (bendahara) {
                ExtendedFloatingActionButton(onClick = viewModel::bukaTambah) {
                    Text(stringResource(R.string.action_add))
                }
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
                label = { Text(stringResource(R.string.search_due)) },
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
                    // Ruang bawah agar kartu terakhir tidak tertutup tombol Tambah
                    contentPadding = PaddingValues(
                        bottom = dimensionResource(R.dimen.logo_size)
                    )
                ) {
                    items(state.daftar, key = { it.id }) { iuran ->
                        KartuIuran(
                            iuran = iuran,
                            bendahara = bendahara,
                            onUbah = { viewModel.bukaUbah(iuran) },
                            onHapus = { viewModel.mintaHapus(iuran) }
                        )
                    }
                }
            }
        }
    }

    state.form?.let {
        DialogFormIuran(it, viewModel::ubahForm, viewModel::simpan, viewModel::tutupForm)
    }
    state.hapus?.let {
        DialogHapusIuran(it, viewModel::hapus, viewModel::batalHapus)
    }
}

@Composable
private fun KartuIuran(
    iuran: JenisIuran,
    bendahara: Boolean,
    onUbah: () -> Unit,
    onHapus: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(dimensionResource(R.dimen.spacing_m))) {
            Text(iuran.namaIuran, style = MaterialTheme.typography.titleMedium)
            Text(
                formatRupiah(iuran.nominal),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(iuran.periode)
            iuran.deskripsi?.let { Text(it, style = MaterialTheme.typography.bodySmall) }

            if (bendahara) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onUbah) {
                        Text(stringResource(R.string.action_edit))
                    }
                    TextButton(onClick = onHapus) {
                        Text(stringResource(R.string.action_delete))
                    }
                }
            }
        }
    }
}