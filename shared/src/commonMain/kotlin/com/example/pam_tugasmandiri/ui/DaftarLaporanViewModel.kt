package com.example.pam_tugasmandiri.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pam_tugasmandiri.network.SumberLaporanOffline
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DaftarLaporanViewModel(
    private val sumber: SumberLaporanOffline
) : ViewModel() {
    private val _uiState = MutableStateFlow(DaftarLaporanUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            sumber.pantauSemua().collect { laporan ->
                _uiState.update {
                    it.copy(laporan = laporan, dataLokalSiap = true)
                }
            }
        }
        segarkan()
    }

    fun segarkan() {
        if (_uiState.value.sedangMenyegarkan) return
        viewModelScope.launch {
            _uiState.update {
                it.copy(sedangMenyegarkan = true, pesanOffline = null)
            }
            try {
                sumber.segarkan()
                _uiState.update {
                    it.copy(sedangMemuat = false, sedangMenyegarkan = false)
                }
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                _uiState.update {
                    it.copy(
                        sedangMemuat = false,
                        sedangMenyegarkan = false,
                        pesanOffline = "Offline. Menampilkan data terakhir."
                    )
                }
            }
        }
    }
}
