package com.example.pam_tugasmandiri.network

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.example.pam_tugasmandiri.db.AppDatabase
import com.example.pam_tugasmandiri.db.LaporanRepository
import com.example.pam_tugasmandiri.model.Laporan
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals

class UjiUrutanRefreshTest {
    @Test
    fun reversedServerArrivalStillUsesDescendingDatabaseOrder() = runBlocking {
        val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        try {
            AppDatabase.Schema.create(driver)
            val repository = LaporanRepository(AppDatabase(driver))
            val laporanTerbalik = listOf(
                Laporan(8, "Kursi patah", "GKU 2 R305", null),
                Laporan(7, "AC mati", "GKU 1 R201", null)
            )
            val source = SumberLaporanOffline(repository, SumberLaporanTerbalik(laporanTerbalik))

            source.segarkan()

            assertEquals(listOf(8, 7), source.pantauSemua().first().map { it.id })
        } finally {
            driver.close()
        }
    }
}

private class SumberLaporanTerbalik(
    private val laporan: List<Laporan>
) : SumberLaporan {
    override suspend fun semua(): List<Laporan> = laporan

    override suspend fun ambil(id: Int): Laporan = throw NotImplementedError()

    override fun pantau(id: Int) = emptyFlow<Laporan>()

    override suspend fun kirim(laporan: Laporan): String = throw NotImplementedError()
}
