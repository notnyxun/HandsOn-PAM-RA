package com.itera.pam.p4.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private enum class ModeBagian2(val label: String) {
    StatelessBenar("Benar: Stateless Hoisting"),
    StatefulSalah("Salah: Child Stateful"),
}

@Composable
fun Bagian2StateHoistingScreen(modifier: Modifier = Modifier) {
    var modeAktif by rememberSaveable { mutableStateOf(ModeBagian2.StatelessBenar) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "Bagian 2: State Turun, Event Naik",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            ModeBagian2.entries.forEach { mode ->
                FilterChip(
                    selected = modeAktif == mode,
                    onClick = { modeAktif = mode },
                    label = { Text(mode.label, style = MaterialTheme.typography.labelSmall) },
                )
            }
        }

        when (modeAktif) {
            ModeBagian2.StatelessBenar -> FormLaporanHoisting()
            ModeBagian2.StatefulSalah -> FormLaporanKesalahanStateful()
        }
    }
}

/**
 * Bagian 2 #1 & #2:
 * FormLaporan memegang seluruh state (judul, lokasi, deskripsi), menggunakan
 * KolomTeks yang stateless untuk ketiganya, dan menyediakan tombol Kosongkan.
 */
@Composable
fun FormLaporanHoisting() {
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        KolomTeks(
            label = "Judul",
            value = judul,
            onValueChange = { judul = it },
        )
        KolomTeks(
            label = "Lokasi",
            value = lokasi,
            onValueChange = { lokasi = it },
        )
        KolomTeks(
            label = "Deskripsi",
            value = deskripsi,
            singleLine = false,
            minLines = 3,
            onValueChange = { deskripsi = it },
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
                onClick = {
                    judul = ""
                    lokasi = ""
                    deskripsi = ""
                },
            ) {
                Text("Kosongkan")
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text("Pratinjau Laporan", fontWeight = FontWeight.Bold)
                Text("Judul: ${judul.ifBlank { "-" }}")
                Text("Lokasi: ${lokasi.ifBlank { "-" }}")
                Text("Deskripsi: ${deskripsi.ifBlank { "-" }}")
            }
        }
    }
}

/**
 * Bagian 2 #3: Demo kesalahan umum — child menyimpan state sendiri (stateful).
 * Parent tidak bisa membaca nilai yang diketik ataupun mengosongkan kolom saat
 * tombol Kosongkan ditekan.
 */
@Composable
fun FormLaporanKesalahanStateful() {
    var pesanTombol by remember { mutableStateOf("Belum menekan Kosongkan") }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)),
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = "Kesalahan Umum: Komponen Child Stateful",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFC62828),
                )
                Text(
                    text = "Kolom di bawah memegang `remember` sendiri. Coba ketik teks lalu tekan tombol Kosongkan: teks tidak terhapus dan parent tidak tahu isinya.",
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        }

        KolomTeksStatefulSalah(label = "Judul (Stateful di child)")
        KolomTeksStatefulSalah(label = "Lokasi (Stateful di child)")
        KolomTeksStatefulSalah(label = "Deskripsi (Stateful di child)")

        Button(
            onClick = {
                pesanTombol = "Tombol Kosongkan diklik, tetapi state terkunci di child!"
            },
        ) {
            Text("Kosongkan")
        }

        Text(
            text = pesanTombol,
            color = Color(0xFFC62828),
            style = MaterialTheme.typography.bodySmall,
        )
    }
}
