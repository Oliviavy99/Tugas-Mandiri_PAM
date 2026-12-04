package com.example.pam_tugasmandiri.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormLaporanViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    fun ubahJudul(teks: String) {
        _uiState.update { it.copy(judul = teks.take(40), pesan = null) }
    }

    fun ubahLokasi(teks: String) {
        _uiState.update { it.copy(lokasi = teks, pesan = null) }
    }

    fun ubahDeskripsi(teks: String) {
        _uiState.update { it.copy(deskripsi = teks, pesan = null) }
    }

    fun kirim() {
        if (!_uiState.value.bisaKirim) return

        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true, pesan = null) }
            delay(800)
            _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
        }
    }

    fun kosongkan() {
        if (!_uiState.value.sedangMengirim) {
            _uiState.value = FormLaporanUiState()
        }
    }
}
