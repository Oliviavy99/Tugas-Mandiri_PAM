package com.example.pam_tugasmandiri.ui

import com.example.pam_tugasmandiri.model.Laporan

sealed class DetailUiState {
    data object Memuat : DetailUiState()
    data class Ada(val laporan: Laporan) : DetailUiState()
    data object TidakDitemukan : DetailUiState()
    data class Gagal(val pesan: String) : DetailUiState()
}
