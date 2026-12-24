package com.example.a0262_kasrtdigital.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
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
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.model.Pembayaran
import com.example.a0262_kasrtdigital.util.formatRupiah
import com.example.a0262_kasrtdigital.viewmodel.PenyediaViewModel
import com.example.a0262_kasrtdigital.viewmodel.VerifikasiViewModel

private val daftarStatus = listOf("MENUNGGU_VERIFIKASI", "DISETUJUI", "DITOLAK")

private fun labelStatus(status: String) = when (status) {
    "DISETUJUI" -> R.string.status_approved
    "DITOLAK" -> R.string.status_rejected
    else -> R.string.status_pending
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanVerifikasi(
    onKembali: () -> Unit,
    viewModel: VerifikasiViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.menu_payments)) },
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
                label = { Text(stringResource(R.string.search_payment)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Pilihan(
                label = stringResource(R.string.label_status),
                terpilih = stringResource(labelStatus(state.status)),
                opsi = daftarStatus,
                teks = { stringResource(labelStatus(it)) },
                onPilih = viewModel::ubahStatus,
                modifier = Modifier.fillMaxWidth()
            )

            val pesan = state.pesan
            when {
                state.loading -> CircularProgressIndicator()
                pesan != null -> {
                    Text(teksPesan(pesan), color = MaterialTheme.colorScheme.error)
                    TextButton(onClick = viewModel::muat) {
                        Text(stringResource(R.string.action_retry))
                    }
                }
                state.hasil.isEmpty() -> Text(stringResource(R.string.empty_data))
                else -> LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(
                        dimensionResource(R.dimen.spacing_s)
                    )
                ) {
                    items(state.hasil, key = { it.id }) { pembayaran ->
                        KartuPembayaran(pembayaran) { viewModel.tinjau(pembayaran) }
                    }
                }
            }
        }
    }

    DialogTinjauan(viewModel)
}

@Composable
private fun KartuPembayaran(pembayaran: Pembayaran, onTinjau: () -> Unit) {
    val bulan = stringArrayResource(R.array.months)

    Card(onClick = onTinjau, modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(dimensionResource(R.dimen.spacing_m))) {
            Text(pembayaran.namaWarga, style = MaterialTheme.typography.titleMedium)
            Text("${pembayaran.namaIuran}, ${bulan[pembayaran.bulan - 1]} ${pembayaran.tahun}")
            Text(
                formatRupiah(pembayaran.nominal),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(stringResource(labelStatus(pembayaran.status)))
        }
    }
}

@Composable
private fun DialogTinjauan(viewModel: VerifikasiViewModel) {
    val target = viewModel.uiState.tinjauan ?: return
    val pembayaran = target.pembayaran
    val menunggu = pembayaran.status == "MENUNGGU_VERIFIKASI"

    AlertDialog(
        onDismissRequest = viewModel::tutup,
        title = { Text(pembayaran.namaWarga) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Text("${pembayaran.namaIuran}: ${formatRupiah(pembayaran.nominal)}")
                AsyncImage(
                    model = viewModel.urlFoto(pembayaran),
                    contentDescription = stringResource(R.string.proof_description),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(dimensionResource(R.dimen.proof_image_height))
                )
                pembayaran.alasanPenolakan?.let { Text(it) }

                if (target.menolak) {
                    KolomInput(
                        target.alasan,
                        { viewModel.ubahTinjauan(target.copy(alasan = it.take(500))) },
                        R.string.label_reject_reason,
                        target.errorAlasan,
                        R.string.error_required
                    )
                }
                if (target.memproses) CircularProgressIndicator()
                target.pesan?.let {
                    Text(teksPesan(it), color = MaterialTheme.colorScheme.error)
                }
            }
        },
        confirmButton = {
            if (menunggu) {
                Row {
                    TextButton(onClick = viewModel::tolak, enabled = !target.memproses) {
                        Text(stringResource(R.string.action_reject))
                    }
                    if (!target.menolak) {
                        TextButton(onClick = viewModel::setujui, enabled = !target.memproses) {
                            Text(stringResource(R.string.action_approve))
                        }
                    }
                }
            }
        },
        dismissButton = {
            TextButton(onClick = viewModel::tutup, enabled = !target.memproses) {
                Text(stringResource(R.string.action_close))
            }
        }
    )
}