package com.itera.pam.p9.ui

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner

fun bukaPengaturan(context: Context) {
    val intent = Intent(
        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
        Uri.fromParts("package", context.packageName, null)
    )
    context.startActivity(intent)
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

@Composable
fun TombolFoto(onFoto: (Bitmap?) -> Unit) {
    val context = LocalContext.current
    val activity = remember(context) { context.findActivity() }
    val lifecycleOwner = LocalLifecycleOwner.current

    var izinDiberikan by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED
        )
    }
    var ditolak by remember { mutableStateOf(false) }
    var ditolakPermanen by remember { mutableStateOf(false) }

    // Perbarui status izin otomatis ketika pengguna kembali dari Pengaturan
    DisposableEffect(lifecycleOwner, context) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                val granted = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.CAMERA
                ) == PackageManager.PERMISSION_GRANTED
                izinDiberikan = granted
                if (granted) {
                    ditolak = false
                    ditolakPermanen = false
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    val kamera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        onFoto(bitmap)
    }

    val izin = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { boleh ->
        izinDiberikan = boleh
        ditolak = !boleh
        if (boleh) {
            ditolakPermanen = false
            kamera.launch(null)
        } else {
            val bisaTampilRationale = activity != null &&
                ActivityCompat.shouldShowRequestPermissionRationale(
                    activity,
                    Manifest.permission.CAMERA
                )
            ditolakPermanen = !bisaTampilRationale
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = { izin.launch(Manifest.permission.CAMERA) }) {
            Text("Ambil foto bukti")
        }

        if (ditolak) {
            Text(
                text = if (ditolakPermanen) {
                    "Izin kamera dimatikan permanen. Laporan tetap bisa dikirim tanpa foto, " +
                        "atau aktifkan izin kamera melalui Pengaturan."
                } else {
                    "Izin kamera ditolak. Foto membantu petugas melihat kondisi bukti secara jelas, " +
                        "tetapi tanpa foto laporan tetap terkirim."
                },
                color = MaterialTheme.colorScheme.error
            )

            if (ditolakPermanen) {
                OutlinedButton(onClick = { bukaPengaturan(context) }) {
                    Text("Buka Pengaturan")
                }
            }
        } else if (izinDiberikan) {
            Text(
                text = "Izin kamera sudah aktif. Tekan tombol di atas untuk mengambil foto.",
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun TombolFotoDemoAndroid() {
    var fotoBitmap by remember { mutableStateOf<Bitmap?>(null) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Bagian 3: TombolFoto & Izin Kamera (Android)",
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            "Uji 3 jalur izin: (1) Diizinkan, (2) Ditolak sekali, (3) Ditolak dua kali " +
                "hingga muncul tombol Buka Pengaturan."
        )

        TombolFoto(onFoto = { bitmap ->
            if (bitmap != null) {
                fotoBitmap = bitmap
            }
        })

        fotoBitmap?.let { bmp ->
            Text("Foto bukti berhasil diambil (${bmp.width} x ${bmp.height} px):")
            Image(
                bitmap = bmp.asImageBitmap(),
                contentDescription = "Preview foto bukti",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                contentScale = ContentScale.Fit
            )
        }
    }
}
