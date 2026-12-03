
package com.example.pam_tugasmandiri.model

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

object SumberLaporanPalsu {

    fun pantau(): Flow<Laporan> = flow {
        val laporan = Laporan(
            id = 1,
            judul = "Sampah menumpuk",
            lokasi = "Kelurahan Kelapa Tiga",
            fotoUrl = null
        )

        emit(laporan.copy(status = StatusLaporan.Baru))
        delay(1000)

        emit(laporan.copy(status = StatusLaporan.Diproses("Petugas 1")))
        delay(1000)

        emit(laporan.copy(status = StatusLaporan.Selesai("Laporan selesai")))
    }
}
