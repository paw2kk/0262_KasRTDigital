package com.example.a0262_kasrtdigital.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.model.Tagihan
import com.example.a0262_kasrtdigital.ui.theme.StatusBelumBayar
import com.example.a0262_kasrtdigital.ui.theme.StatusDitolak
import com.example.a0262_kasrtdigital.ui.theme.StatusLunas
import com.example.a0262_kasrtdigital.ui.theme.StatusMenunggu
import com.example.a0262_kasrtdigital.util.formatRupiah
import com.example.a0262_kasrtdigital.viewmodel.BuktiViewModel
import com.example.a0262_kasrtdigital.viewmodel.PenyediaViewModel
import com.example.a0262_kasrtdigital.viewmodel.TagihanViewModel
import java.time.LocalDate

private val daftarStatus =
    listOf(null, "BELUM_BAYAR", "MENUNGGU_VERIFIKASI", "LUNAS", "DITOLAK")

private fun labelStatus(status: String?) = when (status) {
    "BELUM_BAYAR" -> R.string.status_unpaid
    "MENUNGGU_VERIFIKASI" -> R.string.status_pending
    "LUNAS" -> R.string.status_paid
    "DITOLAK" -> R.string.status_rejected
    else -> R.string.option_all
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanTagihan(
    onKembali: () -> Unit,
    viewModel: TagihanViewModel = viewModel(factory = PenyediaViewModel.Factory),
    buktiViewModel: BuktiViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState
    val bulan = stringArrayResource(R.array.months)
    val semua = stringResource(R.string.option_all)
    val tahunIni = LocalDate.now().year

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.menu_bills)) },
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
                onValueChange = { viewModel.ubahFilter(state.copy(cari = it), tunda = 300) },
                label = { Text(stringResource(R.string.search_due)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(
                    dimensionResource(R.dimen.spacing_s)
                )
            ) {
                Pilihan(
                    label = stringResource(R.string.label_month),
                    terpilih = state.bulan?.let { bulan[it - 1] } ?: semua,
                    opsi = listOf<Int?>(null) + (1..12),
                    teks = { it?.let { n -> bulan[n - 1] } ?: semua },
                    onPilih = { viewModel.ubahFilter(state.copy(bulan = it)) },
                    modifier = Modifier.weight(1f)
                )
                Pilihan(
                    label = stringResource(R.string.label_year),
                    terpilih = state.tahun?.toString() ?: semua,
                    opsi = listOf<Int?>(null) + (tahunIni - 2..tahunIni + 1),
                    teks = { it?.toString() ?: semua },
                    onPilih = { viewModel.ubahFilter(state.copy(tahun = it)) },
                    modifier = Modifier.weight(1f)
                )
            }
            Pilihan(
                label = stringResource(R.string.label_status),
                terpilih = stringResource(labelStatus(state.status)),
                opsi = daftarStatus,
                teks = { stringResource(labelStatus(it)) },
                onPilih = { viewModel.ubahFilter(state.copy(status = it)) },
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
                    )
                ) {
                    items(state.daftar, key = { it.id }) { tagihan ->
                        KartuTagihan(tagihan) { buktiViewModel.buka(tagihan) }
                    }
                }
            }
        }
    }

    DialogBukti(buktiViewModel) { viewModel.muat() }
}

@Composable
private fun KartuTagihan(tagihan: Tagihan, onBukti: () -> Unit) {
    val bulan = stringArrayResource(R.array.months)
    val warna = when (tagihan.status) {
        "MENUNGGU_VERIFIKASI" -> StatusMenunggu
        "LUNAS" -> StatusLunas
        "DITOLAK" -> StatusDitolak
        else -> StatusBelumBayar
    }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(dimensionResource(R.dimen.spacing_m))) {
            Text(tagihan.namaIuran, style = MaterialTheme.typography.titleMedium)
            Text("${bulan[tagihan.bulan - 1]} ${tagihan.tahun}")
            Text(
                formatRupiah(tagihan.nominal),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Surface(color = warna, contentColor = Color.White, shape = MaterialTheme.shapes.small) {
                Text(
                    stringResource(labelStatus(tagihan.status)),
                    modifier = Modifier.padding(dimensionResource(R.dimen.spacing_s))
                )
            }
            tagihan.alasanPenolakan?.let {
                Text(it, color = MaterialTheme.colorScheme.error)
            }
            TextButton(onClick = onBukti) {
                Text(
                    stringResource(
                        if (tagihan.buktiFilename == null) R.string.action_upload_proof
                        else R.string.action_view_proof
                    )
                )
            }
        }
    }
}