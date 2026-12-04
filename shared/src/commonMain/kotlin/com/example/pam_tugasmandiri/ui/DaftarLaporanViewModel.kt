package com.example.pam_tugasmandiri.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pam_tugasmandiri.network.SumberLaporan
import com.example.pam_tugasmandiri.network.SumberLaporanJaringan
import com.example.pam_tugasmandiri.network.pesanUntuk
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DaftarLaporanViewModel(
    private val sumber: SumberLaporan = SumberLaporanJaringan()
) : ViewModel() {
    private val _uiState = MutableStateFlow<DaftarLaporanUiState>(DaftarLaporanUiState.Memuat)
    val uiState = _uiState.asStateFlow()

    init {
        muat()
    }

    fun muat() {
        viewModelScope.launch {
            _uiState.value = DaftarLaporanUiState.Memuat
            try {
                val laporan = sumber.semua()
                _uiState.value = if (laporan.isEmpty()) {
                    DaftarLaporanUiState.Kosong
                } else {
                    DaftarLaporanUiState.Berhasil(laporan)
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = DaftarLaporanUiState.Gagal(pesanUntuk(e))
            }
        }
    }
}
