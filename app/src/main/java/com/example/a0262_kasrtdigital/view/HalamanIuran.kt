package com.example.a0262_kasrtdigital.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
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

            val error = state.pesanServer ?: state.pesanLokal?.let { stringResource(it) }
            when {
                state.loading -> CircularProgressIndicator()
                error != null -> {
                    Text(error, color = MaterialTheme.colorScheme.error)
                    TextButton(onClick = { viewModel.muat() }) {
                        Text(stringResource(R.string.action_retry))
                    }
                }
                state.daftar.isEmpty() -> Text(stringResource(R.string.empty_data))
                else -> LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(
                        dimensionResource(R.dimen.spacing_s)
                    )
                ) {
                    items(state.daftar, key = { it.id }) { iuran -> KartuIuran(iuran) }
                }
            }
        }
    }
}

@Composable
private fun KartuIuran(iuran: JenisIuran) {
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
        }
    }
}