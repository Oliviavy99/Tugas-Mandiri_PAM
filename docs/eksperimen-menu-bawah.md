# Eksperimen Menu Bawah dan Back Stack

## Nomor 2 — `navigate()` biasa

Urutan uji di emulator Android 17: mulai dari Beranda, pilih Asisten, lalu Profil. Setiap tab memakai `navController.navigate(rute)` tanpa opsi back-stack.

Hasil menekan Kembali sistem:

1. Kembali pertama: Profil → Asisten.
2. Kembali kedua: Asisten → Beranda.
3. Kembali ketiga: aplikasi keluar ke launcher.

Jadi, perlu **2 kali Kembali untuk kembali ke Beranda** (atau **3 kali sampai aplikasi keluar**).

Screenshot menu bawah saat di Beranda: [bottom-nav-test.png](../screenshots/bottom-nav-test.png)

## Nomor 3 — helper `pindahTab`

Helper memakai `popUpTo(findStartDestination()) { saveState = true }`, `launchSingleTop = true`, dan `restoreState = true`. Dengan urutan uji yang sama (Beranda → Asisten → Profil):

1. Kembali pertama: Profil → Beranda.
2. Kembali kedua: aplikasi keluar ke launcher.

Perbandingan: `navigate()` biasa perlu **2 kali Kembali untuk kembali ke Beranda** (3 kali untuk keluar); `pindahTab` perlu **1 kali untuk kembali ke Beranda** (2 kali untuk keluar).

Bukti uji `pindahTab`: [Profil](../screenshots/bottom-nav-pindah-profil.png) → [Beranda setelah Kembali](../screenshots/bottom-nav-pindah-back.png).

## Nomor 4 — tanpa `restoreState = true`

Untuk menguji isi tab yang dipulihkan, buka Detail laporan 1 dari Beranda, pindah ke Asisten, lalu pilih Beranda lagi.

- Dengan `restoreState = true`, Beranda dibuka kembali pada Detail laporan 1.
- Setelah opsi itu dihapus sementara, Beranda dibuka pada Daftar Laporan; Detail laporan 1 tidak dipulihkan.

`restoreState = true` sudah dikembalikan pada implementasi akhir.

Bukti: [Detail dipulihkan](../screenshots/tab-restore-enabled.png) dan [Daftar setelah opsi dihapus](../screenshots/tab-restore-disabled.png).
