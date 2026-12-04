
package com.example.pam_tugasmandiri.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pam_tugasmandiri.model.Laporan
import com.example.pam_tugasmandiri.model.label
import com.example.pam_tugasmandiri.model.ringkas

@Composable
fun KartuLaporan(
    laporan: Laporan,
    modifier: Modifier = Modifier,
    onKlik: () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable {
                onKlik()
            }
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = laporan.judul,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "ID: ${laporan.id}")
            Text(text = "Lokasi: ${laporan.lokasi.ifBlank { "Belum tersedia dari API" }}")
            if (laporan.deskripsi.isNotBlank()) {
                Text(text = laporan.deskripsi)
            }
            Text(text = "Status: ${laporan.status.label()}")

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = laporan.ringkas())
        }
    }
}
