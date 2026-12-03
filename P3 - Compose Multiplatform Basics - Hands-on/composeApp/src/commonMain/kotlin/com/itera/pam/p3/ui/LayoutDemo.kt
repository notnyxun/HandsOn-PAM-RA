package com.itera.pam.p3.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

private enum class ModeArrangement(val label: String) {
    SpacedBy("spacedBy(12.dp)"),
    SpaceBetween("SpaceBetween"),
    Center("Center")
}

// Bagian 2 #1: LayarDaftar dengan spacedBy, SpaceBetween, dan Center
@Composable
fun LayarDaftar(
    arrangement: Arrangement.Vertical,
    modifier: Modifier = Modifier
) {
    val itemDaftar = listOf(
        "Laporan #1 — Lampu koridor mati",
        "Laporan #2 — Proyektor tidak menyala",
        "Laporan #3 — Keran toilet bocor",
        "Laporan #4 — AC ruangan tidak dingin"
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(260.dp)
            .border(1.dp, Color(0xFFBDBDBD), RoundedCornerShape(8.dp))
            .background(Color(0xFFFAFAFA), RoundedCornerShape(8.dp))
            .padding(12.dp),
        verticalArrangement = arrangement
    ) {
        itemDaftar.forEach { judul ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
            ) {
                Text(
                    text = judul,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

// Bagian 2 #2: BarisLokasi dengan weight(2f) pada lokasi dan weight(1f) pada waktu
@Composable
fun BarisLokasi(
    lokasi: String,
    waktu: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = lokasi,
            modifier = Modifier
                .weight(2f)
                .background(Color(0xFFE3F2FD), RoundedCornerShape(6.dp))
                .padding(8.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = waktu,
            modifier = Modifier
                .weight(1f)
                .background(Color(0xFFFFF3E0), RoundedCornerShape(6.dp))
                .padding(8.dp),
            textAlign = TextAlign.End,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

// Bagian 2 #3: LabelStatus dan FotoLaporan di dalam Box
@Composable
fun FotoLaporan(
    modifier: Modifier = Modifier,
    judulFoto: String = "Foto Bukti Laporan",
    warnaLatar: Color = Color(0xFF3949AB),
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(warnaLatar, RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = judulFoto,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun LabelStatus(
    status: String,
    warnaLatar: Color = Color(0xFFE65100),
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(warnaLatar, RoundedCornerShape(6.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = status,
            color = Color.White,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

// Bagian 2 #4: Urutan Modifier padding(16.dp).background(...).padding(8.dp)
@Composable
fun DemoUrutanModifier(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "1) padding(16.dp).background(Biru).padding(8.dp)",
            fontWeight = FontWeight.SemiBold
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color.Gray, RoundedCornerShape(4.dp))
        ) {
            Box(
                modifier = Modifier
                    .padding(16.dp)
                    .background(Color(0xFF1976D2))
                    .padding(8.dp)
            ) {
                Text(
                    text = "Area luar 16.dp transparan (margin), kotak biru punya padding dalam 8.dp.",
                    color = Color.White
                )
            }
        }

        Text(
            text = "2) Pembanding: background(Hijau).padding(16.dp)",
            fontWeight = FontWeight.SemiBold
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color.Gray, RoundedCornerShape(4.dp))
        ) {
            Box(
                modifier = Modifier
                    .background(Color(0xFF2E7D32))
                    .padding(16.dp)
            ) {
                Text(
                    text = "Background hijau digambar dulu sampai tepi luar, baru teks diberi jarak 16.dp.",
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun LayoutDemoScreen() {
    var modeArrangement by remember { mutableStateOf(ModeArrangement.SpacedBy) }
    var tukarUrutanBox by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Bagian 2 — Column, Row, Box, dan Modifier",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        // 1. LayarDaftar
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "1. LayarDaftar (Vertical Arrangement)",
                    fontWeight = FontWeight.Bold
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    ModeArrangement.entries.forEach { mode ->
                        FilterChip(
                            selected = modeArrangement == mode,
                            onClick = { modeArrangement = mode },
                            label = { Text(mode.label, style = MaterialTheme.typography.labelSmall) }
                        )
                    }
                }
                val arrangement = when (modeArrangement) {
                    ModeArrangement.SpacedBy -> Arrangement.spacedBy(12.dp)
                    ModeArrangement.SpaceBetween -> Arrangement.SpaceBetween
                    ModeArrangement.Center -> Arrangement.Center
                }
                LayarDaftar(arrangement = arrangement)
            }
        }

        // 2. BarisLokasi
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "2. BarisLokasi (weight 2f vs 1f)",
                    fontWeight = FontWeight.Bold
                )
                BarisLokasi(
                    lokasi = "Gedung Kuliah Umum (GKU 1) Lantai 3 Ruang 304",
                    waktu = "10 menit lalu"
                )
                Text(
                    text = "Lokasi mendapat 2/3 lebar Row (weight 2f) dan waktu mendapat 1/3 lebar Row (weight 1f).",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
        }

        // 3. LabelStatus dan FotoLaporan di dalam Box
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "3. Urutan Anak Box (FotoLaporan & LabelStatus)",
                    fontWeight = FontWeight.Bold
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                ) {
                    if (!tukarUrutanBox) {
                        FotoLaporan()
                        LabelStatus(
                            status = "DIPROSES",
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(10.dp)
                        )
                    } else {
                        LabelStatus(
                            status = "DIPROSES",
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(10.dp)
                        )
                        FotoLaporan()
                    }
                }
                Button(onClick = { tukarUrutanBox = !tukarUrutanBox }) {
                    Text(
                        if (!tukarUrutanBox) "Tukar Urutan Anak Box"
                        else "Kembalikan Urutan Normal"
                    )
                }
                Text(
                    text = if (!tukarUrutanBox) {
                        "Urutan: FotoLaporan dulu, lalu LabelStatus -> LabelStatus tampil di atas foto."
                    } else {
                        "Urutan ditukar: LabelStatus dulu, lalu FotoLaporan -> FotoLaporan menutupi LabelStatus!"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
        }

        // 4. Urutan Modifier
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "4. Pembuktian Urutan Modifier",
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                DemoUrutanModifier()
            }
        }
    }
}
