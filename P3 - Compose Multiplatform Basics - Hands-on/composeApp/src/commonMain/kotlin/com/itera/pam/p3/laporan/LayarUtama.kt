package com.itera.pam.p3.laporan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.ui.SapaanPelapor

private enum class ModeLayarUtama(val label: String) {
    BelumSelesai("Belum Selesai"),
    Lazy200("200 LazyColumn"),
    Column200("200 Column+forEach"),
    TigaCara("3 Cara Kartu")
}

@Composable
fun LayarUtama(modifier: Modifier = Modifier) {
    var modeAktif by remember { mutableStateOf(ModeLayarUtama.BelumSelesai) }
    var laporanTerpilih by remember { mutableStateOf<Laporan?>(null) }

    // Bagian 3 #2: Filter hanya laporan yang belum Selesai, lalu urutkan terbaru di atas
    val laporanBelumSelesai = remember {
        daftarLaporanContoh
            .filter { it.status != StatusLaporan.SELESAI }
            .sortedByDescending { it.urutanWaktu }
    }

    // Bagian 3 #3 & #4: 200 laporan dibuat menggunakan fungsi `ulangi`
    val daftar200 = remember {
        buatDaftarLaporan200()
    }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        SapaanPelapor(nama = "Bagas")

        Text(
            text = "Daftar Laporan Fasilitas",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        // Pilihan mode untuk menguji seluruh bagian 3
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            ModeLayarUtama.entries.take(2).forEach { mode ->
                FilterChip(
                    selected = modeAktif == mode,
                    onClick = { modeAktif = mode },
                    label = { Text(mode.label, style = MaterialTheme.typography.labelSmall) }
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            ModeLayarUtama.entries.drop(2).forEach { mode ->
                FilterChip(
                    selected = modeAktif == mode,
                    onClick = { modeAktif = mode },
                    label = { Text(mode.label, style = MaterialTheme.typography.labelSmall) }
                )
            }
        }

        laporanTerpilih?.let { laporan ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Laporan terpilih",
                        tint = Color(0xFF2E7D32)
                    )
                    Text(
                        text = "Terpilih: ${laporan.judul} (${laporan.status.label})",
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        when (modeAktif) {
            ModeLayarUtama.BelumSelesai -> {
                Text(
                    text = "Menampilkan ${laporanBelumSelesai.size} laporan belum selesai (terbaru di atas).",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
                LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    contentPadding = PaddingValues(bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(
                        items = laporanBelumSelesai,
                        key = { it.id }
                    ) { laporan ->
                        KartuLaporan(
                            laporan = laporan,
                            onKlik = { laporanTerpilih = laporan }
                        )
                    }
                }
            }

            ModeLayarUtama.Lazy200 -> {
                Text(
                    text = "200 Laporan dengan LazyColumn (hanya item terlihat yang di-compose).",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
                LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    contentPadding = PaddingValues(bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(
                        items = daftar200,
                        key = { it.id }
                    ) { laporan ->
                        KartuLaporan(
                            laporan = laporan,
                            onKlik = { laporanTerpilih = laporan }
                        )
                    }
                }
            }

            ModeLayarUtama.Column200 -> {
                Text(
                    text = "200 Laporan dengan Column + forEach (seluruh 200 item langsung di-compose sekaligus).",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFD32F2F)
                )
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    daftar200.forEach { laporan ->
                        KartuLaporan(
                            laporan = laporan,
                            onKlik = { laporanTerpilih = laporan }
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            ModeLayarUtama.TigaCara -> {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                ) {
                    DemoTigaCaraKartuLaporan()
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}
