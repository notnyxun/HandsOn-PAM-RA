package com.itera.pam.p4.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private enum class ModeBagian1(val label: String) {
    VariabelBiasa("1. Var Biasa"),
    TanpaRemember("2. Tanpa Remember"),
    RotasiSaveable("3. remember vs Saveable"),
    TigaGaya("4. Tiga Gaya State"),
}

@Composable
fun Bagian1StateScreen(modifier: Modifier = Modifier) {
    var modeAktif by rememberSaveable { mutableStateOf(ModeBagian1.VariabelBiasa) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "Bagian 1: State & Recomposition",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            ModeBagian1.entries.take(2).forEach { mode ->
                FilterChip(
                    selected = modeAktif == mode,
                    onClick = { modeAktif = mode },
                    label = { Text(mode.label, style = MaterialTheme.typography.labelSmall) },
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            ModeBagian1.entries.drop(2).forEach { mode ->
                FilterChip(
                    selected = modeAktif == mode,
                    onClick = { modeAktif = mode },
                    label = { Text(mode.label, style = MaterialTheme.typography.labelSmall) },
                )
            }
        }

        when (modeAktif) {
            ModeBagian1.VariabelBiasa -> FormLaporanVariabelBiasa()
            ModeBagian1.TanpaRemember -> FormLaporanTanpaRemember()
            ModeBagian1.RotasiSaveable -> FormLaporanUjiRotasi()
            ModeBagian1.TigaGaya -> FormLaporanTigaGaya()
        }
    }
}

/**
 * Bagian 1 #1: Versi variabel biasa dengan println(it).
 * Saat mengetik, nilai `it` tercetak di Logcat/konsol, tetapi tampilan tetap kosong
 * karena Compose tidak memantau variabel biasa sehingga tidak memicu recomposition.
 */
@Composable
fun FormLaporanVariabelBiasa() {
    var judul = ""

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = "1. FormLaporan Variabel Biasa (var judul = \"\")",
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = "Ketik \"AC\" di kolom bawah lalu cek Logcat (tag/System.out). Kolom dan penghitung tetap 0.",
                style = MaterialTheme.typography.bodySmall,
            )
            TextField(
                value = judul,
                onValueChange = {
                    println("Bagian1_VarBiasa println(it): $it")
                    judul = it
                },
                label = { Text("Judul") },
                modifier = Modifier.fillMaxWidth(),
            )
            Text("${judul.length} dari 40 karakter")
        }
    }
}

/**
 * Bagian 1 #2: mutableStateOf("") tanpa remember.
 * Compose mendeteksi perubahan dan melakukan recomposition, tetapi setiap recomposition
 * mengeksekusi ulang mutableStateOf("") sehingga nilainya terus ter-reset ke kosong.
 */
@Composable
@Suppress("UnrememberedMutableState")
fun FormLaporanTanpaRemember() {
    var judul by mutableStateOf("")

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)),
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = "2. mutableStateOf tanpa remember",
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = "Setiap perubahan memicu recomposition, lalu baris mutableStateOf(\"\") dipanggil ulang sehingga state kembali kosong.",
                style = MaterialTheme.typography.bodySmall,
            )
            TextField(
                value = judul,
                onValueChange = {
                    println("Bagian1_TanpaRemember println(it): $it")
                    judul = it
                },
                label = { Text("Judul (tanpa remember)") },
                modifier = Modifier.fillMaxWidth(),
            )
            Text("${judul.length} dari 40 karakter")
        }
    }
}

/**
 * Bagian 1 #3: Uji rotasi di emulator Android (remember vs rememberSaveable).
 */
@Composable
fun FormLaporanUjiRotasi() {
    var judulRemember by remember { mutableStateOf("") }
    var judulSaveable by rememberSaveable { mutableStateOf("") }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = "3. Uji Rotasi: remember vs rememberSaveable",
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = "Isi kedua kolom lalu putar emulator (Ctrl + Panah Kiri/Kanan). " +
                    "Kolom remember akan hilang, sedangkan rememberSaveable tetap bertahan.",
                style = MaterialTheme.typography.bodySmall,
            )

            OutlinedTextField(
                value = judulRemember,
                onValueChange = { judulRemember = it },
                label = { Text("Judul (remember)") },
                modifier = Modifier.fillMaxWidth(),
            )
            Text("Isi remember: \"$judulRemember\" (${judulRemember.length} karakter)")

            Spacer(modifier = Modifier.height(4.dp))

            OutlinedTextField(
                value = judulSaveable,
                onValueChange = { judulSaveable = it },
                label = { Text("Lokasi (rememberSaveable)") },
                modifier = Modifier.fillMaxWidth(),
            )
            Text("Isi rememberSaveable: \"$judulSaveable\" (${judulSaveable.length} karakter)")
        }
    }
}

/**
 * Bagian 1 #4: Tiga gaya penulisan state yang sama maknanya.
 */
@Composable
fun FormLaporanTigaGaya() {
    // Gaya 1: Delegate `by`
    var judulBy by remember { mutableStateOf("") }

    // Gaya 2: Objek State<String> dengan `.value`
    val judulValue = remember { mutableStateOf("") }

    // Gaya 3: Destructuring (getter, setter)
    val (judulDestruct, setJudulDestruct) = remember { mutableStateOf("") }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = "4. Tiga Gaya Penulisan State",
                fontWeight = FontWeight.Bold,
            )

            OutlinedTextField(
                value = judulBy,
                onValueChange = { judulBy = it },
                label = { Text("Gaya 1: var judul by remember { mutableStateOf(\"\") }") },
                modifier = Modifier.fillMaxWidth(),
            )
            Text("Gaya 1: \"$judulBy\"")

            OutlinedTextField(
                value = judulValue.value,
                onValueChange = { judulValue.value = it },
                label = { Text("Gaya 2: val judul = remember { mutableStateOf(\"\") }") },
                modifier = Modifier.fillMaxWidth(),
            )
            Text("Gaya 2: \"${judulValue.value}\"")

            OutlinedTextField(
                value = judulDestruct,
                onValueChange = { setJudulDestruct(it) },
                label = { Text("Gaya 3: val (judul, setJudul) = remember { mutableStateOf(\"\") }") },
                modifier = Modifier.fillMaxWidth(),
            )
            Text("Gaya 3: \"$judulDestruct\"")
        }
    }
}
