package com.example.pam_tugasmandiri.platform

import kotlin.test.Test
import kotlin.test.assertEquals

class PemberitahuPalsuTest {
    @Test
    fun recordsEveryMessageInOrder() {
        val pemberitahu = PemberitahuPalsu()

        pemberitahu.tampilkan("Laporan terkirim", "AC mati")
        pemberitahu.tampilkan("Status diperbarui", "Diproses")

        assertEquals(
            listOf("Laporan terkirim: AC mati", "Status diperbarui: Diproses"),
            pemberitahu.pesan
        )
    }
}
