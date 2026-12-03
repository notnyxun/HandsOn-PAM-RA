package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun Handson3Screen() {
    val holder = remember { LaporanStateHolder() }
    val state by holder.state.collectAsState()
    val scope = rememberCoroutineScope()
    LaunchedEffect(holder) { holder.load() }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Daftar Laporan Kampus")
        when (val current = state) {
            UiState.Loading -> CircularProgressIndicator()
            is UiState.Success -> LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(current.laporan, key = { it.id }) { laporan ->
                    Column(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                        Text(laporan.judul)
                        Text(laporan.deskripsi)
                        Text("Pelapor #${laporan.pelaporId}")
                    }
                }
            }
            is UiState.Error -> {
                Text("Gagal memuat laporan: ${current.message}")
                Button(onClick = { scope.launch { holder.load() } }) {
                    Text("Coba lagi")
                }
            }
            UiState.Empty -> Text("Belum ada laporan.")
        }
    }
}
