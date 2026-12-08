package com.example.pam_tugasmandiri.platform

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

@Composable
actual fun rememberAmbilFoto(hasil: (ByteArray?) -> Unit): () -> Unit = remember(hasil) {
    { hasil(null) }
}
