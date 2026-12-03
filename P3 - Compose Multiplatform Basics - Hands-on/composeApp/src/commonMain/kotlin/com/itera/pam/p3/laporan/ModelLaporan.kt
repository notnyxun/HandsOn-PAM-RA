package com.itera.pam.p3.laporan

import androidx.compose.ui.graphics.Color

enum class StatusLaporan(val label: String, val warna: Color) {
    BARU("Baru", Color(0xFFD32F2F)),
    DIPROSES("Diproses", Color(0xFFEF6C00)),
    SELESAI("Selesai", Color(0xFF2E7D32))
}

data class Laporan(
    val id: Int,
    val judul: String,
    val deskripsi: String,
    val lokasi: String,
    val waktuLabel: String,
    val urutanWaktu: Long,
    val status: StatusLaporan,
    val warnaFoto: Color
)

/**
 * Bagian 3 #4: Fungsi `ulangi` versi sendiri yang menerima lambda `(Int) -> Unit`.
 * Dibuat `inline` agar tidak ada alokasi objek lambda tambahan dan fleksibel dipakai di berbagai konteks.
 */
inline fun ulangi(jumlah: Int, aksi: (Int) -> Unit) {
    for (indeks in 0 until jumlah) {
        aksi(indeks)
    }
}

val daftarLaporanContoh = listOf(
    Laporan(
        id = 1,
        judul = "Lampu Koridor Mati",
        deskripsi = "Dua lampu koridor lantai 2 padam sejak kemarin sore.",
        lokasi = "Gedung C Lantai 2",
        waktuLabel = "2 jam lalu",
        urutanWaktu = 1004L,
        status = StatusLaporan.BARU,
        warnaFoto = Color(0xFF3949AB)
    ),
    Laporan(
        id = 2,
        judul = "Proyektor Ruang 301 Bermasalah",
        deskripsi = "Kabel HDMI tidak terdeteksi oleh laptop.",
        lokasi = "GKU 1 Ruang 301",
        waktuLabel = "1 hari lalu",
        urutanWaktu = 1001L,
        status = StatusLaporan.SELESAI,
        warnaFoto = Color(0xFF00796B)
    ),
    Laporan(
        id = 3,
        judul = "Keran Toilet Bocor",
        deskripsi = "Keran wastafel menetes terus-menerus.",
        lokasi = "Gedung D Lantai 1",
        waktuLabel = "30 menit lalu",
        urutanWaktu = 1006L,
        status = StatusLaporan.BARU,
        warnaFoto = Color(0xFF1976D2)
    ),
    Laporan(
        id = 4,
        judul = "AC Ruang Lab Panas",
        deskripsi = "Suhu ruangan terasa panas walau AC sudah disetel 18°C.",
        lokasi = "Lab Komputer 2",
        waktuLabel = "3 jam lalu",
        urutanWaktu = 1003L,
        status = StatusLaporan.DIPROSES,
        warnaFoto = Color(0xFF5E35B1)
    ),
    Laporan(
        id = 5,
        judul = "Meja Kuliah Patah",
        deskripsi = "Penyangga meja di baris paling belakang longgar.",
        lokasi = "Gedung E Ruang 105",
        waktuLabel = "5 jam lalu",
        urutanWaktu = 1002L,
        status = StatusLaporan.SELESAI,
        warnaFoto = Color(0xFF455A64)
    ),
    Laporan(
        id = 6,
        judul = "Wi-Fi Kampus Tidak Stabil",
        deskripsi = "Koneksi sering terputus di area selasar perpustakaan.",
        lokasi = "Perpustakaan ITERA",
        waktuLabel = "10 menit lalu",
        urutanWaktu = 1007L,
        status = StatusLaporan.DIPROSES,
        warnaFoto = Color(0xFF0288D1)
    ),
    Laporan(
        id = 7,
        judul = "Pintu Kelas Sulit Dikunci",
        deskripsi = "Handle pintu mulai macet saat ditutup rapat.",
        lokasi = "GKU 2 Ruang 204",
        waktuLabel = "1 jam lalu",
        urutanWaktu = 1005L,
        status = StatusLaporan.BARU,
        warnaFoto = Color(0xFF8E24AA)
    )
)

fun buatDaftarLaporan200(): List<Laporan> {
    val hasil = mutableListOf<Laporan>()
    val lokasiSampel = listOf("GKU 1", "GKU 2", "Gedung C", "Gedung D", "Lab Terpadu", "Perpustakaan")
    val warnaSampel = listOf(
        Color(0xFF3949AB),
        Color(0xFF00796B),
        Color(0xFF1976D2),
        Color(0xFF5E35B1),
        Color(0xFF8E24AA),
        Color(0xFF0288D1)
    )
    val statusList = StatusLaporan.entries

    ulangi(200) { indeks ->
        val nomor = indeks + 1
        hasil.add(
            Laporan(
                id = nomor,
                judul = "Laporan Fasilitas #$nomor",
                deskripsi = "Deskripsi laporan simulasi ke-$nomor untuk uji performa list.",
                lokasi = lokasiSampel[indeks % lokasiSampel.size],
                waktuLabel = "${(indeks % 59) + 1} mnt lalu",
                urutanWaktu = 2000L - indeks,
                status = statusList[indeks % statusList.size],
                warnaFoto = warnaSampel[indeks % warnaSampel.size]
            )
        )
    }
    return hasil
}
