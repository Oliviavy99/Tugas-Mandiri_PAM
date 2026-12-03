package com.example.pam_tugasmandiri

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
