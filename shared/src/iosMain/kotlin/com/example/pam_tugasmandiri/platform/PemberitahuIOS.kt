package com.example.pam_tugasmandiri.platform

import platform.Foundation.NSUUID
import platform.UserNotifications.UNAuthorizationOptionAlert
import platform.UserNotifications.UNAuthorizationOptionSound
import platform.UserNotifications.UNMutableNotificationContent
import platform.UserNotifications.UNNotificationRequest
import platform.UserNotifications.UNNotificationSound
import platform.UserNotifications.UNUserNotificationCenter

class PemberitahuIOS : Pemberitahu {
    override fun tampilkan(judul: String, isi: String) {
        val center = UNUserNotificationCenter.currentNotificationCenter()
        center.requestAuthorizationWithOptions(
            UNAuthorizationOptionAlert or UNAuthorizationOptionSound
        ) { diizinkan, _ ->
            if (!diizinkan) return@requestAuthorizationWithOptions

            val konten = UNMutableNotificationContent().apply {
                setTitle(judul)
                setBody(isi)
                setSound(UNNotificationSound.defaultSound)
            }
            val permintaan = UNNotificationRequest.requestWithIdentifier(
                NSUUID().UUIDString,
                konten,
                null
            )
            center.addNotificationRequest(permintaan, null)
        }
    }
}
