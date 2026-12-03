package com.itera.pam.p3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.laporan.LayarUtama
import com.itera.pam.p3.latihan.Handson1Screen
import com.itera.pam.p3.latihan.Handson2Screen
import com.itera.pam.p3.latihan.Handson3Screen
import com.itera.pam.p3.ui.LayoutDemoScreen
import com.itera.pam.p3.ui.SapaanPelapor
import com.itera.pam.p3.ui.SapaanPelaporScreen
import com.itera.pam.p3.ui.TombolAksiScreen

// Menu sederhana berbasis state untuk berpindah antar layar tugas & latihan.
private enum class Screen(val label: String) {
    Menu("Menu"),
    Sapaan("Bagian 1 - SapaanPelapor & Ikon"),
    TombolAksi("Bagian 1 - TombolAksi"),
    LayoutDemo("Bagian 2 - Layout & Modifier"),
    LayarUtama("Bagian 3 - LayarUtama (Laporan)"),
    Latihan1("Latihan 1 - ProfileCard"),
    Latihan2("Latihan 2 - Login Form"),
    Latihan3("Latihan 3 - Product List"),
}

@Composable
fun App() {
    MaterialTheme {
        var screen by remember { mutableStateOf(Screen.Menu) }

        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding()
                    .padding(16.dp)
            ) {
                if (screen != Screen.Menu) {
                    Button(onClick = { screen = Screen.Menu }) {
                        Text("< Kembali ke Menu")
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                    when (screen) {
                        Screen.Menu -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .verticalScroll(rememberScrollState()),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "Hands-on Pertemuan 3",
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Compose Multiplatform Basics",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Screen.entries.filter { it != Screen.Menu }.forEach { s ->
                                    Button(
                                        onClick = { screen = s },
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(s.label)
                                    }
                                }
                            }
                        }

                        Screen.Sapaan -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .verticalScroll(rememberScrollState())
                            ) {
                                SapaanPelaporScreen()
                            }
                        }

                        Screen.TombolAksi -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .verticalScroll(rememberScrollState())
                            ) {
                                TombolAksiScreen()
                            }
                        }

                        Screen.LayoutDemo -> LayoutDemoScreen()
                        Screen.LayarUtama -> LayarUtama()

                        Screen.Latihan1 -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .verticalScroll(rememberScrollState())
                            ) {
                                Handson1Screen()
                            }
                        }

                        Screen.Latihan2 -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .verticalScroll(rememberScrollState())
                            ) {
                                Handson2Screen()
                            }
                        }

                        Screen.Latihan3 -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .verticalScroll(rememberScrollState())
                            ) {
                                Handson3Screen()
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ContohSapaan() {
    SapaanPelapor(nama = "Bagas")
}
