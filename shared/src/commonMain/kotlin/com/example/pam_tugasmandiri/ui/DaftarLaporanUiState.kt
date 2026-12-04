package com.example.pam_tugasmandiri.ui

import com.example.pam_tugasmandiri.model.Laporan

sealed interface DaftarLaporanUiState {
    data object Memuat : DaftarLaporanUiState
    data class Berhasil(val laporan: List<Laporan>) : DaftarLaporanUiState
    data class Gagal(val pesan: String) : DaftarLaporanUiState
    data object Kosong : DaftarLaporanUiState

}
