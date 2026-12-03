package com.itera.pam.p5

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.itera.pam.p5.data.DetailUiState
import com.itera.pam.p5.data.DetailViewModel
import com.itera.pam.p5.data.PenyimpananLaporan
import com.itera.pam.p5.data.StatusLaporan
import com.itera.pam.p5.latihan.Handson1Screen
import com.itera.pam.p5.latihan.Handson2Screen
import com.itera.pam.p5.latihan.Handson3Screen
import com.itera.pam.p5.nav.RuteAsisten
import com.itera.pam.p5.nav.RuteBeranda
import com.itera.pam.p5.nav.RuteDetail
import com.itera.pam.p5.nav.RuteForm
import com.itera.pam.p5.nav.RuteProfil

@Composable
fun App() {
    MaterialTheme {
        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = backStackEntry?.destination

        Scaffold(
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentDestination.isRoute<RuteBeranda>(),
                        onClick = { navController.pindahTab(RuteBeranda) },
                        icon = {},
                        label = { Text("Laporan") },
                    )
                    NavigationBarItem(
                        selected = currentDestination.isRoute<RuteAsisten>(),
                        onClick = { navController.pindahTab(RuteAsisten) },
                        icon = {},
                        label = { Text("Asisten") },
                    )
                    NavigationBarItem(
                        selected = currentDestination.isRoute<RuteProfil>(),
                        onClick = { navController.pindahTab(RuteProfil) },
                        icon = {},
                        label = { Text("Profil") },
                    )
                }
            },
        ) { paddingValues ->
            NavHost(
                navController = navController,
                startDestination = RuteBeranda,
                modifier = Modifier.padding(paddingValues),
            ) {
                composable<RuteBeranda> {
                    BerandaLaporan(
                        onBukaDetail = { navController.navigate(RuteDetail(it)) },
                        onBukaForm = { navController.navigate(RuteForm) },
                    )
                }
                composable<RuteDetail> { entry ->
                    val id = entry.toRoute<RuteDetail>().id
                    val detailViewModel: DetailViewModel = viewModel(
                        key = "detail-$id",
                        viewModelStoreOwner = entry,
                    ) { DetailViewModel(id) }
                    LayarDetail(detailViewModel)
                }
                composable<RuteForm> {
                    FormLaporan {
                        navController.popBackStack<RuteBeranda>(inclusive = false)
                    }
                }
                composable<RuteAsisten> { HalamanSederhana() }
                composable<RuteProfil> { HalamanProfil(navController) }
            }
        }
    }
}

private inline fun <reified T : Any> NavDestination?.isRoute(): Boolean =
    this?.hasRoute<T>() == true

private fun NavHostController.pindahTab(route: Any) {
    when (route) {
        RuteBeranda -> navigate(RuteBeranda) {
            popUpTo<RuteBeranda> { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
        RuteAsisten -> navigate(RuteAsisten) {
            popUpTo<RuteBeranda> { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
        RuteProfil -> navigate(RuteProfil) {
            popUpTo<RuteBeranda> { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }
}

@Composable
private fun BerandaLaporan(
    onBukaDetail: (Int) -> Unit,
    onBukaForm: () -> Unit,
) {
    val daftar by PenyimpananLaporan.daftar.collectAsState()
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("LaporKampus", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = onBukaForm, modifier = Modifier.fillMaxWidth()) {
            Text("Buat laporan")
        }
        LazyColumn {
            items(daftar, key = { it.id }) { laporan ->
                Button(
                    onClick = { onBukaDetail(laporan.id) },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                ) {
                    Column {
                        Text(laporan.judul)
                        Text("${laporan.lokasi} • ${laporan.status.label}")
                    }
                }
            }
        }
    }
}

@Composable
private fun LayarDetail(viewModel: DetailViewModel) {
    val state by viewModel.uiState.collectAsState()
    Column(Modifier.fillMaxSize().padding(24.dp)) {
        when (val detail = state) {
            DetailUiState.Memuat -> Text("Memuat laporan…")
            is DetailUiState.TidakDitemukan -> Text("Laporan #${detail.id} tidak ditemukan.")
            is DetailUiState.Berhasil -> {
                val laporan = detail.laporan
                Text(laporan.judul, style = MaterialTheme.typography.headlineSmall)
                Text("Lokasi: ${laporan.lokasi}")
                Text("Deskripsi: ${laporan.deskripsi}")
                Text("Status: ${laporan.status.label}")
                Spacer(Modifier.height(16.dp))
                Button(onClick = {
                    val statusBerikutnya = when (laporan.status) {
                        StatusLaporan.BARU -> StatusLaporan.DIPROSES
                        StatusLaporan.DIPROSES -> StatusLaporan.SELESAI
                        StatusLaporan.SELESAI -> StatusLaporan.BARU
                    }
                    PenyimpananLaporan.ubahStatus(laporan.id, statusBerikutnya)
                }) {
                    Text("Ubah status")
                }
            }
        }
    }
}

@Composable
private fun FormLaporan(selesai: () -> Unit) {
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }
    var tersimpan by remember { mutableStateOf(false) }

    LaunchedEffect(tersimpan) {
        if (tersimpan) selesai()
    }

    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Form Laporan", style = MaterialTheme.typography.headlineSmall)
        androidx.compose.material3.OutlinedTextField(
            value = judul, onValueChange = { judul = it }, label = { Text("Judul") },
            modifier = Modifier.fillMaxWidth(),
        )
        androidx.compose.material3.OutlinedTextField(
            value = lokasi, onValueChange = { lokasi = it }, label = { Text("Lokasi") },
            modifier = Modifier.fillMaxWidth(),
        )
        androidx.compose.material3.OutlinedTextField(
            value = deskripsi, onValueChange = { deskripsi = it }, label = { Text("Deskripsi") },
            modifier = Modifier.fillMaxWidth(),
        )
        Button(
            enabled = judul.isNotBlank() && lokasi.isNotBlank(),
            onClick = {
                PenyimpananLaporan.tambah(judul, lokasi, deskripsi)
                tersimpan = true
            },
        ) { Text("Kirim laporan") }
    }
}

@Composable
private fun HalamanSederhana() {
    Column(Modifier.fillMaxSize().padding(24.dp)) {
        Text("Asisten Kampus", style = MaterialTheme.typography.headlineMedium)
        Text("Halaman contoh untuk latihan navigasi.")
    }
}

@Composable
private fun HalamanProfil(navController: NavHostController) {
    var latihanTerpilihan by rememberSaveable { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        if (latihanTerpilihan == 0) {
            Text("Profil", style = MaterialTheme.typography.headlineMedium)
            Text("Latihan navigasi P5")
            Button(onClick = { navController.navigate(RuteDetail(999)) }) {
                Text("Uji detail dengan ID tidak ada")
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { latihanTerpilihan = 1 }) { Text("Latihan 1") }
                Button(onClick = { latihanTerpilihan = 2 }) { Text("Latihan 2") }
                Button(onClick = { latihanTerpilihan = 3 }) { Text("Latihan 3") }
            }
        } else {
            Button(onClick = { latihanTerpilihan = 0 }) { Text("Kembali ke pilihan latihan") }
            when (latihanTerpilihan) {
                1 -> Handson1Screen()
                2 -> Handson2Screen()
                3 -> Handson3Screen()
            }
        }
    }
}
