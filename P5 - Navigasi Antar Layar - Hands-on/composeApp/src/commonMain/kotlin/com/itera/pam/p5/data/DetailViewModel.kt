package com.itera.pam.p5.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data class Berhasil(val laporan: Laporan) : DetailUiState
    data class TidakDitemukan(val id: Int) : DetailUiState
}

class DetailViewModel(private val laporanId: Int) : ViewModel() {
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Memuat)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            PenyimpananLaporan.daftar.collect { daftar ->
                val laporan = daftar.firstOrNull { it.id == laporanId }
                _uiState.value = if (laporan == null) {
                    DetailUiState.TidakDitemukan(laporanId)
                } else {
                    DetailUiState.Berhasil(laporan)
                }
            }
        }
    }
}
