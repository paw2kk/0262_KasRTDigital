package com.example.a0262_kasrtdigital.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.viewmodel.FormIuran
import com.example.a0262_kasrtdigital.viewmodel.HapusIuran
import com.example.a0262_kasrtdigital.viewmodel.Pesan

@Composable
fun teksPesan(pesan: Pesan): String =
    pesan.server ?: stringResource(pesan.lokal ?: R.string.error_server)

@Composable
fun DialogFormIuran(
    form: FormIuran,
    onUbah: (FormIuran) -> Unit,
    onSimpan: () -> Unit,
    onBatal: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onBatal,
        title = {
            Text(
                stringResource(
                    if (form.id == null) R.string.title_add_due else R.string.title_edit_due
                )
            )
        },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                KolomInput(
                    form.nama, { onUbah(form.copy(nama = it.take(100))) },
                    R.string.label_due_name, form.errorNama, R.string.error_required
                )
                KolomInput(
                    form.nominal,
                    { teks -> onUbah(form.copy(nominal = teks.filter { it in '0'..'9' }.take(10))) },
                    R.string.label_amount, form.errorNominal, R.string.error_amount,
                    KeyboardType.Number
                )
                KolomInput(
                    form.periode, { onUbah(form.copy(periode = it.take(30))) },
                    R.string.label_period, form.errorPeriode, R.string.error_required
                )
                KolomInput(
                    form.deskripsi, { onUbah(form.copy(deskripsi = it.take(500))) },
                    R.string.label_description, false, R.string.error_required
                )
                form.pesan?.let {
                    Text(teksPesan(it), color = MaterialTheme.colorScheme.error)
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onSimpan, enabled = !form.menyimpan) {
                Text(stringResource(R.string.action_save))
            }
        },
        dismissButton = {
            TextButton(onClick = onBatal, enabled = !form.menyimpan) {
                Text(stringResource(R.string.action_cancel))
            }
        }
    )
}

@Composable
fun DialogHapusIuran(target: HapusIuran, onHapus: () -> Unit, onBatal: () -> Unit) {
    AlertDialog(
        onDismissRequest = onBatal,
        title = { Text(stringResource(R.string.action_delete)) },
        text = {
            Column {
                Text(stringResource(R.string.confirm_delete_due, target.iuran.namaIuran))
                target.pesan?.let {
                    Text(teksPesan(it), color = MaterialTheme.colorScheme.error)
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onHapus, enabled = !target.memproses) {
                Text(stringResource(R.string.action_delete))
            }
        },
        dismissButton = {
            TextButton(onClick = onBatal, enabled = !target.memproses) {
                Text(stringResource(R.string.action_cancel))
            }
        }
    )
}