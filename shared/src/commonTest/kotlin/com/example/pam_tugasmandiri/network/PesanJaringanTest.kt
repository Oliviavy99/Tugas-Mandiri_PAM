package com.example.pam_tugasmandiri.network

import kotlin.test.Test
import kotlin.test.assertEquals

class PesanJaringanTest {
    @Test
    fun exceptionUmumMenjadiPesanKoneksiYangDipahami() {
        assertEquals(
            "Tidak bisa terhubung. Periksa internet.",
            pesanUntuk(IllegalStateException("offline"))
        )
    }
}
