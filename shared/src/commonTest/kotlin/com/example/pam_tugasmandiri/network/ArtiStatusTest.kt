package com.example.pam_tugasmandiri.network

import kotlin.test.Test
import kotlin.test.assertEquals

class ArtiStatusTest {
    @Test
    fun status301MenunjukkanPengalihan() {
        assertEquals("Pengalihan (redirect)", artiStatus(301))
    }
}
