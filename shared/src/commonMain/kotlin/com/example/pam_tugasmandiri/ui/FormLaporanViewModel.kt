package com.example.pam_tugasmandiri.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pam_tugasmandiri.model.Laporan
import com.example.pam_tugasmandiri.network.SumberLaporan
import com.example.pam_tugasmandiri.network.SumberLaporanJaringan
import com.example.pam_tugasmandiri.network.pesanUntuk
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormLaporanViewModel(
    private val sumber: SumberLaporan = SumberLaporanJaringan()
) : ViewModel() {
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
        val form = _uiState.value
        if (!form.bisaKirim) return

        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true, pesan = null) }
            val laporan = Laporan(
                id = 0,
                judul = form.judul.trim(),
                lokasi = form.lokasi.trim(),
                fotoUrl = null,
                deskripsi = form.deskripsi.trim()
            )

            try {
                val pesan = sumber.kirim(laporan)
                _uiState.value = FormLaporanUiState(pesan = pesan)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = form.copy(
                    sedangMengirim = false,
                    pesan = "Gagal mengirim laporan: ${pesanUntuk(e)}"
                )
            }
        }
    }

    fun kosongkan() {
        if (!_uiState.value.sedangMengirim) {
            _uiState.value = FormLaporanUiState()
        }
    }
}
