package com.example.pam_tugasmandiri.platform

interface Pemberitahu {
    fun tampilkan(judul: String, isi: String)
}

class PemberitahuPalsu : Pemberitahu {
    val pesan = mutableListOf<String>()

    override fun tampilkan(judul: String, isi: String) {
        pesan += "$judul: $isi"
    }
}
