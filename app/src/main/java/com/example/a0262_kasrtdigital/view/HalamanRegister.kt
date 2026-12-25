package com.example.a0262_kasrtdigital.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.viewmodel.PenyediaViewModel
import com.example.a0262_kasrtdigital.viewmodel.RegisterViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanRegister(
    onKembali: () -> Unit,
    viewModel: RegisterViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.title_register)) },
                navigationIcon = {
                    TextButton(onClick = onKembali) {
                        Text(stringResource(R.string.action_back))
                    }
                }
            )
        }
    ) { innerPadding ->
        val modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(dimensionResource(R.dimen.spacing_l))

        val sukses = state.pesanSukses
        if (sukses != null) {
            RegisterBerhasil(sukses, onKembali, modifier)
        } else {
            FormRegister(viewModel, modifier)
        }
    }
}

@Composable
private fun FormRegister(viewModel: RegisterViewModel, modifier: Modifier) {
    val state = viewModel.uiState
    val bentuk = RoundedCornerShape(dimensionResource(R.dimen.corner_radius))

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_s))
    ) {
        LogoAplikasi(Modifier.align(Alignment.CenterHorizontally))

        Text(
            text = stringResource(R.string.register_subtitle),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = dimensionResource(R.dimen.spacing_s))
        )

        KolomInput(
            state.nik, viewModel::ubahNik, R.string.label_nik,
            state.errorNik, R.string.error_nik, KeyboardType.Number
        )
        KolomInput(
            state.nama, viewModel::ubahNama, R.string.label_full_name,
            state.errorNama, R.string.error_required
        )
        KolomInput(
            state.noHp, viewModel::ubahNoHp, R.string.label_phone,
            state.errorNoHp, R.string.error_phone, KeyboardType.Phone
        )
        KolomInput(
            state.password, viewModel::ubahPassword, R.string.label_password,
            state.errorPassword, R.string.error_password, KeyboardType.Password
        )

        val error = state.pesanServer ?: state.pesanLokal?.let { stringResource(it) }
        if (error != null) {
            Surface(
                color = MaterialTheme.colorScheme.errorContainer,
                contentColor = MaterialTheme.colorScheme.onErrorContainer,
                shape = bentuk,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(error, Modifier.padding(dimensionResource(R.dimen.spacing_m)))
            }
        }

        Button(
            onClick = viewModel::daftar,
            enabled = !state.loading,
            shape = bentuk,
            modifier = Modifier
                .fillMaxWidth()
                .height(dimensionResource(R.dimen.button_height))
        ) {
            if (state.loading) {
                CircularProgressIndicator(Modifier.size(dimensionResource(R.dimen.icon_size)))
            } else {
                Text(stringResource(R.string.action_register))
            }
        }
    }
}

@Composable
private fun RegisterBerhasil(pesan: String, onKembali: () -> Unit, modifier: Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(
            dimensionResource(R.dimen.spacing_m), Alignment.CenterVertically
        ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.register_success_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )
        Text(pesan, textAlign = TextAlign.Center)
        Button(
            onClick = onKembali,
            shape = RoundedCornerShape(dimensionResource(R.dimen.corner_radius)),
            modifier = Modifier
                .fillMaxWidth()
                .height(dimensionResource(R.dimen.button_height))
        ) {
            Text(stringResource(R.string.action_back_to_login))
        }
    }
}