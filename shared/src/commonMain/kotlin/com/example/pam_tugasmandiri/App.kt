package com.example.pam_tugasmandiri

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.toRoute
import com.example.pam_tugasmandiri.db.AppDatabase
import com.example.pam_tugasmandiri.db.DrafLaporanRepository
import com.example.pam_tugasmandiri.db.LaporanRepository
import com.example.pam_tugasmandiri.platform.Pemberitahu
import com.example.pam_tugasmandiri.model.SumberLaporanPalsu
import com.example.pam_tugasmandiri.model.StatusLaporan
import com.example.pam_tugasmandiri.ui.FormLaporanScreen
import com.example.pam_tugasmandiri.ui.LayarDaftar
import com.example.pam_tugasmandiri.ui.LayarDetail
import com.example.pam_tugasmandiri.ui.LayarRuteSederhana
import com.example.pam_tugasmandiri.ui.SapaanPelapor
import com.example.pam_tugasmandiri.network.SumberLaporanJaringan
import com.example.pam_tugasmandiri.network.SumberLaporanOffline
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext

suspend fun fetchUserProfile(userId: String): String {
    delay(1000)
    return "User: John Doe"
}

suspend fun fetchUserPosts(userId: String): List<String> {
    delay(1500)
    return listOf("Post 1", "Post 2", "Post 3")
}

suspend fun muatDetail(): String = withContext(Dispatchers.IO) {
    delay(1000)
    "Detail laporan berhasil dimuat"
}

fun pantauStatus(): Flow<StatusLaporan> = flow {
    emit(StatusLaporan.Baru)
    delay(500)
    emit(StatusLaporan.Diproses("Petugas 1"))
    delay(500)
    emit(StatusLaporan.Selesai("Laporan selesai"))
}

fun ulangi(jumlah: Int, aksi: (Int) -> Unit) {
    for (i in 1..jumlah) {
        aksi(i)
    }
}

@Composable
fun tesSapaan() {
    SapaanPelapor(nama = "Olivia")
}

fun pindahTab(nav: NavController, route: Any) {
    nav.navigate(route) {
        popUpTo(nav.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
fun App(
    database: AppDatabase,
    pemberitahu: Pemberitahu,
    tombolFoto: @Composable () -> Unit = {}
) {
    val navController = rememberNavController()
    val sumberJaringan = remember { SumberLaporanJaringan() }
    val sumberOffline = remember(database, sumberJaringan) {
        SumberLaporanOffline(LaporanRepository(database), sumberJaringan)
    }
    val repositoryDraf = remember(database) { DrafLaporanRepository(database) }

    val backStackEntry by navController.currentBackStackEntryAsState()
    var tampilkanContohLama by remember { mutableStateOf(false) }

    MaterialTheme {
        if (tampilkanContohLama) {
            Column(modifier = Modifier.fillMaxSize()) {
                Button(
                    onClick = { tampilkanContohLama = false },
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text("Kembali ke navigasi")
                }
                Box(modifier = Modifier.weight(1f)) {
                    LayarContohTugasLama()
                }
            }
        } else {
            Scaffold(
                bottomBar = {
                    NavigationBar {
                        NavigationBarItem(
                            selected = backStackEntry?.destination?.route == RuteBeranda::class.qualifiedName,
                            onClick = { pindahTab(navController, RuteBeranda) },
                            icon = {},
                            label = { Text("Beranda") }
                        )
                        NavigationBarItem(
                            selected = backStackEntry?.destination?.route == RuteAsisten::class.qualifiedName,
                            onClick = { pindahTab(navController, RuteAsisten) },
                            icon = {},
                            label = { Text("Asisten") }
                        )
                        NavigationBarItem(
                            selected = backStackEntry?.destination?.route == RuteProfil::class.qualifiedName,
                            onClick = { pindahTab(navController, RuteProfil) },
                            icon = {},
                            label = { Text("Profil") }
                        )
                    }
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = RuteBeranda,
                    modifier = Modifier.padding(innerPadding)
                ) {
                    composable<RuteBeranda> {
                        LayarDaftar(
                            onBukaDetail = { id -> navController.navigate(RuteDetail(id)) },
                            onBukaForm = { navController.navigate(RuteForm) },
                            onBukaAsisten = { navController.navigate(RuteAsisten) },
                            onBukaProfil = { navController.navigate(RuteProfil) },
                            sumberOffline = sumberOffline
                        )
                    }

                    composable<RuteForm> {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(rememberScrollState())
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Button(onClick = { navController.popBackStack() }) {
                                Text("Kembali")
                            }
                            FormLaporanScreen(
                                selesai = { navController.popBackStack() },
                                sumber = sumberJaringan,
                                repositoryDraf = repositoryDraf,
                                pemberitahu = pemberitahu
                            )
                        }
                    }

                    composable<RuteDetail> { entry ->
                        val route = entry.toRoute<RuteDetail>()
                        LayarDetail(
                            id = route.id,
                            onKembali = { navController.popBackStack() }
                        )
                    }

                    composable<RuteAsisten> {
                        LayarRuteSederhana(
                            judul = "Asisten",
                            onKembali = { navController.popBackStack() }
                        )
                    }

                    composable<RuteProfil> {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text("Profil", style = MaterialTheme.typography.titleLarge)
                            Button(onClick = { navController.popBackStack() }) {
                                Text("Kembali")
                            }
                            OutlinedButton(onClick = { tampilkanContohLama = true }) {
                                Text("Buka contoh tugas sebelumnya")
                            }
                            tombolFoto()
                        }
                    }
                }
            }
        }
    }
}
