
package com.example.pam_tugasmandiri

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.background
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import kotlin.time.TimeSource

import com.example.pam_tugasmandiri.model.StatusLaporan
import com.example.pam_tugasmandiri.model.Laporan
import com.example.pam_tugasmandiri.model.label
import com.example.pam_tugasmandiri.model.SumberLaporanPalsu
import com.example.pam_tugasmandiri.ui.SapaanPelapor
import com.example.pam_tugasmandiri.ui.TombolAksi
import com.example.pam_tugasmandiri.ui.LayarDaftar
import com.example.pam_tugasmandiri.ui.BarisLokasi
import com.example.pam_tugasmandiri.ui.FotoLaporan
import com.example.pam_tugasmandiri.ui.LabelStatus
import com.example.pam_tugasmandiri.ui.KartuLaporan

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

fun pantauStatus(): Flow<StatusLaporan> = flow {
    emit(StatusLaporan.Baru)
    delay(500)
    emit(StatusLaporan.Diproses("Petugas 1"))
    delay(500)
    emit(StatusLaporan.Selesai("Laporan selesai"))
}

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
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Bagian 1: Composable
            SapaanPelapor(nama = "Olivia")
            Spacer(modifier = Modifier.height(16.dp))

            TombolAksi()
            Spacer(modifier = Modifier.height(24.dp))

            // Bagian 2 Nomor 1
            LayarDaftar()
            Spacer(modifier = Modifier.height(16.dp))

            // Bagian 2 Nomor 2
            BarisLokasi()
            Spacer(modifier = Modifier.height(24.dp))

            // Bagian 2 Nomor 3
            Text("Contoh Box")

            Box(
                modifier = Modifier
                    .width(280.dp)
                    .height(160.dp)
            ) {
                LabelStatus(
                    status = "Baru",
                    modifier = Modifier.align(Alignment.TopEnd)
                )

                FotoLaporan()
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Bagian 2 Nomor 4
            Text(
                text = "Contoh Padding",
                modifier = Modifier
                    .padding(16.dp)
                    .background(Color.Yellow)
                    .padding(8.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Bagian 3 Nomor 1 dan 2
            Text("Contoh Kartu Laporan")

            val daftarContoh = listOf(
                Laporan(
                    id = 1,
                    judul = "Jalan rusak",
                    lokasi = "Bandar Lampung",
                    fotoUrl = null,
                    status = StatusLaporan.Baru
                ),
                Laporan(
                    id = 2,
                    judul = "Lampu jalan mati",
                    lokasi = "Lampung Selatan",
                    fotoUrl = null,
                    status = StatusLaporan.Selesai("Sudah diperbaiki")
                ),
                Laporan(
                    id = 3,
                    judul = "Saluran air tersumbat",
                    lokasi = "Metro",
                    fotoUrl = null,
                    status = StatusLaporan.Diproses("Petugas 1")
                ),
                Laporan(
                    id = 4,
                    judul = "Sampah menumpuk",
                    lokasi = "Bandar Lampung",
                    fotoUrl = null,
                    status = StatusLaporan.Baru
                )
            )

            // Nomor 1: Menampilkan semua laporan
            daftarContoh.forEach { laporan ->
                KartuLaporan(
                    laporan = laporan,
                    modifier = Modifier.padding(vertical = 6.dp),
                    onKlik = {
                        hasil = "Kamu memilih: ${laporan.judul}"
                    }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Nomor 2: Filter laporan yang belum selesai
            Text("Laporan Belum Selesai")

            val laporanBelumSelesai = daftarContoh
                .filter {
                    it.status !is StatusLaporan.Selesai
                }
                .sortedByDescending {
                    it.id
                }

            laporanBelumSelesai.forEach { laporan ->
                KartuLaporan(
                    laporan = laporan,
                    modifier = Modifier.padding(vertical = 6.dp),
                    onKlik = {
                        hasil = "Kamu memilih: ${laporan.judul}"
                    }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Coroutines dan Flow
            Text("Coroutines Dasar")
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    scope.launch {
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

                        val hasilFilterMap = pantauStatus()
                            .map { it.label() }
                            .filter { it.contains("Ditangani") }

                        var keluaranFilterMap = ""

                        hasilFilterMap.collect { status ->
                            keluaranFilterMap += status + "\n"
                        }

                        var keluaranPantau = ""

                        SumberLaporanPalsu.pantau().collect { laporan ->
                            keluaranPantau += laporan.status.label() + "\n"
                        }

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
