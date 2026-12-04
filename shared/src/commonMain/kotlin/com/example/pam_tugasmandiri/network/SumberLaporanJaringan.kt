package com.example.pam_tugasmandiri.network

import com.example.pam_tugasmandiri.model.Laporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

interface SumberLaporan {
    suspend fun semua(): List<Laporan>
    suspend fun ambil(id: Int): Laporan
    fun pantau(id: Int): Flow<Laporan>
    suspend fun kirim(laporan: Laporan): String
}

class SumberLaporanJaringan(
    private val api: LaporanApi = LaporanApi()
) : SumberLaporan {
    override suspend fun semua(): List<Laporan> =
        api.getSemua().map(LaporanDto::keLaporan)

    override suspend fun ambil(id: Int): Laporan =
        api.getSatu(id).keLaporan()

    override fun pantau(id: Int): Flow<Laporan> = flow {
        emit(ambil(id))
    }

    override suspend fun kirim(laporan: Laporan): String {
        api.post(laporan.pesanUntuk())
        return "Laporan terkirim"
    }
}
