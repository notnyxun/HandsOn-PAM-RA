package com.itera.pam.p6

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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
import com.itera.pam.p6.latihan.Handson1Screen
import com.itera.pam.p6.latihan.Handson2Screen
import com.itera.pam.p6.latihan.Handson3Screen

private enum class Screen(val label: String) {
    Menu("Menu"),
    Latihan1("1 — DTO laporan dan Ktor"),
    Latihan2("2 — Buat laporan"),
    Latihan3("3 — Daftar laporan"),
}

@Composable
fun App() {
    MaterialTheme {
        var screen by remember { mutableStateOf(Screen.Menu) }
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                if (screen != Screen.Menu) {
                    Button(onClick = { screen = Screen.Menu }) { Text("< Kembali ke Menu") }
                }
                when (screen) {
                    Screen.Menu -> {
                        Text("Hands-on Pertemuan 6")
                        Text("Networking — Ktor Client, JSON, Repository")
                        Screen.entries.filter { it != Screen.Menu }.forEach { item ->
                            Button(onClick = { screen = item }) { Text(item.label) }
                        }
                    }
                    Screen.Latihan1 -> Handson1Screen()
                    Screen.Latihan2 -> Handson2Screen(onSelesai = { screen = Screen.Latihan3 })
                    Screen.Latihan3 -> Handson3Screen()
                }
            }
        }
    }
}
