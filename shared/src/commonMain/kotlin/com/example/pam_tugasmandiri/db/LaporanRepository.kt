package com.example.pam_tugasmandiri.db

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.example.pamtugasmandiri.db.LaporanEntity
import com.example.pam_tugasmandiri.model.Laporan
import com.example.pam_tugasmandiri.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow

class LaporanRepository(private val database: AppDatabase) {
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

    fun gantiSemua(laporan: List<Laporan>) {
        database.transaction {
            queries.hapusSemua()
            laporan.forEach { item ->
                val status = when (item.status) {
                    StatusLaporan.Baru -> "Baru"
                    is StatusLaporan.Diproses -> "Diproses"
                    is StatusLaporan.Selesai -> "Selesai"
                    is StatusLaporan.Ditolak -> "Ditolak"
                }
                val petugas = (item.status as? StatusLaporan.Diproses)?.petugas
                queries.simpan(
                    item.id.toLong(),
                    item.judul,
                    item.lokasi,
                    status,
                    petugas
                )
            }
        }
    }
}
