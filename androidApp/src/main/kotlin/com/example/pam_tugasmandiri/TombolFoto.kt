package com.example.pam_tugasmandiri

import android.Manifest

import android.content.pm.PackageManager


import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun TombolFoto(activity: ComponentActivity) {
    var dialog by remember { mutableStateOf<DialogFoto?>(null) }

    val kameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { foto ->
        if (foto != null) dialog = DialogFoto.FotoDiambil
    }

    val izinLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { diizinkan ->
        if (diizinkan) {
            kameraLauncher.launch(null)
        } else {
            dialog = DialogFoto.IzinDitolak
        }
    }

    Button(
        onClick = {
            when {
                activity.checkSelfPermission(Manifest.permission.CAMERA) ==
                    PackageManager.PERMISSION_GRANTED -> kameraLauncher.launch(null)

                else -> izinLauncher.launch(Manifest.permission.CAMERA)
            }
        }
    ) {
        Text("Ambil foto bukti")
    }

    when (dialog) {
        DialogFoto.IzinDitolak -> AlertDialog(
            onDismissRequest = { dialog = null },
            title = { Text("Izin kamera ditolak") },
            text = {
                Text("Izinkan akses kamera untuk mengambil foto bukti. Tekan Ambil foto bukti untuk mencoba lagi.")
            },
            confirmButton = {
                TextButton(onClick = { dialog = null }) { Text("Mengerti") }
            }
        )


        DialogFoto.FotoDiambil -> AlertDialog(
            onDismissRequest = { dialog = null },
            title = { Text("Foto bukti diambil") },
            text = { Text("Foto berhasil diambil dari kamera.") },
            confirmButton = {
                TextButton(onClick = { dialog = null }) { Text("Selesai") }
            }
        )

        null -> Unit
    }
}

private enum class DialogFoto {
    IzinDitolak,
    FotoDiambil
}
