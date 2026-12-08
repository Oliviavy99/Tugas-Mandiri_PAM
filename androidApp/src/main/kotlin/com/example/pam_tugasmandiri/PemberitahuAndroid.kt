package com.example.pam_tugasmandiri

import android.Manifest
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.ComponentActivity
import com.example.pam_tugasmandiri.platform.Pemberitahu

class PemberitahuAndroid(
    private val activity: ComponentActivity,
    private val mintaIzin: (String) -> Unit
) : Pemberitahu {
    private var notifikasiMenungguIzin: Pair<String, String>? = null

    init {
        siapkanChannel()
    }

    override fun tampilkan(judul: String, isi: String) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            activity.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) !=
            PackageManager.PERMISSION_GRANTED
        ) {
            notifikasiMenungguIzin = judul to isi
            mintaIzin(Manifest.permission.POST_NOTIFICATIONS)
            return
        }

        tampilkanSekarang(judul, isi)
    }

    fun hasilPermintaanIzin(diizinkan: Boolean) {
        val notifikasi = notifikasiMenungguIzin
        notifikasiMenungguIzin = null
        if (diizinkan && notifikasi != null) {
            tampilkanSekarang(notifikasi.first, notifikasi.second)
        }
    }

    private fun siapkanChannel() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val manager = activity.getSystemService(NotificationManager::class.java) ?: return
        manager.createNotificationChannel(
            NotificationChannel(
                CHANNEL_ID,
                "Status laporan",
                NotificationManager.IMPORTANCE_DEFAULT
            )
        )
    }

    @Suppress("DEPRECATION")
    private fun tampilkanSekarang(judul: String, isi: String) {
        val manager = activity.getSystemService(NotificationManager::class.java) ?: return
        if (!manager.areNotificationsEnabled()) return

        val builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Notification.Builder(activity, CHANNEL_ID)
        } else {
            Notification.Builder(activity)
        }
        manager.notify(
            nextNotificationId++,
            builder
                .setContentTitle(judul)
                .setContentText(isi)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setAutoCancel(true)
                .build()
        )
    }

    private companion object {
        const val CHANNEL_ID = "status_laporan"

        var nextNotificationId = 1
    }
}
