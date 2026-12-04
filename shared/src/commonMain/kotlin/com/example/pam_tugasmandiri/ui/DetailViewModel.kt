package com.example.pam_tugasmandiri.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pam_tugasmandiri.model.PenyimpananLaporan
import com.example.pam_tugasmandiri.model.StatusLaporan
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class DetailViewModel(private val id: Int) : ViewModel() {
    val uiState = PenyimpananLaporan.daftar
        .map { daftar ->
            val laporan = daftar.firstOrNull { it.id == id }
            if (laporan == null) DetailUiState.TidakDitemukan
            else DetailUiState.Ada(laporan)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = DetailUiState.Memuat
        )

    fun tandaiSelesai() {
        PenyimpananLaporan.ubahStatus(
            id = id,
            status = StatusLaporan.Selesai("Diperbarui dari layar detail")
        )
    }
}
