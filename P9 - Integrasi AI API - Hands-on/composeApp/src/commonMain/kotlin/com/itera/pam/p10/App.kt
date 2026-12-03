package com.itera.pam.p10

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.latihan.Handson1Screen
import com.itera.pam.p10.latihan.Handson2Screen
import com.itera.pam.p10.latihan.Handson3Screen
import com.itera.pam.p10.ui.AsistenScreen

// Menu sederhana berbasis state (BUKAN Navigation Component — itu materi
// Pertemuan 5) untuk berpindah antar layar latihan di hands-on ini.
private enum class Screen(val label: String) {
    Menu("Menu"),
    Latihan1("Latihan 1 - Panggil AI API Dasar"),
    Latihan2("Latihan 2 - Prompt Engineering"),
    Latihan3("Latihan 3 - AI-Powered Chat UI"),
    Asisten("Bagian 3 - Layar Asisten AI"),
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
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (screen != Screen.Menu) {
                    Button(onClick = { screen = Screen.Menu }) { Text("< Kembali ke Menu") }
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    when (screen) {
                        Screen.Menu -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .verticalScroll(rememberScrollState()),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text("Hands-on Pertemuan 9 / 10", style = MaterialTheme.typography.headlineSmall)
                                Text("Integrasi Sistem Cerdas (AI API)", style = MaterialTheme.typography.bodyMedium)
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

                        Screen.Latihan1 -> Handson1Screen()
                        Screen.Latihan2 -> Handson2Screen()
                        Screen.Latihan3 -> Handson3Screen()
                        Screen.Asisten -> AsistenScreen()
                    }
                }
            }
        }
    }
}
