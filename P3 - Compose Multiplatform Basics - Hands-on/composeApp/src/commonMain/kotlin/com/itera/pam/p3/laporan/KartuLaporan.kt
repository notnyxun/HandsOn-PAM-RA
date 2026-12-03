package com.itera.pam.p3.laporan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.ui.BarisLokasi
import com.itera.pam.p3.ui.FotoLaporan
import com.itera.pam.p3.ui.LabelStatus

/**
 * Bagian 3 #1: KartuLaporan dengan parameter ringkas (`laporan`, `onKlik`, dan `modifier` opsional).
 */
@Composable
fun KartuLaporan(
    laporan: Laporan,
    modifier: Modifier = Modifier,
    onKlik: () -> Unit
) {
    Card(
        onClick = onKlik,
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Thumbnail foto + overlay status di dalam Box
            Box(
                modifier = Modifier.size(88.dp)
            ) {
                FotoLaporan(
                    judulFoto = "#${laporan.id}",
                    warnaLatar = laporan.warnaFoto
                )
                LabelStatus(
                    status = laporan.status.label,
                    warnaLatar = laporan.status.warna,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(4.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = laporan.judul,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = laporan.deskripsi,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.DarkGray,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(2.dp))

                BarisLokasi(
                    lokasi = laporan.lokasi,
                    waktu = laporan.waktuLabel
                )
            }
        }
    }
}

/**
 * Demonstrasi pemakaian KartuLaporan dengan 3 cara berbeda:
 * 1. Positional + trailing lambda
 * 2. Named arguments eksplisit
 * 3. Named arguments dengan custom modifier + trailing lambda
 */
@Composable
fun DemoTigaCaraKartuLaporan(modifier: Modifier = Modifier) {
    val contoh1 = daftarLaporanContoh[0]
    val contoh2 = daftarLaporanContoh[2]
    val contoh3 = daftarLaporanContoh[3]
    var infoKlik by remember { mutableStateOf("Ketuk salah satu kartu di bawah untuk menguji onKlik.") }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = infoKlik,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF1565C0)
        )

        // Cara 1: Positional argument + trailing lambda
        Text("Cara 1: Positional + trailing lambda", style = MaterialTheme.typography.labelMedium)
        KartuLaporan(contoh1) {
            infoKlik = "Cara 1 diklik: ${contoh1.judul}"
        }

        // Cara 2: Named arguments eksplisit
        Text("Cara 2: Named arguments eksplisit", style = MaterialTheme.typography.labelMedium)
        KartuLaporan(
            laporan = contoh2,
            onKlik = { infoKlik = "Cara 2 diklik: ${contoh2.judul}" }
        )

        // Cara 3: Named arguments + custom modifier + trailing lambda
        Text("Cara 3: Named arguments + modifier + trailing lambda", style = MaterialTheme.typography.labelMedium)
        KartuLaporan(
            laporan = contoh3,
            modifier = Modifier.padding(horizontal = 6.dp)
        ) {
            infoKlik = "Cara 3 diklik: ${contoh3.judul}"
        }
    }
}
