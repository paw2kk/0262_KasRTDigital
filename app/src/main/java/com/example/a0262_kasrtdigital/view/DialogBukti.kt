package com.example.a0262_kasrtdigital.view

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import coil3.compose.AsyncImage
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.viewmodel.BuktiViewModel

@Composable
fun DialogBukti(viewModel: BuktiViewModel, onBerubah: () -> Unit) {
    val state = viewModel.uiState ?: return
    val bisaUbah = state.tagihan.status != "LUNAS"

    val galeri = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri -> uri?.let(viewModel::pilihFoto) }

    val kamera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { berhasil -> if (berhasil) viewModel.pilihFoto(viewModel.uriKamera()) }

    AlertDialog(
        onDismissRequest = viewModel::tutup,
        title = { Text(state.tagihan.namaIuran) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                viewModel.sumberFoto()?.let {
                    AsyncImage(
                        model = it,
                        contentDescription = stringResource(R.string.proof_description),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(dimensionResource(R.dimen.proof_image_height))
                    )
                }
                if (state.memproses) CircularProgressIndicator()
                state.pesan?.let {
                    Text(teksPesan(it), color = MaterialTheme.colorScheme.error)
                }

                if (bisaUbah) {
                    OutlinedButton(
                        onClick = {
                            galeri.launch(
                                PickVisualMediaRequest(
                                    ActivityResultContracts.PickVisualMedia.ImageOnly
                                )
                            )
                        },
                        enabled = !state.memproses,
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(stringResource(R.string.action_pick_gallery)) }

                    OutlinedButton(
                        onClick = { kamera.launch(viewModel.uriKamera()) },
                        enabled = !state.memproses,
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(stringResource(R.string.action_take_photo)) }
                }

                if (state.tagihan.status == "MENUNGGU_VERIFIKASI") {
                    TextButton(
                        onClick = { viewModel.mintaHapus(true) },
                        enabled = !state.memproses
                    ) { Text(stringResource(R.string.action_delete)) }
                }
            }
        },
        confirmButton = {
            if (bisaUbah) {
                TextButton(
                    onClick = { viewModel.unggah(onBerubah) },
                    enabled = state.fotoBaru != null && !state.memproses
                ) { Text(stringResource(R.string.action_upload_proof)) }
            }
        },
        dismissButton = {
            TextButton(onClick = viewModel::tutup, enabled = !state.memproses) {
                Text(stringResource(R.string.action_close))
            }
        }
    )

    if (state.konfirmasiHapus) {
        AlertDialog(
            onDismissRequest = { viewModel.mintaHapus(false) },
            title = { Text(stringResource(R.string.action_delete)) },
            text = { Text(stringResource(R.string.confirm_delete_proof)) },
            confirmButton = {
                TextButton(onClick = { viewModel.hapus(onBerubah) }) {
                    Text(stringResource(R.string.action_delete))
                }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.mintaHapus(false) }) {
                    Text(stringResource(R.string.action_cancel))
                }
            }
        )
    }
}