# Validasi offline-first

Diuji pada emulator Android Studio `Medium Phone API 37.0`.

1. Buka aplikasi saat online agar daftar tersimpan di database lokal.
2. Aktifkan mode pesawat, paksa berhenti aplikasi, lalu buka kembali.
3. Daftar lokal tetap tampil dan layar menampilkan `Offline. Menampilkan data terakhir.`.

Bukti: [daftar laporan saat offline](../screenshots/demo-offline-first.png).

Tes otomatis mencakup refresh ke database, pembacaan melalui Flow, dan cache yang tetap utuh saat refresh gagal. JSONPlaceholder tetap dipakai sebagai data contoh dari tugas sebelumnya, bukan sebagai sumber laporan kampus sungguhan.

Mode pesawat dinonaktifkan kembali setelah pengujian.

Jalankan validasi dengan:

```sh
./gradlew :shared:generateCommonMainAppDatabaseInterface :shared:testAndroidHostTest :androidApp:assembleDebug
```
