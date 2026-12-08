package com.example.pam_tugasmandiri.db

class DrafLaporanRepository(database: AppDatabase) {
    private val queries = database.drafLaporanQueries

    fun ambil() = queries.ambil().executeAsOneOrNull()

    fun simpan(judul: String, lokasi: String, deskripsi: String, fotoPath: String? = null) {
        queries.simpan(judul, lokasi, deskripsi, fotoPath)
    }

    fun hapus() {
        queries.hapus()
    }
}
