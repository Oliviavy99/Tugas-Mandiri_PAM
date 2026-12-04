package com.example.pam_tugasmandiri.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pam_tugasmandiri.model.PenyimpananLaporan
import com.example.pam_tugasmandiri.model.label

@Composable
fun LayarDetail(id: Int, onKembali: () -> Unit) {
    val daftar by PenyimpananLaporan.daftar.collectAsState()
    val laporan = daftar.firstOrNull { it.id == id }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Detail laporan $id", style = MaterialTheme.typography.titleLarge)
        if (laporan == null) {
            Text("Belum ada laporan dengan ID $id di penyimpanan.")
        } else {
            Text(laporan.judul, style = MaterialTheme.typography.titleMedium)
            Text("Lokasi: ${laporan.lokasi.ifBlank { "Belum diisi" }}")
            Text("Status: ${laporan.status.label()}")
        }
        Button(onClick = onKembali) {
            Text("Kembali")
        }
    }
}

@Composable
fun LayarRuteSederhana(judul: String, onKembali: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(judul, style = MaterialTheme.typography.titleLarge)
        Button(onClick = onKembali) {
            Text("Kembali")
        }
    }
}
