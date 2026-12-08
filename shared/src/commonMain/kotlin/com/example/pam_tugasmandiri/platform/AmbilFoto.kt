package com.example.pam_tugasmandiri.platform

import androidx.compose.runtime.Composable

@Composable
expect fun rememberAmbilFoto(hasil: (ByteArray?) -> Unit): () -> Unit
