package com.example.pam_tugasmandiri.db

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class DrafLaporanRepositoryTest {
    @Test
    fun singletonDraftCanBeSavedRestoredReplacedAndDeleted() {
        val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        try {
            AppDatabase.Schema.create(driver)
            val repository = DrafLaporanRepository(AppDatabase(driver))

            repository.simpan("AC mati", "GKU 1 R201", "Lampu indikator mati")
            assertEquals("AC mati", repository.ambil()?.judul)
            assertEquals("GKU 1 R201", repository.ambil()?.lokasi)

            repository.simpan("Kursi patah", "GKU 2 R305", "Kaki kursi retak")
            assertEquals("Kursi patah", repository.ambil()?.judul)
            assertEquals("Kaki kursi retak", repository.ambil()?.deskripsi)

            repository.hapus()
            assertNull(repository.ambil())
        } finally {
            driver.close()
        }
    }
}
