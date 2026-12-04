package com.example.pam_tugasmandiri.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BarisLokasi() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Nama Pengguna",
            modifier = Modifier.weight(2f)
        )

        Text(
            text = "09:30",
            modifier = Modifier.weight(1f)
        )
    }
}