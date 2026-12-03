package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

fun pesanUntuk(error: Throwable): String =
    error.message?.takeIf { it.isNotBlank() } ?: "Tidak dapat terhubung ke server. Periksa koneksi internet."

interface SumberLaporanJaringan {
    suspend fun ambilSemua(): List<Laporan>
    suspend fun kirim(judul: String, deskripsi: String): String
}

class KtorSumberLaporanJaringan(
    private val api: LaporanApi = LaporanApi()
) : SumberLaporanJaringan {
    override suspend fun ambilSemua(): List<Laporan> =
        api.getSemua().map { it.keLaporan() }

    override suspend fun kirim(judul: String, deskripsi: String): String {
        api.post(LaporanBaruDto(title = judul, body = deskripsi))
        return "Laporan terkirim"
    }
}

class LaporanRepository(
    private val sumber: SumberLaporanJaringan = KtorSumberLaporanJaringan()
) {
    suspend fun getLaporan(): List<Laporan> = sumber.ambilSemua()
    suspend fun kirim(judul: String, deskripsi: String): String =
        sumber.kirim(judul, deskripsi)
}

sealed interface UiState {
    data object Loading : UiState
    data class Success(val laporan: List<Laporan>) : UiState
    data class Error(val message: String) : UiState
    data object Empty : UiState
}

class LaporanStateHolder(
    private val repository: LaporanRepository = LaporanRepository()
) {
    private val _state = MutableStateFlow<UiState>(UiState.Loading)
    val state: StateFlow<UiState> = _state.asStateFlow()

    suspend fun load() {
        _state.value = UiState.Loading
        try {
            val laporan = repository.getLaporan()
            _state.value = if (laporan.isEmpty()) UiState.Empty else UiState.Success(laporan)
        } catch (error: Exception) {
            _state.value = UiState.Error(pesanUntuk(error))
        }
    }
}

@Composable
fun Handson2Screen(onSelesai: () -> Unit = {}) {
    val repository = remember { LaporanRepository() }
    val scope = rememberCoroutineScope()
    var judul by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }
    var sedangKirim by remember { mutableStateOf(false) }
    var pesan by remember { mutableStateOf<String?>(null) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Buat Laporan Kampus")
        Text("Kirim laporan fasilitas ke API melalui SumberLaporanJaringan.")
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul laporan") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsi") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )
        Button(
            enabled = !sedangKirim && judul.isNotBlank() && deskripsi.isNotBlank(),
            onClick = {
                scope.launch {
                    sedangKirim = true
                    pesan = null
                    try {
                        val hasil = repository.kirim(judul.trim(), deskripsi.trim())
                        pesan = hasil
                        if (hasil == "Laporan terkirim") onSelesai()
                    } catch (error: Exception) {
                        pesan = pesanUntuk(error)
                    } finally {
                        sedangKirim = false
                    }
                }
            }
        ) {
            if (sedangKirim) CircularProgressIndicator()
            else Text("Kirim laporan")
        }
        pesan?.let { Text(it) }
    }
}
