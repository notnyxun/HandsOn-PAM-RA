package com.itera.pam.p5.data

import androidx.compose.ui.graphics.Color
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class StatusLaporan(val label: String, val warna: Color) {
    BARU("Baru", Color(0xFFD32F2F)),
    DIPROSES("Diproses", Color(0xFFEF6C00)),
    SELESAI("Selesai", Color(0xFF2E7D32)),
}

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val deskripsi: String,
    val waktuLabel: String = "Baru saja",
    val status: StatusLaporan = StatusLaporan.BARU,
)

private val contohLaporanAwal = listOf(
    Laporan(
        id = 1,
        judul = "Lampu Koridor Mati",
        lokasi = "Gedung C Lantai 2",
        deskripsi = "Dua lampu koridor lantai 2 padam sejak kemarin sore.",
        waktuLabel = "2 jam lalu",
        status = StatusLaporan.BARU,
    ),
    Laporan(
        id = 2,
        judul = "Keran Toilet Bocor",
        lokasi = "Gedung D Lantai 1",
        deskripsi = "Keran wastafel menetes terus-menerus.",
        waktuLabel = "30 menit lalu",
        status = StatusLaporan.DIPROSES,
    ),
    Laporan(
        id = 3,
        judul = "Proyektor Ruang 301 Bermasalah",
        lokasi = "GKU 1 Ruang 301",
        deskripsi = "Kabel HDMI tidak terdeteksi oleh laptop.",
        waktuLabel = "1 hari lalu",
        status = StatusLaporan.SELESAI,
    ),
    Laporan(
        id = 4,
        judul = "AC Ruang Lab Tidak Dingin",
        lokasi = "Gedung F Lab Komputer 2",
        deskripsi = "Suhu ruangan terasa panas meskipun AC sudah diatur 16 derajat.",
        waktuLabel = "3 jam lalu",
        status = StatusLaporan.BARU,
    ),
    Laporan(
        id = 5,
        judul = "Kursi Kuliah Patah",
        lokasi = "GKU 2 Ruang 204",
        deskripsi = "Tiga kursi di baris belakang engsel mejanya patah.",
        waktuLabel = "5 jam lalu",
        status = StatusLaporan.DIPROSES,
    ),
    Laporan(
        id = 6,
        judul = "WiFi Kampus Terputus",
        lokasi = "Perpustakaan Lantai 2",
        deskripsi = "Koneksi eduroam sering putus-nyambung di area baca barat.",
        waktuLabel = "1 hari lalu",
        status = StatusLaporan.BARU,
    ),
    Laporan(
        id = 7,
        judul = "Pintu Gerbang Belakang Rusak",
        lokasi = "Gerbang Barat ITERA",
        deskripsi = "Palang pintu otomatis tidak mau terbuka saat jam pulang.",
        waktuLabel = "45 menit lalu",
        status = StatusLaporan.BARU,
    ),
)

object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(contohLaporanAwal)
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String, deskripsi: String) {
        _daftar.update { lama ->
            val idBaru = (lama.maxOfOrNull { it.id } ?: 0) + 1
            val laporanBaru = Laporan(
                id = idBaru,
                judul = judul,
                lokasi = lokasi,
                deskripsi = deskripsi.ifBlank { "-" },
                waktuLabel = "Baru saja",
                status = StatusLaporan.BARU,
            )
            listOf(laporanBaru) + lama
        }
    }

    fun ubahStatus(id: Int, statusBaru: StatusLaporan) {
        _daftar.update { lama ->
            lama.map { laporan ->
                if (laporan.id == id) laporan.copy(status = statusBaru) else laporan
            }
        }
    }
}
