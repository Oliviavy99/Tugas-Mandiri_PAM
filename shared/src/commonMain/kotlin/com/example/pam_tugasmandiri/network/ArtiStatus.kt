package com.example.pam_tugasmandiri.network

fun artiStatus(kode: Int): String = when (kode) {
    in 200..299 -> "Permintaan berhasil"
    in 300..399 -> "Pengalihan (redirect)"
    in 400..499 -> "Kesalahan permintaan klien"
    in 500..599 -> "Kesalahan server"
    else -> "Kode status HTTP tidak dikenal"
}
