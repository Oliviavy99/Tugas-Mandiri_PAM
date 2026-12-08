package com.example.pam_tugasmandiri.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pam_tugasmandiri.network.SumberLaporanOffline
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun LayarDaftar(
    onBukaDetail: (Int) -> Unit,
    onBukaForm: () -> Unit,
    onBukaAsisten: () -> Unit,
    onBukaProfil: () -> Unit,
    sumberOffline: SumberLaporanOffline,
    viewModel: DaftarLaporanViewModel = viewModel { DaftarLaporanViewModel(sumberOffline) }
) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Daftar Laporan",
            style = MaterialTheme.typography.titleLarge
        )

        state.pesanOffline?.let { pesan ->
            Text(pesan, color = MaterialTheme.colorScheme.tertiary)
        }

        when {
            state.sedangMemuat && state.laporan.isEmpty() -> {
                CircularProgressIndicator()
                Text("Memuat laporan...")
            }

            state.laporan.isEmpty() -> Text("Belum ada laporan tersimpan.")

            else -> state.laporan.forEach { laporan ->
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(laporan.judul, style = MaterialTheme.typography.titleMedium)
                    if (laporan.lokasi.isNotBlank()) {
                        Text(
                            text = "Lokasi: ${laporan.lokasi}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    if (laporan.deskripsi.isNotBlank()) {
                        Text(laporan.deskripsi, style = MaterialTheme.typography.bodySmall)
                    }
                    Button(
                        onClick = { onBukaDetail(laporan.id) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Lihat detail")
                    }
                }
            }
        }

        Button(
            onClick = viewModel::segarkan,
            enabled = !state.sedangMenyegarkan,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (state.sedangMenyegarkan) "Menyegarkan..." else "Segarkan daftar")
        }

        Button(
            onClick = onBukaForm,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Buat laporan")
        }

        OutlinedButton(
            onClick = { onBukaDetail(7) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Buka contoh Detail 7")
        }

        OutlinedButton(onClick = onBukaAsisten, modifier = Modifier.fillMaxWidth()) {
            Text("Asisten")
        }
        OutlinedButton(onClick = onBukaProfil, modifier = Modifier.fillMaxWidth()) {
            Text("Profil")
        }
    }
}
