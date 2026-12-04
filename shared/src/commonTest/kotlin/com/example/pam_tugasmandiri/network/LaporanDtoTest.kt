package com.example.pam_tugasmandiri.network


import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals


class LaporanDtoTest {
    private val contohPost = """{"userId":1,"id":7,"title":"AC mati","body":"Ruang kelas panas"}"""
    private val jsonStrict = Json { ignoreUnknownKeys = false }

    @Test
    fun dtoSesuaiJsonPlaceholderDanDapatDipetakanKeLaporan() {
        val dto = jsonStrict.decodeFromString<LaporanDto>(contohPost)
        val laporan = dto.keLaporan()

        assertEquals(7, laporan.id)
        assertEquals("AC mati", laporan.judul)
        assertEquals("Ruang kelas panas", laporan.deskripsi)
        assertEquals("", laporan.lokasi)
    }
}
