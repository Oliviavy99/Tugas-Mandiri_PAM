package com.example.pam_tugasmandiri.ui

import com.example.pam_tugasmandiri.model.Laporan

data class DaftarLaporanUiState(
    val laporan: List<Laporan> = emptyList(),
    val sedangMemuat: Boolean = true,
    val sedangMenyegarkan: Boolean = false,
    val dataLokalSiap: Boolean = false,
    val pesanOffline: String? = null
)
