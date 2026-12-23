package com.example.a0262_kasrtdigital.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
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
import com.example.a0262_kasrtdigital.viewmodel.FormWarga

@Composable
fun DialogFormWarga(
    form: FormWarga,
    onUbah: (FormWarga) -> Unit,
    onSimpan: () -> Unit,
    onBatal: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onBatal,
        title = {
            Text(
                stringResource(
                    if (form.id == null) R.string.title_add_resident
                    else R.string.title_edit_resident
                )
            )
        },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                KolomInput(
                    form.nik,
                    { teks -> onUbah(form.copy(nik = teks.filter { it in '0'..'9' }.take(16))) },
                    R.string.label_nik, form.errorNik, R.string.error_nik,
                    KeyboardType.Number
                )
                KolomInput(
                    form.nama, { onUbah(form.copy(nama = it.take(120))) },
                    R.string.label_full_name, form.errorNama, R.string.error_required
                )
                KolomInput(
                    form.noHp,
                    { teks ->
                        onUbah(form.copy(noHp = teks.filter { it in '0'..'9' || it == '+' }.take(16)))
                    },
                    R.string.label_phone, form.errorNoHp, R.string.error_phone,
                    KeyboardType.Phone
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
fun DialogPasswordSementara(password: String, onTutup: () -> Unit) {
    AlertDialog(
        // Sengaja kosong agar tidak tertutup karena salah sentuh
        onDismissRequest = {},
        title = { Text(stringResource(R.string.title_temp_password)) },
        text = {
            Column {
                Text(stringResource(R.string.temp_password_note))
                SelectionContainer {
                    Text(password, style = MaterialTheme.typography.headlineMedium)
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onTutup) {
                Text(stringResource(R.string.action_close))
            }
        }
    )
}