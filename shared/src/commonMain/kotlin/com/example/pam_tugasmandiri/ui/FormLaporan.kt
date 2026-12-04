package com.example.pam_tugasmandiri.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun FormLaporan() {
    var judul = ""

    Column {
        TextField(
            value = judul,
            onValueChange = {
                println(it)
                judul = it
            },
            label = { Text("Judul") },
            modifier = Modifier.fillMaxWidth()
        )
        Text("${judul.length} dari 40 karakter")
    }
}
