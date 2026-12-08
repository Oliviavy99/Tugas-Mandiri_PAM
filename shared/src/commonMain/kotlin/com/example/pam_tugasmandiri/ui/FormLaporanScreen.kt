package com.example.pam_tugasmandiri.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pam_tugasmandiri.db.DrafLaporanRepository
import com.example.pam_tugasmandiri.network.SumberLaporan
import com.example.pam_tugasmandiri.network.SumberLaporanJaringan
import com.example.pam_tugasmandiri.platform.Pemberitahu
import com.example.pam_tugasmandiri.platform.PemberitahuPalsu
import com.example.pam_tugasmandiri.platform.rememberAmbilFoto

@Composable
fun FormLaporanScreen(
    selesai: () -> Unit,
    sumber: SumberLaporan = SumberLaporanJaringan(),
    repositoryDraf: DrafLaporanRepository? = null,
    pemberitahu: Pemberitahu = PemberitahuPalsu(),
    viewModel: FormLaporanViewModel = viewModel {
        FormLaporanViewModel(sumber, repositoryDraf, pemberitahu)
    }
) {
    val state by viewModel.uiState.collectAsState()
    val ambilFoto = rememberAmbilFoto(viewModel::lampirkanFoto)

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        KolomTeks(
            label = "Judul",
            value = state.judul,
            onValueChange = viewModel::ubahJudul
        )
        state.pesanGalatJudul?.let { pesan ->
            Text(
                text = pesan,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }
        KolomTeks(
            label = "Lokasi",
            value = state.lokasi,
            onValueChange = viewModel::ubahLokasi
        )
        KolomTeks(
            label = "Deskripsi",
            value = state.deskripsi,
            onValueChange = viewModel::ubahDeskripsi
        )

        Button(onClick = ambilFoto) {
            Text("Ambil foto bukti")
        }
        state.foto?.let { foto ->
            Text("Foto terlampir, ${foto.size / 1024} KB")
        }

        Text("Pratinjau: ${state.judul} di ${state.lokasi}")

        Button(
            onClick = viewModel::kirim,
            enabled = state.bisaKirim
        ) {
            Text(if (state.sedangMengirim) "Mengirim" else "Kirim")
        }

        state.pesan?.let { pesan ->
            Text(pesan)
        }
        if (state.pesan == "Laporan terkirim") {
            Button(onClick = selesai) {
                Text("Kembali ke daftar")
            }
        }

        OutlinedButton(
            onClick = viewModel::kosongkan,
            enabled = !state.sedangMengirim
        ) {
            Text("Kosongkan")
        }
    }
}
