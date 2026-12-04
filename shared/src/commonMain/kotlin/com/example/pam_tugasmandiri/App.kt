
package com.example.pam_tugasmandiri

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.background
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.example.pam_tugasmandiri.ui.FormLaporanScreen


// Fungsi untuk mengambil profil pengguna
suspend fun fetchUserProfile(userId: String): String {
    delay(1000)
    return "User: John Doe"
}

// Fungsi untuk mengambil postingan pengguna
suspend fun fetchUserPosts(userId: String): List<String> {
    delay(1500)
    return listOf("Post 1", "Post 2", "Post 3")
}

// Fungsi untuk memuat detail laporan
suspend fun muatDetail(): String {
    return withContext(Dispatchers.IO) {
        delay(1000)
        "Detail laporan berhasil dimuat"
    }
}

// Fungsi untuk memantau perubahan status
fun pantauStatus(): Flow<StatusLaporan> = flow {
    emit(StatusLaporan.Baru)
    delay(500)
    emit(StatusLaporan.Diproses("Petugas 1"))
    delay(500)
    emit(StatusLaporan.Selesai("Laporan selesai"))
}

// Bagian 3 Nomor 4: Fungsi ulangi
fun ulangi(jumlah: Int, aksi: (Int) -> Unit) {
    for (i in 1..jumlah) {
        aksi(i)
    }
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

    // Membuat 200 data laporan
    val daftarContoh = List(200) { index ->
        Laporan(
            id = index + 1,
            judul = "Laporan ${index + 1}",
            lokasi = "Lokasi ${index + 1}",
            fotoUrl = null,
            status = if ((index + 1) % 3 == 0) {
                StatusLaporan.Selesai("Sudah ditangani")
            } else {
                StatusLaporan.Baru
            }
        )
    }

    // Filter laporan yang belum selesai
    val laporanBelumSelesai = daftarContoh
        .filter {
            it.status !is StatusLaporan.Selesai
        }
        .sortedByDescending {
            it.id
        }

    MaterialTheme {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // BAGIAN 1: COMPOSABLE

            SapaanPelapor(nama = "Olivia")

            Spacer(modifier = Modifier.height(16.dp))

            TombolAksi()

            Spacer(modifier = Modifier.height(16.dp))

            FormLaporanScreen()

            Spacer(modifier = Modifier.height(24.dp))


            // BAGIAN 2 NOMOR 1

            LayarDaftar()

            Spacer(modifier = Modifier.height(16.dp))


            // BAGIAN 2 NOMOR 2

            BarisLokasi()

            Spacer(modifier = Modifier.height(24.dp))


            // BAGIAN 2 NOMOR 3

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


            // BAGIAN 2 NOMOR 4

            Text(
                text = "Contoh Padding",
                modifier = Modifier
                    .padding(16.dp)
                    .background(Color.Yellow)
                    .padding(8.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))


            // BAGIAN 3 NOMOR 1: KARTU LAPORAN

            Text("Contoh Kartu Laporan")

            daftarContoh.take(4).forEach { laporan ->

                KartuLaporan(
                    laporan = laporan,
                    modifier = Modifier.padding(vertical = 6.dp),
                    onKlik = {
                        hasil = "Kamu memilih: ${laporan.judul}"
                    }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))


            // BAGIAN 3 NOMOR 2: FILTER DAN SORTING

            Text("Laporan Belum Selesai")

            laporanBelumSelesai.take(3).forEach { laporan ->

                KartuLaporan(
                    laporan = laporan,
                    modifier = Modifier.padding(vertical = 6.dp),
                    onKlik = {
                        hasil = "Kamu memilih: ${laporan.judul}"
                    }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))


            // BAGIAN 3 NOMOR 3: COLUMN DAN FOREACH

            Text("Perbandingan Column + forEach")

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .verticalScroll(rememberScrollState())
            ) {

                daftarContoh.forEach { laporan ->

                    KartuLaporan(
                        laporan = laporan,
                        modifier = Modifier.padding(vertical = 4.dp),
                        onKlik = {
                            hasil = "Kamu memilih: ${laporan.judul}"
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))


            // BAGIAN 3 NOMOR 3: LAZYCOLUMN

            Text("Perbandingan LazyColumn")

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            ) {

                items(daftarContoh) { laporan ->

                    KartuLaporan(
                        laporan = laporan,
                        modifier = Modifier.padding(vertical = 4.dp),
                        onKlik = {
                            hasil = "Kamu memilih: ${laporan.judul}"
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))


            // BAGIAN 3 NOMOR 4: FUNGSI ULANGI

            Text("Contoh Fungsi Ulangi")

            ulangi(5) { angka ->
                println("Perulangan ke-$angka")
            }

            Text("Fungsi ulangi berhasil dijalankan sebanyak 5 kali")

            Spacer(modifier = Modifier.height(24.dp))


            // COROUTINES DAN FLOW

            Text("Coroutines Dasar")

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {

                    scope.launch {

                        // Menjalankan proses secara paralel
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


                        // Menjalankan proses secara berurutan
                        val sequentialTime = TimeSource.Monotonic.markNow()

                        val profile2 = fetchUserProfile("1")
                        val posts2 = fetchUserPosts("1")

                        val waktuBerurutan =
                            sequentialTime.elapsedNow().inWholeMilliseconds


                        // Menggunakan Flow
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


                        // Filter dan Map
                        val hasilFilterMap = pantauStatus()
                            .map { it.label() }
                            .filter { it.contains("Ditangani") }

                        var keluaranFilterMap = ""

                        hasilFilterMap.collect { status ->
                            keluaranFilterMap += status + "\n"
                        }


                        // Memantau laporan
                        var keluaranPantau = ""

                        SumberLaporanPalsu.pantau().collect { laporan ->
                            keluaranPantau += laporan.status.label() + "\n"
                        }


                        // Menampilkan hasil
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
