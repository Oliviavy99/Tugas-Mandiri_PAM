
package com.example.pam_tugasmandiri

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import kotlin.time.TimeSource

import com.example.pam_tugasmandiri.model.StatusLaporan
import com.example.pam_tugasmandiri.model.label
import com.example.pam_tugasmandiri.model.SumberLaporanPalsu
import com.example.pam_tugasmandiri.ui.SapaanPelapor
import com.example.pam_tugasmandiri.ui.TombolAksi

// Mengambil data profil pengguna
suspend fun fetchUserProfile(userId: String): String {
    delay(1000)
    return "User: John Doe"
}

// Mengambil data postingan pengguna
suspend fun fetchUserPosts(userId: String): List<String> {
    delay(1500)
    return listOf("Post 1", "Post 2", "Post 3")
}

// Memuat detail laporan menggunakan Dispatchers.IO
suspend fun muatDetail(): String {
    return withContext(Dispatchers.IO) {
        delay(1000)
        "Detail laporan berhasil dimuat"
    }
}

// Membuat Flow status laporan
fun pantauStatus(): Flow<StatusLaporan> = flow {
    emit(StatusLaporan.Baru)
    delay(500)
    emit(StatusLaporan.Diproses("Petugas 1"))
    delay(500)
    emit(StatusLaporan.Selesai("Laporan selesai"))
}

// Tugas nomor 2: Fungsi Composable
@Composable
fun tesSapaan() {
    SapaanPelapor(nama = "Olivia")
}

@Composable
fun App() {
    var hasil by remember {
        mutableStateOf("Tekan tombol untuk mulai")
    }

    val scope = rememberCoroutineScope()

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // Tugas nomor 1: SapaanPelapor
            SapaanPelapor(nama = "Olivia")

            Spacer(modifier = Modifier.height(16.dp))

            // Tugas nomor 3: TombolAksi
            TombolAksi()

            Spacer(modifier = Modifier.height(16.dp))

            Text("Coroutines Dasar")

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    scope.launch {

                        // PART 2: Perbandingan Paralel dan Berurutan
                        val parallelTime = TimeSource.Monotonic.markNow()

                        val profile = async {
                            fetchUserProfile("1")
                        }

                        val posts = async {
                            fetchUserPosts("1")
                        }

                        val hasilProfile = profile.await()
                        val hasilPosts = posts.await()

                        val waktuParalel =
                            parallelTime.elapsedNow().inWholeMilliseconds

                        val sequentialTime = TimeSource.Monotonic.markNow()

                        val profile2 = fetchUserProfile("1")
                        val posts2 = fetchUserPosts("1")

                        val waktuBerurutan =
                            sequentialTime.elapsedNow().inWholeMilliseconds

                        // PART 3 NOMOR 1: Flow collect dua kali
                        val aliran = pantauStatus()
                        var keluaranFlow = ""

                        val mulaiFlow = TimeSource.Monotonic.markNow()

                        keluaranFlow += "Collect pertama:\n"

                        aliran.collect { status ->
                            keluaranFlow += status.label() + "\n"
                        }

                        keluaranFlow += "\nCollect kedua:\n"

                        aliran.collect { status ->
                            keluaranFlow += status.label() + "\n"
                        }

                        val waktuFlow =
                            mulaiFlow.elapsedNow().inWholeMilliseconds

                        // PART 3 NOMOR 2: Filter dan Map
                        val hasilFilterMap = pantauStatus()
                            .map { it.label() }
                            .filter { it.contains("Ditangani") }

                        var keluaranFilterMap = ""

                        hasilFilterMap.collect { status ->
                            keluaranFilterMap += status + "\n"
                        }

                        // Mengambil data dari SumberLaporanPalsu
                        var keluaranPantau = ""

                        SumberLaporanPalsu.pantau().collect { laporan ->
                            keluaranPantau += laporan.status.label() + "\n"
                        }

                        // Menampilkan seluruh hasil
                        hasil = """
                            HASIL PARALEL
                            $hasilProfile
                            $hasilPosts
                            Waktu: ${waktuParalel}ms

                            HASIL BERURUTAN
                            $profile2
                            $posts2
                            Waktu: ${waktuBerurutan}ms

                            HASIL FLOW
                            $keluaranFlow
                            Waktu dua collect: ${waktuFlow}ms

                            HASIL FILTER DAN MAP
                            $keluaranFilterMap

                            HASIL PANTAU LAPORAN
                            $keluaranPantau
                        """.trimIndent()
                    }
                }
            ) {
                Text("Jalankan")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(hasil)
        }
    }
}
