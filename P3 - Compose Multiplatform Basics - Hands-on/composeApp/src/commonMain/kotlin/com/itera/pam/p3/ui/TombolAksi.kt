package com.itera.pam.p3.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun TombolAksi(
    modifier: Modifier = Modifier,
    onKirim: () -> Unit = {},
    onSimpanDraf: () -> Unit = {},
    onBatal: () -> Unit = {},
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(onClick = onKirim) {
            Text("Kirim")
        }
        OutlinedButton(onClick = onSimpanDraf) {
            Text("Simpan Draf")
        }
        TextButton(onClick = onBatal) {
            Text("Batal")
        }
    }
}

@Composable
fun TombolAksiScreen() {
    var statusAksi by remember { mutableStateOf("Belum ada tombol yang ditekan.") }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Bagian 1 — TombolAksi",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Menampilkan Button (aksi utama), OutlinedButton (aksi sekunder), dan TextButton (aksi tersier/batal).",
            style = MaterialTheme.typography.bodyMedium
        )

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                TombolAksi(
                    onKirim = { statusAksi = "Button 'Kirim' ditekan (aksi utama)." },
                    onSimpanDraf = { statusAksi = "OutlinedButton 'Simpan Draf' ditekan (aksi sekunder)." },
                    onBatal = { statusAksi = "TextButton 'Batal' ditekan (aksi tersier)." }
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Status: $statusAksi",
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
