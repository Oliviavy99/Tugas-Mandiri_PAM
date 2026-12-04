package com.example.pam_tugasmandiri.network

import com.example.pam_tugasmandiri.model.Laporan
import com.example.pam_tugasmandiri.model.StatusLaporan
import kotlinx.serialization.Serializable

@Serializable
data class LaporanDto(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String
)

@Serializable
data class LaporanBaruDto(
    val userId: Int,
    val title: String,
    val body: String
)

fun LaporanDto.keLaporan(): Laporan = Laporan(
    id = id,
    judul = title,
    lokasi = "",
    fotoUrl = null,
    status = StatusLaporan.Baru,
    deskripsi = body
)

fun Laporan.pesanUntuk(userId: Int = 1): LaporanBaruDto {
    val isi = buildList {
        deskripsi.takeIf(String::isNotBlank)?.let(::add)
        lokasi.takeIf(String::isNotBlank)?.let { add("Lokasi: $it") }
    }.joinToString("\n\n")

    return LaporanBaruDto(
        userId = userId,
        title = judul,
        body = isi
    )
}
