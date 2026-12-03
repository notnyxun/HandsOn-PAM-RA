package com.itera.pam.p4.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

/**
 * Komponen input stateless (State Hoisting):
 * Tidak menyimpan state sendiri; menerima `value` (state turun) dan mengirim
 * perubahan ketikan melalui `onValueChange` (event naik).
 */
@Composable
fun KolomTeks(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    singleLine: Boolean = true,
    minLines: Int = 1,
    pesanGalat: String? = null,
    onValueChange: (String) -> Unit,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = singleLine,
        minLines = minLines,
        isError = pesanGalat != null,
        supportingText = pesanGalat?.let { galat -> { Text(galat) } },
        modifier = modifier.fillMaxWidth(),
    )
}

/**
 * Contoh sengaja salah (Bagian 2 #3): komponen STATEFUL yang menyimpan teksnya sendiri.
 * Akibatnya, parent tidak dapat membaca nilainya untuk pratinjau maupun mengosongkannya dari luar.
 */
@Composable
fun KolomTeksStatefulSalah(
    label: String,
    modifier: Modifier = Modifier,
) {
    var teksInternal by remember { mutableStateOf("") }

    OutlinedTextField(
        value = teksInternal,
        onValueChange = { teksInternal = it },
        label = { Text(label) },
        singleLine = true,
        modifier = modifier.fillMaxWidth(),
    )
}
