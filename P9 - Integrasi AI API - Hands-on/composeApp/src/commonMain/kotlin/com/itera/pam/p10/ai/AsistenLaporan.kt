package com.itera.pam.p10.ai

import kotlinx.coroutines.delay

interface AsistenLaporan {
    suspend fun sarankan(isi: String): Result<SaranLaporan>
}

// Implementasi palsu untuk pengembangan UI dan unit test tanpa kuota/kunci API.
class AsistenPalsu : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> {
        delay(800)
        return Result.success(
            SaranLaporan(
                kategori = "AC",
                gedung = "GKU 1",
                urgensi = "Sedang",
                alasan = "Saran simulasi dari AsistenPalsu (tanpa kuota API)."
            )
        )
    }
}

// Implementasi yang selalu mengembalikan Result.failure untuk menguji keadaan Gagal.
// Akan dipakai lagi di unit test Pertemuan 10.
class AsistenGagal : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> {
        delay(300)
        return Result.failure(IllegalStateException("Simulasi layanan AI sedang tidak tersedia"))
    }
}
