package com.example.pam_tugasmandiri

import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.remember
import com.example.pam_tugasmandiri.db.AppDatabase
import com.example.pam_tugasmandiri.db.DriverFactory
import com.example.pam_tugasmandiri.platform.PemberitahuPalsu

class MainActivity : ComponentActivity() {
    private lateinit var pemberitahu: PemberitahuAndroid

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        val database = AppDatabase(DriverFactory(applicationContext).createDriver())
        val permissionLauncher = registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { diizinkan -> pemberitahu.hasilPermintaanIzin(diizinkan) }
        pemberitahu = PemberitahuAndroid(this) { izin -> permissionLauncher.launch(izin) }
        setContent {
            App(database, pemberitahu) {
                TombolFoto(this@MainActivity)
            }
        }
    }

}

@Preview
@Composable
fun AppAndroidPreview() {
    val context = LocalContext.current
    val database = remember {
        AppDatabase(DriverFactory(context).createDriver())
    }
    App(database, PemberitahuPalsu())
}
