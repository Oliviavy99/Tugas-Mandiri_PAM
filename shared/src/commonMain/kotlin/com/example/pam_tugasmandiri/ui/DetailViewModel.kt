package com.example.pam_tugasmandiri.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pam_tugasmandiri.model.PenyimpananLaporan
import com.example.pam_tugasmandiri.model.StatusLaporan
import com.example.pam_tugasmandiri.network.SumberLaporan
import com.example.pam_tugasmandiri.network.SumberLaporanJaringan
import com.example.pam_tugasmandiri.network.pesanUntuk
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel(
    private val id: Int,
    private val sumber: SumberLaporan = SumberLaporanJaringan()
) : ViewModel() {
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Memuat)
    val uiState = _uiState.asStateFlow()

    init {
        muat()
    }

    private fun muat() {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Memuat
            try {
                sumber.pantau(id).collect { laporan ->
                    _uiState.value = DetailUiState.Ada(laporan)
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = DetailUiState.Gagal(pesanUntuk(e))
            }
        }
    }

    fun tandaiSelesai() {
        val saatIni = _uiState.value as? DetailUiState.Ada ?: return
        val status = StatusLaporan.Selesai("Diperbarui dari layar detail")
        PenyimpananLaporan.ubahStatus(id, status)
        _uiState.value = DetailUiState.Ada(saatIni.laporan.copy(status = status))
    }
}
