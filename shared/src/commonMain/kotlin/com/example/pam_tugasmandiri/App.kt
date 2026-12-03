
package com.example.pam_tugasmandiri

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.*
import kotlin.time.TimeSource

suspend fun fetchUserProfile(userId: String): String {
    delay(1000)
    return "User: John Doe"
}

suspend fun fetchUserPosts(userId: String): List<String> {
    delay(1500)
    return listOf("Post 1", "Post 2", "Post 3")
}

suspend fun muatDetail(): String {
    return withContext(Dispatchers.IO) {
        delay(1000)
        "Detail laporan berhasil dimuat"
    }
}

@Composable
fun App() {
    var hasil by remember { mutableStateOf("Tekan tombol untuk mulai") }
    val scope = rememberCoroutineScope()

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Coroutines Dasar")
            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {
                scope.launch {
                    val parallelTime = kotlin.time.TimeSource.Monotonic.markNow()

                    val profile = async { fetchUserProfile("1") }
                    val posts = async { fetchUserPosts("1") }

                    val hasilProfile = profile.await()
                    val hasilPosts = posts.await()

                    val waktuParalel = parallelTime.elapsedNow().inWholeMilliseconds

                    val sequentialTime = kotlin.time.TimeSource.Monotonic.markNow()

                    val profile2 = fetchUserProfile("1")
                    val posts2 = fetchUserPosts("1")

                    val waktuBerurutan = sequentialTime.elapsedNow().inWholeMilliseconds

                    hasil = """
            HASIL PARALEL
            $hasilProfile
            $hasilPosts
            Waktu: ${waktuParalel}ms

            HASIL BERURUTAN
            $profile2
            $posts2
            Waktu: ${waktuBerurutan}ms
        """.trimIndent()
                }
            }) {
                Text("Jalankan")
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(hasil)
        }
    }
}
