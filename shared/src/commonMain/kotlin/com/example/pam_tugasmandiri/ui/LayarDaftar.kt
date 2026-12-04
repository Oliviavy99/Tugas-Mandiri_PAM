
package com.example.pam_tugasmandiri.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pam_tugasmandiri.model.PenyimpananLaporan

@Composable
fun LayarDaftar() {
    val daftar by PenyimpananLaporan.daftar.collectAsState()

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

        daftar.forEach { laporan ->
            Column {
                Text(laporan.judul)
                if (laporan.lokasi.isNotBlank()) {
                    Text(
                        text = "Lokasi: ${laporan.lokasi}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}
