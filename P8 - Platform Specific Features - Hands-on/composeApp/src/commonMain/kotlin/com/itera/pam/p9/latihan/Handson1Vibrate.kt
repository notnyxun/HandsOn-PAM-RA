package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.getPlatformName
import com.itera.pam.p9.vibrate

// Hands-on 1: expect/actual Lanjutan — Getar Perangkat
@Composable
fun Handson1Screen() {
    var jumlahKlik by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Hands-on 1: Getar Perangkat (expect/actual)",
            style = MaterialTheme.typography.titleMedium
        )
        Text("Platform aktif: ${getPlatformName()}")
        Text(
            "Catatan: Android & iOS bergetar sungguhan menggunakan API native, " +
                "sedangkan Desktop (JVM) hanya mencetak log ke console (no-op)."
        )
        Button(onClick = {
            vibrate()
            jumlahKlik++
        }) {
            Text("Getar!")
        }
        if (jumlahKlik > 0) {
            Text("vibrate() sudah dipanggil sebanyak $jumlahKlik kali.")
        }
    }
}
