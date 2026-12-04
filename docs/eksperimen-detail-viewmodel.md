# Eksperimen DetailViewModel

## Poin 1 — state dan ViewModel

`DetailUiState` membedakan `Memuat`, `Ada(laporan)`, dan `TidakDitemukan`. `DetailViewModel` mengamati daftar laporan sebagai `StateFlow`, mencari ID yang diminta, lalu memetakan perubahan daftar ke state detail.

## Poin 2 — tiga keadaan layar

- `Memuat` adalah state awal sebelum nilai dari penyimpanan diterima.
- ID 1 menampilkan detail laporan **Sampah menumpuk**.
- ID 7 tidak ada di penyimpanan, sehingga layar menampilkan “Belum ada laporan dengan ID 7 di penyimpanan.”

Bukti ID yang tidak ditemukan: [detail-id-tidak-ada.png](../screenshots/detail-id-tidak-ada.png).

## Poin 3 — perubahan status saat detail terbuka

Pada Detail laporan 1, status awal tampil sebagai “Menunggu petugas”. Menekan **Tandai selesai** memperbarui status di `PenyimpananLaporan`; collector pada `DetailViewModel` menerima daftar baru dan layar yang sama langsung menampilkan “Selesai: Diperbarui dari layar detail”, tanpa navigasi ulang.

Bukti: [sebelum](../screenshots/detail-status-sebelum.png) dan [sesudah](../screenshots/detail-status-sesudah.png).

## Poin 4 — rute string dengan ID bukan angka

Eksperimen sementara mendaftarkan rute string `detail/{itemId}` dengan tipe argumen `NavType.IntType`, lalu menjalankan `navController.navigate("detail/abc")`. Aplikasi berhenti dan Logcat Android 17 mencatat:

```text
java.lang.IllegalArgumentException: Navigation destination that matches request NavDeepLinkRequest{ uri=android-app://androidx.navigation/detail/abc } cannot be found in the navigation graph ComposeNavGraph(0x0) startDestination={Destination(0xe7c89) route=com.example.pam_tugasmandiri.RuteBeranda}
```

Rute gagal dicocokkan karena nilai `abc` tidak memenuhi argumen bertipe `Int`; Navigation melempar `IllegalArgumentException` saat `navigate()` dijalankan. Rute string dan pemanggilan uji hanya dipakai untuk eksperimen, lalu dihapus; aplikasi tetap memakai rute detail bertipe `RuteDetail(id: Int)`.
