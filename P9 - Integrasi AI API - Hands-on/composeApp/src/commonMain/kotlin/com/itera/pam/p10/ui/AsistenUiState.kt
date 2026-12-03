package com.itera.pam.p10.ui

import com.itera.pam.p10.ai.SaranLaporan

sealed interface AsistenUiState {
    data object Kosong : AsistenUiState
    data object Memuat : AsistenUiState
    data class Saran(val isi: SaranLaporan) : AsistenUiState
    data class Gagal(val pesan: String) : AsistenUiState
}
