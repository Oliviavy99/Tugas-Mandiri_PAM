package com.example.pam_tugasmandiri.network

import com.example.pam_tugasmandiri.model.StatusLaporan
import kotlinx.serialization.SerializationException
import kotlinx.serialization.Serializable
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue


class LaporanDtoTest {
    private val contohPost = """{"userId":1,"id":7,"title":"AC mati","body":"Ruang kelas panas"}"""
    private val jsonStrict = Json { ignoreUnknownKeys = false }

    private fun dto(
        status: String?,
        petugas: String? = null,
        catatan: String? = null,
        alasan: String? = null
    ) = LaporanDto(
        userId = 1,
        id = 7,
        title = "AC mati",
        body = "Ruang kelas panas",
        status = status,
        petugas = petugas,
        catatan = catatan,
        alasan = alasan
    )

    @Test
    fun dtoSesuaiJsonPlaceholderDanDapatDipetakanKeLaporan() {
        val dto = jsonStrict.decodeFromString<LaporanDto>(contohPost)
        val laporan = dto.keLaporan()

        assertEquals(7, laporan.id)
        assertEquals("AC mati", laporan.judul)
        assertEquals("Ruang kelas panas", laporan.deskripsi)
        assertEquals("", laporan.lokasi)
    }

    @Test
    fun statusDariDtoDipetakanDenganFallbackAman() {
        assertEquals(
            StatusLaporan.Diproses("Rina"),
            dto(status = "Diproses", petugas = "Rina").keLaporan().status
        )
        assertEquals(
            StatusLaporan.Selesai("Sudah diperbaiki"),
            dto(status = "Selesai", catatan = "Sudah diperbaiki").keLaporan().status
        )
        assertEquals(
            StatusLaporan.Ditolak("Duplikat"),
            dto(status = "Ditolak", alasan = "Duplikat").keLaporan().status
        )
        assertEquals(StatusLaporan.Baru, dto(status = "status-baru").keLaporan().status)
        assertEquals(StatusLaporan.Baru, dto(status = null).keLaporan().status)
    }

    @Test
    fun modeStrictMenolakPropertiYangTidakAdaDiDtoEksperimen() {
        val error = assertFailsWith<SerializationException> {
            jsonStrict.decodeFromString<PostRingkasEksperimen>(contohPost)
        }

        val pesan = error.message.orEmpty()
        println("Pesan error strict JSON: $pesan")
        assertTrue(pesan.contains("userId"))
        assertTrue(pesan.contains("ignoreUnknownKeys = true"))
    }
}

@Serializable
private data class PostRingkasEksperimen(
    val id: Int,
    val title: String,
    val body: String
)
