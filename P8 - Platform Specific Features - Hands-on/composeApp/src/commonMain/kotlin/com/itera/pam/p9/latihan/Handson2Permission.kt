package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.getPlatformName
import com.itera.pam.p9.hasCameraPermission

// Hands-on 2: Permission Check (Platform-Aware)
@Composable
fun Handson2Screen() {
    var izinKamera by remember { mutableStateOf(hasCameraPermission()) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Hands-on 2: Permission Check",
            style = MaterialTheme.typography.titleMedium
        )
        Text("Platform aktif: ${getPlatformName()}")
        Text(
            text = if (izinKamera) {
                "Status izin kamera: DIBERIKAN"
            } else {
                "Status izin kamera: BELUM DIBERIKAN / DITOLAK"
            },
            color = if (izinKamera) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.error
            }
        )
        Text(
            text = if (izinKamera) {
                "Kamera siap dipakai (di Desktop/iOS fungsi ini berupa stub true, di Android cek ContextCompat sungguhan)."
            } else {
                "Izin kamera belum aktif. Aplikasi tetap bisa berjalan normal tanpa foto, atau pengguna dapat mengaktifkan izin lewat menu TombolFoto."
            }
        )
        Button(onClick = { izinKamera = hasCameraPermission() }) {
            Text("Periksa Ulang Status Izin")
        }
    }
}
