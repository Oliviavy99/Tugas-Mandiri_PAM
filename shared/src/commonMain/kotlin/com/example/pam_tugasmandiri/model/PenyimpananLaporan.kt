package com.example.pam_tugasmandiri.model

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(
        listOf(
            Laporan(id = 1, judul = "Sampah menumpuk", lokasi = "", fotoUrl = null),
            Laporan(id = 2, judul = "Jalan rusak", lokasi = "", fotoUrl = null),
            Laporan(id = 3, judul = "Saluran air tersumbat", lokasi = "", fotoUrl = null)
        )
    )

    val daftar = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String) {
        _daftar.update { laporan ->
            laporan + Laporan(
                id = (laporan.maxOfOrNull { it.id } ?: 0) + 1,
                judul = judul,
                lokasi = lokasi,
                fotoUrl = null
            )
        }
    }

    fun ubahStatus(id: Int, status: StatusLaporan) {
        _daftar.update { daftar ->
            daftar.map { laporan ->
                if (laporan.id == id) laporan.copy(status = status) else laporan
            }
        }
    }
}
