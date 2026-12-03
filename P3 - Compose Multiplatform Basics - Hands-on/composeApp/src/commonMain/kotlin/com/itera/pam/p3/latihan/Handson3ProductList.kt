
package com.itera.pam.p3.latihan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// Data class produk
data class Produk(
    val nama: String,
    val harga: String,
    val warna: Color
)

// Daftar produk contoh
val daftarProdukContoh = listOf(
    Produk("Produk 1", "Rp 100.000", Color(0xFF009688)),
    Produk("Produk 2", "Rp 250.000", Color(0xFF9C27B0)),
    Produk("Produk 3", "Rp 75.000", Color(0xFF4CAF50)),
)

// Komponen untuk satu produk
@Composable
fun ProdukItem(produk: Produk) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Kotak warna pengganti gambar
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(
                        color = produk.warna,
                        shape = RoundedCornerShape(8.dp)
                    )
            )

            // Informasi produk
            Column(
                modifier = Modifier.padding(start = 12.dp)
            ) {
                Text(
                    text = produk.nama,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = produk.harga,
                    color = Color.Gray
                )
            }
        }
    }
}

// Menampilkan seluruh daftar produk
@Composable
fun Handson3Screen() {
    Column {
        daftarProdukContoh.forEach { produk ->
            ProdukItem(produk)
        }
    }
}
