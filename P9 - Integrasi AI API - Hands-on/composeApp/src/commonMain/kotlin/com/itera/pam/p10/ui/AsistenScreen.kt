package com.itera.pam.p10.ui

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.itera.pam.p10.ai.AsistenGagal
import com.itera.pam.p10.ai.AsistenGemini
import com.itera.pam.p10.ai.AsistenLaporan
import com.itera.pam.p10.ai.AsistenPalsu
import com.itera.pam.p10.ai.GEDUNG
import com.itera.pam.p10.ai.KATEGORI
import com.itera.pam.p10.ai.PROMPT_VERSI
import com.itera.pam.p10.ai.URGENSI

enum class ModeAsisten(val label: String) {
    Palsu("AsistenPalsu"),
    Gemini("AsistenGemini"),
    Gagal("AsistenGagal")
}

@Composable
fun AsistenScreen() {
    var mode by remember { mutableStateOf(ModeAsisten.Palsu) }

    // Penggantian implementasi cukup satu baris pada pembuatan AsistenLaporan:
    val asisten: AsistenLaporan = remember(mode) {
        when (mode) {
            ModeAsisten.Palsu -> AsistenPalsu()
            ModeAsisten.Gemini -> AsistenGemini()
            ModeAsisten.Gagal -> AsistenGagal()
        }
    }
    val viewModel = remember(asisten) { AsistenViewModel(asisten) }
    val state by viewModel.ui.collectAsStateWithLifecycle()

    var deskripsi by remember { mutableStateOf("AC di GKU 1 R201 netes terus ke meja dosen, lantainya jadi licin") }
    var kategori by remember { mutableStateOf(KATEGORI.first()) }
    var gedung by remember { mutableStateOf(GEDUNG.first()) }
    var urgensi by remember { mutableStateOf(URGENSI.first()) }
    var statusKirim by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            "Asisten Laporan AI (Prompt $PROMPT_VERSI)",
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            "Teks deskripsi dikirim ke layanan AI (jangan masukkan NIM, nomor HP, atau data pribadi).",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ModeAsisten.entries.forEach { pilihan ->
                FilterChip(
                    selected = mode == pilihan,
                    onClick = {
                        mode = pilihan
                        statusKirim = ""
                    },
                    label = { Text(pilihan.label) }
                )
            }
        }

        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsi laporan") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Button(
            onClick = {
                statusKirim = ""
                viewModel.minta(deskripsi)
            },
            enabled = state != AsistenUiState.Memuat && deskripsi.isNotBlank()
        ) {
            Text(if (state == AsistenUiState.Memuat) "Meminta saran..." else "Minta saran AI")
        }

        when (val ui = state) {
            AsistenUiState.Kosong -> {
                Text(
                    "Status: Kosong — isi deskripsi lalu tekan \"Minta saran AI\" atau isi form manual di bawah.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            AsistenUiState.Memuat -> {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                    Text("Sedang meminta saran AI...")
                }
            }

            is AsistenUiState.Saran -> {
                KartuSaran(
                    saran = ui.isi,
                    onPakai = {
                        if (ui.isi.kategori in KATEGORI) kategori = ui.isi.kategori
                        if (ui.isi.gedung in GEDUNG) gedung = ui.isi.gedung
                        if (ui.isi.urgensi in URGENSI) urgensi = ui.isi.urgensi
                        viewModel.abaikan()
                    },
                    onAbaikan = { viewModel.abaikan() }
                )
            }

            is AsistenUiState.Gagal -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = ui.pesan,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        OutlinedButton(onClick = { viewModel.minta(deskripsi) }) {
                            Text("Coba lagi")
                        }
                    }
                }
            }
        }

        Text("Form Laporan (tetap bisa diubah manual)", style = MaterialTheme.typography.titleSmall)

        PilihanChips(label = "Kategori", opsi = KATEGORI, terpilih = kategori, onPilih = { kategori = it })
        PilihanChips(label = "Gedung", opsi = GEDUNG, terpilih = gedung, onPilih = { gedung = it })
        PilihanChips(label = "Urgensi", opsi = URGENSI, terpilih = urgensi, onPilih = { urgensi = it })

        Button(
            onClick = {
                statusKirim = "Laporan siap dikirim: [$kategori] di $gedung (Urgensi: $urgensi)"
            },
            enabled = deskripsi.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Kirim Laporan")
        }

        if (statusKirim.isNotBlank()) {
            Text(
                text = statusKirim,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun PilihanChips(
    label: String,
    opsi: List<String>,
    terpilih: String,
    onPilih: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(label, style = MaterialTheme.typography.labelMedium)
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            opsi.forEach { item ->
                FilterChip(
                    selected = item == terpilih,
                    onClick = { onPilih(item) },
                    label = { Text(item) }
                )
            }
        }
    }
}
