package com.example.pam_tugasmandiri

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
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
    val preferensi = remember(activity) {
        activity.getSharedPreferences("izin_foto", 0)
    }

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
            val jumlahPermintaan = preferensi.getInt(KUNCI_JUMLAH_PERMINTAAN, 0)
            dialog = if (
                jumlahPermintaan >= 2 &&
                !activity.shouldShowRequestPermissionRationale(Manifest.permission.CAMERA)
            ) {
                DialogFoto.BukaPengaturan
            } else {
                DialogFoto.IzinDitolak
            }
        }
    }

    Button(
        onClick = {
            when {
                activity.checkSelfPermission(Manifest.permission.CAMERA) ==
                    PackageManager.PERMISSION_GRANTED -> kameraLauncher.launch(null)

                preferensi.getInt(KUNCI_JUMLAH_PERMINTAAN, 0) >= 2 &&
                    !activity.shouldShowRequestPermissionRationale(Manifest.permission.CAMERA) -> {
                    dialog = DialogFoto.BukaPengaturan
                }

                else -> {
                    val jumlahPermintaan = preferensi.getInt(KUNCI_JUMLAH_PERMINTAAN, 0)
                    preferensi.edit()
                        .putInt(KUNCI_JUMLAH_PERMINTAAN, jumlahPermintaan + 1)
                        .apply()
                    izinLauncher.launch(Manifest.permission.CAMERA)
                }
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

        DialogFoto.BukaPengaturan -> AlertDialog(
            onDismissRequest = { dialog = null },
            title = { Text("Izin kamera diperlukan") },
            text = {
                Text("Izin kamera telah ditolak. Buka pengaturan aplikasi untuk mengaktifkannya.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        dialog = null
                        activity.startActivity(
                            Intent(
                                Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                                Uri.fromParts("package", activity.packageName, null)
                            )
                        )
                    }
                ) {
                    Text("Buka Pengaturan")
                }
            },
            dismissButton = {
                TextButton(onClick = { dialog = null }) { Text("Batal") }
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
    BukaPengaturan,
    FotoDiambil
}

private const val KUNCI_JUMLAH_PERMINTAAN = "jumlah_permintaan_kamera"
