# Hasil Uji Navigation di Android

- Perangkat: emulator Android 17 (`emulator-5554`)
- Build: `:androidApp:assembleDebug`
- Alur: Daftar Laporan → Buka contoh Detail 7 → tombol Kembali sistem
- Hasil: layar menampilkan `Detail laporan 7`; tombol Kembali sistem mengembalikan aplikasi ke Daftar Laporan.
- Catatan: belum ada laporan ber-ID 7 di penyimpanan, sehingga layar detail menampilkan pesan bahwa laporan tersebut belum tersimpan. Pengujian ini memverifikasi argumen rute dan back stack.

Bukti layar:

- [Daftar Laporan](../screenshots/navigation-android.png)
- [Detail laporan 7](../screenshots/navigation-detail-7.png)
- [Kembali ke Daftar Laporan](../screenshots/navigation-back-daftar.png)
