package com.example.a0262_kasrtdigital.view

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation

@Composable
fun KolomInput(
    nilai: String,
    onUbah: (String) -> Unit,
    label: Int,
    error: Boolean,
    pesanError: Int,
    jenis: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = nilai,
        onValueChange = onUbah,
        label = { Text(stringResource(label)) },
        isError = error,
        supportingText = { if (error) Text(stringResource(pesanError)) },
        keyboardOptions = KeyboardOptions(keyboardType = jenis),
        visualTransformation = if (jenis == KeyboardType.Password) {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        },
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
}