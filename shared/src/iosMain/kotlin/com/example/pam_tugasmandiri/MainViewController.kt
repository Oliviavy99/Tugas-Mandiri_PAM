package com.example.pam_tugasmandiri

import androidx.compose.ui.window.ComposeUIViewController
import com.example.pam_tugasmandiri.db.AppDatabase
import com.example.pam_tugasmandiri.db.DriverFactory
import com.example.pam_tugasmandiri.platform.PemberitahuIOS

fun MainViewController() = run {
    val database = AppDatabase(DriverFactory().createDriver())
    val pemberitahu = PemberitahuIOS()
    ComposeUIViewController { App(database, pemberitahu) }
}
