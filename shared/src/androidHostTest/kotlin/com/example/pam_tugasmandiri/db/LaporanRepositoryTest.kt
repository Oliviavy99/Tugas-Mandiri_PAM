package com.example.pam_tugasmandiri.db

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class LaporanRepositoryTest {
    @Test
    fun queriesInsertReadObserveAndDeleteReports() = runBlocking {
        val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        try {
            AppDatabase.Schema.create(driver)
            val database = AppDatabase(driver)
            val repository = LaporanRepository(database)

            repository.simpan(7L, "AC mati", "GKU 1 R201", "Diproses", "Pak Joko")
            repository.simpan(8L, "Kursi patah", "GKU 2 R305", "Baru", null)

            val semua = database.laporanQueries.semua().executeAsList()
            println(semua.map { it.judul })
            println(repository.byId(7L)?.petugas)

            assertEquals(listOf("Kursi patah", "AC mati"), semua.map { it.judul })
            assertEquals("Pak Joko", repository.byId(7L)?.petugas)
            assertEquals(2, repository.semua().first().size)

            repository.hapusSemua()
            assertTrue(repository.semua().first().isEmpty())
        } finally {
            driver.close()
        }
    }
}
