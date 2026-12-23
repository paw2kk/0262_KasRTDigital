package com.example.a0262_kasrtdigital.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.viewmodel.PenyediaViewModel
import com.example.a0262_kasrtdigital.viewmodel.ProfilViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanProfil(
    onKembali: () -> Unit,
    onSelesaiWajib: () -> Unit,
    viewModel: ProfilViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState

    LaunchedEffect(state.selesaiWajib) {
        if (state.selesaiWajib) onSelesaiWajib()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.menu_profile)) },
                navigationIcon = {
                    if (!state.wajib) {
                        TextButton(onClick = onKembali) {
                            Text(stringResource(R.string.action_back))
                        }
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
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_s))
        ) {
            val pesan = state.pesan
            if (pesan != null) {
                Text(teksPesan(pesan), color = MaterialTheme.colorScheme.error)
            }

            val profil = state.profil
            if (profil == null) {
                if (state.memproses) {
                    CircularProgressIndicator()
                } else {
                    TextButton(onClick = viewModel::muat) {
                        Text(stringResource(R.string.action_retry))
                    }
                }
                return@Column
            }

            if (state.wajib) {
                Text(
                    stringResource(R.string.must_change_note),
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            Text("${stringResource(R.string.label_nik)}: ${profil.nik}")
            KolomInput(
                state.nama, { viewModel.ubahForm(state.copy(nama = it.take(120))) },
                R.string.label_full_name, state.errorNama, R.string.error_required
            )
            KolomInput(
                state.noHp, { viewModel.ubahForm(state.copy(noHp = it.take(16))) },
                R.string.label_phone, state.errorNoHp, R.string.error_phone,
                KeyboardType.Phone
            )

            Text(
                stringResource(R.string.title_change_password),
                style = MaterialTheme.typography.titleMedium
            )
            KolomInput(
                state.passwordLama, { viewModel.ubahForm(state.copy(passwordLama = it)) },
                R.string.label_password_old, state.errorLama, R.string.error_required,
                KeyboardType.Password
            )
            KolomInput(
                state.passwordBaru, { viewModel.ubahForm(state.copy(passwordBaru = it)) },
                R.string.label_password_new, state.errorBaru, R.string.error_new_password,
                KeyboardType.Password
            )

            if (state.tersimpan) {
                Text(
                    stringResource(R.string.profile_saved),
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Button(
                onClick = viewModel::simpan,
                enabled = !state.memproses,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(dimensionResource(R.dimen.button_height))
            ) {
                Text(stringResource(R.string.action_save))
            }
        }
    }
}