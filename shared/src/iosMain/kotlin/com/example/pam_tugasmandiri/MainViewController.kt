package com.example.pam_tugasmandiri

import androidx.compose.ui.window.ComposeUIViewController
import com.example.pam_tugasmandiri.db.AppDatabase
import com.example.pam_tugasmandiri.db.DriverFactory

fun MainViewController() = run {
    val database = AppDatabase(DriverFactory().createDriver())
    ComposeUIViewController { App(database) }
}
