package com.example.pam_tugasmandiri.network

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.example.pam_tugasmandiri.db.AppDatabase
import com.example.pam_tugasmandiri.db.LaporanRepository
import com.example.pam_tugasmandiri.model.Laporan
import com.example.pam_tugasmandiri.model.StatusLaporan
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SumberLaporanOfflineTest {
    @Test
    fun refreshWritesServerReportsToDatabaseFlow() = runBlocking {
        val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        try {
            AppDatabase.Schema.create(driver)
            val repository = LaporanRepository(AppDatabase(driver))
            val serverReports = listOf(
                Laporan(
                    id = 7,
                    judul = "AC mati",
                    lokasi = "GKU 1 R201",
                    fotoUrl = null,
                    status = StatusLaporan.Diproses("Pak Joko")
                ),
                Laporan(
                    id = 8,
                    judul = "Kursi patah",
                    lokasi = "GKU 2 R305",
                    fotoUrl = null
                )
            )
            val source = SumberLaporanOffline(repository, FakeSumberLaporan(serverReports))

            source.segarkan()

            val actual = source.pantauSemua().first()
            assertEquals(listOf("Kursi patah", "AC mati"), actual.map { it.judul })
            assertEquals("Pak Joko", (actual.last().status as StatusLaporan.Diproses).petugas)
        } finally {
            driver.close()
        }
    }


    @Test
    fun failedRefreshKeepsPreviouslyCachedReports() = runBlocking {
        val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        try {
            AppDatabase.Schema.create(driver)
            val repository = LaporanRepository(AppDatabase(driver))
            repository.simpan(3L, "Lampu rusak", "Gedung A", "Baru", null)
            val source = SumberLaporanOffline(
                repository,
                FakeSumberLaporan(failure = IllegalStateException("offline"))
            )

            assertFailsWith<IllegalStateException> { source.segarkan() }

            assertEquals("Lampu rusak", source.pantauSemua().first().single().judul)
        } finally {
            driver.close()
        }
    }
}

private class FakeSumberLaporan(
    private val laporan: List<Laporan> = emptyList(),
    private val failure: Throwable? = null
) : SumberLaporan {
    override suspend fun semua(): List<Laporan> {
        failure?.let { throw it }
        return laporan
    }

    override suspend fun ambil(id: Int): Laporan = throw NotImplementedError()

    override fun pantau(id: Int) = emptyFlow<Laporan>()

    override suspend fun kirim(laporan: Laporan): String = throw NotImplementedError()
}
