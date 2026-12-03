package com.itera.pam.p9

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

actual fun getPlatformName(): String = "Desktop JVM ${System.getProperty("java.version")}"

actual fun vibrate() {
    println("Desktop tidak mendukung getar (vibrate) — no-op.")
}

actual fun hasCameraPermission(): Boolean = true // stub: model permission Desktop di luar cakupan hands-on ini

@Composable
actual fun TombolFotoSection() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Bagian 3: TombolFoto & Izin Kamera",
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            "TombolFoto memakai ActivityResultContracts Android (RequestPermission & TakePicturePreview). " +
                "Jalankan di Android untuk menguji 3 jalur izin kamera dan tombol Buka Pengaturan."
        )
    }
}
