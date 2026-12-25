package com.example.a0262_kasrtdigital.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a0262_kasrtdigital.R
import com.example.a0262_kasrtdigital.viewmodel.AuthViewModel
import com.example.a0262_kasrtdigital.viewmodel.PenyediaViewModel

@Composable
fun HalamanLogin(
    onDaftarClick: () -> Unit,
    onLoginBerhasil: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AuthViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState
    var lihatPassword by rememberSaveable { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current
    val bentuk = RoundedCornerShape(dimensionResource(R.dimen.corner_radius))
    val logo = if (isSystemInDarkTheme()) R.drawable.logo_kasrt_gelap
    else R.drawable.logo_kasrt_terang

    LaunchedEffect(state.user) {
        state.user?.let { onLoginBerhasil(it.wajibGantiPassword) }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(dimensionResource(R.dimen.spacing_l)),
        verticalArrangement = Arrangement.spacedBy(
            dimensionResource(R.dimen.spacing_s), Alignment.CenterVertically
        ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(logo),
            contentDescription = stringResource(R.string.app_name),
            modifier = Modifier.fillMaxWidth(0.85f)
        )
        Text(
            text = stringResource(R.string.title_login),
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = stringResource(R.string.login_subtitle),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = dimensionResource(R.dimen.spacing_m))
        )

        OutlinedTextField(
            value = state.nik,
            onValueChange = viewModel::ubahNik,
            label = { Text(stringResource(R.string.label_nik)) },
            isError = state.errorNik,
            supportingText = {
                if (state.errorNik) Text(stringResource(R.string.error_nik))
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            singleLine = true,
            shape = bentuk,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = state.password,
            onValueChange = viewModel::ubahPassword,
            label = { Text(stringResource(R.string.label_password)) },
            isError = state.errorPassword,
            supportingText = {
                if (state.errorPassword) Text(stringResource(R.string.error_required))
            },
            visualTransformation = if (lihatPassword) VisualTransformation.None
            else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    focusManager.clearFocus()
                    viewModel.login()
                }
            ),
            trailingIcon = {
                TextButton(onClick = { lihatPassword = !lihatPassword }) {
                    Text(
                        stringResource(
                            if (lihatPassword) R.string.action_hide else R.string.action_show
                        )
                    )
                }
            },
            singleLine = true,
            shape = bentuk,
            modifier = Modifier.fillMaxWidth()
        )

        val pesan = state.pesanServer ?: state.pesanLokal?.let { stringResource(it) }
        if (pesan != null) {
            Surface(
                color = MaterialTheme.colorScheme.errorContainer,
                contentColor = MaterialTheme.colorScheme.onErrorContainer,
                shape = bentuk,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(pesan, Modifier.padding(dimensionResource(R.dimen.spacing_m)))
            }
        }

        Button(
            onClick = {
                focusManager.clearFocus()
                viewModel.login()
            },
            enabled = !state.loading,
            shape = bentuk,
            modifier = Modifier
                .fillMaxWidth()
                .height(dimensionResource(R.dimen.button_height))
        ) {
            if (state.loading) {
                CircularProgressIndicator(Modifier.size(dimensionResource(R.dimen.icon_size)))
            } else {
                Text(stringResource(R.string.action_login))
            }
        }

        TextButton(onClick = onDaftarClick) {
            Text(stringResource(R.string.action_to_register))
        }
    }
}