package com.itera.pam.p4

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
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.itera.pam.p4.latihan.Handson1Screen
import com.itera.pam.p4.latihan.Handson2Screen
import com.itera.pam.p4.latihan.Handson3Screen
import com.itera.pam.p4.ui.Bagian1StateScreen
import com.itera.pam.p4.ui.Bagian2StateHoistingScreen
import com.itera.pam.p4.ui.Bagian3MvvmScreen

// Menu sederhana berbasis state (rememberSaveable agar posisi layar tetap terjaga saat rotasi).
private enum class Screen(val label: String) {
    Menu("Menu"),
    Bagian1("Bagian 1 - State & Rotasi"),
    Bagian2("Bagian 2 - State Hoisting"),
    Bagian3("Bagian 3 - MVVM & PenyimpananLaporan"),
    Latihan1("Latihan 1 - Counter dengan State"),
    Latihan2("Latihan 2 - Form + State Hoisting"),
    Latihan3("Latihan 3 - Todo App + ViewModel"),
}

@Composable
fun App() {
    MaterialTheme {
        var screen by rememberSaveable { mutableStateOf(Screen.Menu) }

        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding()
                    .padding(16.dp),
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
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Text(
                                    text = "Hands-on Pertemuan 4",
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                )
                                Text(
                                    text = "State Management & MVVM",
                                    style = MaterialTheme.typography.bodyMedium,
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Screen.entries.filter { it != Screen.Menu }.forEach { s ->
                                    Button(
                                        onClick = { screen = s },
                                        modifier = Modifier.fillMaxWidth(),
                                    ) {
                                        Text(s.label)
                                    }
                                }
                            }
                        }

                        Screen.Bagian1 -> Bagian1StateScreen()
                        Screen.Bagian2 -> Bagian2StateHoistingScreen()
                        Screen.Bagian3 -> Bagian3MvvmScreen()
                        Screen.Latihan1 -> Handson1Screen()
                        Screen.Latihan2 -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .verticalScroll(rememberScrollState()),
                            ) {
                                Handson2Screen()
                            }
                        }
                        Screen.Latihan3 -> Handson3Screen()
                    }
                }
            }
        }
    }
}
