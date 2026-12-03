package com.itera.pam.p4.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val prioritas: Int = 3,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null,
) {
    val judulTerlaluPendek: Boolean
        get() = judul.isNotEmpty() && judul.trim().length < 3

    val pesanGalatJudul: String?
        get() = if (judulTerlaluPendek) {
            "Judul minimal 3 huruf (saat ini ${judul.trim().length} huruf)"
        } else {
            null
        }

    val bisaKirim: Boolean
        get() = judul.trim().length >= 3 &&
            lokasi.isNotBlank() &&
            !sedangMengirim
}
