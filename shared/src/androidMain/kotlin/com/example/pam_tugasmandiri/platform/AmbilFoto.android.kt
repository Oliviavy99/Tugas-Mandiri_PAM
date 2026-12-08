package com.example.pam_tugasmandiri.platform

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import java.io.ByteArrayOutputStream

@Composable
actual fun rememberAmbilFoto(hasil: (ByteArray?) -> Unit): () -> Unit {
    val activity = LocalContext.current as? ComponentActivity
        ?: return { hasil(null) }
    val hasilTerbaru by rememberUpdatedState(hasil)
    val preferensi = remember(activity) {
        activity.getSharedPreferences("izin_foto", Context.MODE_PRIVATE)
    }
    var dialog by remember { mutableStateOf<DialogIzinKamera?>(null) }

    val kameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        hasilTerbaru(bitmap?.keByteArrayJpeg())
    }

    val izinLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { diizinkan ->
        if (diizinkan) {
            kameraLauncher.launch(null)
        } else {
            hasilTerbaru(null)
            dialog = if (
                preferensi.getInt(KUNCI_JUMLAH_PERMINTAAN, 0) >= 2 &&
                !activity.shouldShowRequestPermissionRationale(Manifest.permission.CAMERA)
            ) {
                DialogIzinKamera.BukaPengaturan
            } else {
                DialogIzinKamera.Ditolak
            }
        }
    }

    when (dialog) {
        DialogIzinKamera.Ditolak -> AlertDialog(
            onDismissRequest = { dialog = null },
            title = { Text("Izin kamera ditolak") },
            text = {
                Text("Izinkan akses kamera untuk mengambil foto bukti. Tekan Ambil foto bukti untuk mencoba lagi.")
            },
            confirmButton = {
                TextButton(onClick = { dialog = null }) { Text("Mengerti") }
            }
        )

        DialogIzinKamera.BukaPengaturan -> AlertDialog(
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

        null -> Unit
    }

    return {
        when {
            activity.checkSelfPermission(Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED -> kameraLauncher.launch(null)

            preferensi.getInt(KUNCI_JUMLAH_PERMINTAAN, 0) >= 2 &&
                !activity.shouldShowRequestPermissionRationale(Manifest.permission.CAMERA) -> {
                dialog = DialogIzinKamera.BukaPengaturan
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
}

private fun Bitmap.keByteArrayJpeg(): ByteArray = ByteArrayOutputStream().use { output ->
    compress(Bitmap.CompressFormat.JPEG, 85, output)
    output.toByteArray()
}

private enum class DialogIzinKamera {
    Ditolak,
    BukaPengaturan
}

private const val KUNCI_JUMLAH_PERMINTAAN = "jumlah_permintaan_kamera"
