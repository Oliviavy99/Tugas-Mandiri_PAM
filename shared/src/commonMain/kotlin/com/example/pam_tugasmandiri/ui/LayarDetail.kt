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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pam_tugasmandiri.model.StatusLaporan
import com.example.pam_tugasmandiri.model.label

@Composable
fun LayarDetail(
    id: Int,
    onKembali: () -> Unit,
    viewModel: DetailViewModel = viewModel { DetailViewModel(id) }
) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Detail laporan $id", style = MaterialTheme.typography.titleLarge)
        when (val detail = state) {
            DetailUiState.Memuat -> Text("Memuat...")
            DetailUiState.TidakDitemukan -> {
                Text("Belum ada laporan dengan ID $id.")
            }
            is DetailUiState.Gagal -> {
                Text(
                    text = "Gagal memuat laporan: ${detail.pesan}",
                    color = MaterialTheme.colorScheme.error
                )
            }
            is DetailUiState.Ada -> {
                val laporan = detail.laporan
                Text(laporan.judul, style = MaterialTheme.typography.titleMedium)
                Text("Lokasi: ${laporan.lokasi.ifBlank { "Belum tersedia dari API" }}")
                if (laporan.deskripsi.isNotBlank()) Text(laporan.deskripsi)
                Text("Status: ${laporan.status.label()}")
                if (laporan.status !is StatusLaporan.Selesai) {
                    Button(onClick = viewModel::tandaiSelesai) {
                        Text("Tandai selesai")
                    }
                }
            }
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
