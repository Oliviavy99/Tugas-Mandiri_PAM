package com.example.pam_tugasmandiri.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val prioritas: Int = 3,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {
    val bisaKirim: Boolean
        get() = !sedangMengirim && judul.isNotBlank() && lokasi.isNotBlank()
}
