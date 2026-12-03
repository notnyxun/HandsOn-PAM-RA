package com.itera.pam.p4.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun FormLaporanScreen(
    modifier: Modifier = Modifier,
    vm: FormLaporanViewModel = viewModel { FormLaporanViewModel() },
) {
    val state by vm.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "Form Laporan Baru (MVVM)",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
        )

        KolomTeks(
            label = "Judul (${state.judul.length}/40)",
            value = state.judul,
            pesanGalat = state.pesanGalatJudul,
            onValueChange = vm::ubahJudul,
        )

        KolomTeks(
            label = "Lokasi",
            value = state.lokasi,
            onValueChange = vm::ubahLokasi,
        )

        KolomTeks(
            label = "Deskripsi",
            value = state.deskripsi,
            singleLine = false,
            minLines = 3,
            onValueChange = vm::ubahDeskripsi,
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = vm::kirim,
                enabled = state.bisaKirim,
            ) {
                Text(if (state.sedangMengirim) "Mengirim..." else "Kirim")
            }

            OutlinedButton(
                onClick = vm::kosongkan,
                enabled = !state.sedangMengirim,
            ) {
                Text("Kosongkan")
            }
        }

        state.pesan?.let { pesanSukses ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
            ) {
                Text(
                    text = pesanSukses,
                    modifier = Modifier.padding(12.dp),
                    color = Color(0xFF2E7D32),
                    fontWeight = FontWeight.Medium,
                )
            }
        }
    }
}
