package com.example.pam_tugasmandiri.db

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.example.pamtugasmandiri.db.LaporanEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow

class LaporanRepository(database: AppDatabase) {
    private val queries = database.laporanQueries

    fun semua(): Flow<List<LaporanEntity>> =
        queries.semua()
            .asFlow()
            .mapToList(Dispatchers.Default)

    fun byId(id: Long): LaporanEntity? =
        queries.byId(id).executeAsOneOrNull()

    fun simpan(
        id: Long,
        judul: String,
        lokasi: String,
        status: String,
        petugas: String?
    ) {
        queries.simpan(id, judul, lokasi, status, petugas)
    }

    fun hapusSemua() {
        queries.hapusSemua()
    }
}
