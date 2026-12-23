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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.viewmodel.BerandaViewModel
import com.example.a0262_kasrtdigital.viewmodel.PenyediaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanBeranda(
    onBukaWarga: () -> Unit,
    onBukaIuran: () -> Unit,
    onBukaProfil: () -> Unit,
    onBukaTagihan: (Boolean) -> Unit,
    onKeluar: () -> Unit,
    viewModel: BerandaViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val role by viewModel.role.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel.sudahKeluar) {
        if (viewModel.sudahKeluar) onKeluar()
    }

    val menu = when (role) {
        "BENDAHARA" -> listOf(
            R.string.menu_residents,
            R.string.menu_dues,
            R.string.menu_bills,
            R.string.menu_payments,
            R.string.menu_profile
        )
        "WARGA" -> listOf(R.string.menu_dues, R.string.menu_bills, R.string.menu_profile)
        else -> emptyList()
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.menu_dashboard)) }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(dimensionResource(R.dimen.spacing_l)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_m))
        ) {
            role?.let { Text(stringResource(R.string.beranda_role, it)) }

            menu.forEach { judul ->
                // null berarti halamannya belum dibuat
                val aksi: (() -> Unit)? = when (judul) {
                    R.string.menu_residents -> onBukaWarga
                    R.string.menu_dues -> onBukaIuran
                    R.string.menu_profile -> onBukaProfil
                    R.string.menu_bills -> { { onBukaTagihan(role == "BENDAHARA") } }
                    else -> null
                }
                Button(
                    onClick = { aksi?.invoke() },
                    enabled = aksi != null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(dimensionResource(R.dimen.button_height))
                ) {
                    Text(stringResource(judul))
                }
            }

            OutlinedButton(
                onClick = viewModel::keluar,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.action_logout))
            }
        }
    }
}