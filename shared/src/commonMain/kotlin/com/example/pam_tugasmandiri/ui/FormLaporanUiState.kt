package com.example.pam_tugasmandiri.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val foto: ByteArray? = null,
    val prioritas: Int = 3,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {
    val bisaKirim: Boolean
        get() = !sedangMengirim && judul.trim().length >= 3 && lokasi.isNotBlank()

    val pesanGalatJudul: String?
        get() = if (judul.isNotBlank() && judul.trim().length < 3) {
            "Judul minimal 3 huruf"
        } else {
            null
        }
}
