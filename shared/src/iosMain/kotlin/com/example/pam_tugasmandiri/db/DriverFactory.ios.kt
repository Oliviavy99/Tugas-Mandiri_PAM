package com.example.pam_tugasmandiri.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver

actual class DriverFactory {
    actual fun createDriver(): SqlDriver = NativeSqliteDriver(
        schema = AppDatabase.Schema,
        name = "laporkampus.db"
    )
}
