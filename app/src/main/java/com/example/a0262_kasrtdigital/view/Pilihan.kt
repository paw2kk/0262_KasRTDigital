package com.example.a0262_kasrtdigital.view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun <T> Pilihan(
    label: String,
    terpilih: String,
    opsi: List<T>,
    teks: @Composable (T) -> String,
    onPilih: (T) -> Unit,
    modifier: Modifier = Modifier
) {
    var terbuka by remember { mutableStateOf(false) }

    Box(modifier) {
        OutlinedButton(onClick = { terbuka = true }, modifier = Modifier.fillMaxWidth()) {
            Text("$label: $terpilih")
        }
        DropdownMenu(expanded = terbuka, onDismissRequest = { terbuka = false }) {
            opsi.forEach { item ->
                DropdownMenuItem(
                    text = { Text(teks(item)) },
                    onClick = {
                        terbuka = false
                        onPilih(item)
                    }
                )
            }
        }
    }
}