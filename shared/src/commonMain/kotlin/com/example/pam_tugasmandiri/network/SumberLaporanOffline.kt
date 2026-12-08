package com.example.pam_tugasmandiri.network

import com.example.pam_tugasmandiri.db.LaporanRepository
import com.example.pam_tugasmandiri.model.Laporan
import com.example.pam_tugasmandiri.model.StatusLaporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SumberLaporanOffline(
    private val laporanRepository: LaporanRepository,
    private val sumberJaringan: SumberLaporan
) {
    fun pantauSemua(): Flow<List<Laporan>> =
        laporanRepository.semua().map { daftar -> daftar.map { laporan ->
            Laporan(
                id = laporan.id.toInt(),
                judul = laporan.judul,
                lokasi = laporan.lokasi,
                fotoUrl = null,
                status = when (laporan.status.lowercase()) {
                    "diproses" -> StatusLaporan.Diproses(laporan.petugas.orEmpty())
                    "selesai" -> StatusLaporan.Selesai("")
                    "ditolak" -> StatusLaporan.Ditolak("")
                    else -> StatusLaporan.Baru
                }
            )
        } }

    suspend fun segarkan() {
        val laporanDariServer = sumberJaringan.semua()
        laporanRepository.gantiSemua(laporanDariServer)
    }
}
