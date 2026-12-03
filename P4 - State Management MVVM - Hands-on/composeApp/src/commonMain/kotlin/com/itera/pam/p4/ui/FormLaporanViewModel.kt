package com.itera.pam.p4.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itera.pam.p4.data.PenyimpananLaporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormLaporanViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    fun ubahJudul(teks: String) {
        _uiState.update { it.copy(judul = teks.take(40), pesan = null) }
    }

    fun ubahLokasi(teks: String) {
        _uiState.update { it.copy(lokasi = teks, pesan = null) }
    }

    fun ubahDeskripsi(teks: String) {
        _uiState.update { it.copy(deskripsi = teks, pesan = null) }
    }

    fun kosongkan() {
        _uiState.value = FormLaporanUiState()
    }

    fun kirim() {
        val stateSaatIni = _uiState.value
        if (!stateSaatIni.bisaKirim) return

        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true, pesan = null) }
            delay(800)
            PenyimpananLaporan.tambah(
                judul = stateSaatIni.judul.trim(),
                lokasi = stateSaatIni.lokasi.trim(),
                deskripsi = stateSaatIni.deskripsi.trim(),
            )
            _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim dan ditambahkan ke daftar")
        }
    }
}
