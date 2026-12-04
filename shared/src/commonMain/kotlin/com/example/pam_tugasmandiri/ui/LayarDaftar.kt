
package com.example.pam_tugasmandiri.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LayarDaftar() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Daftar Laporan",
            style = MaterialTheme.typography.titleLarge
        )

        Text("Sampah menumpuk")
        Text("Jalan rusak")
        Text("Saluran air tersumbat")
    }
}
