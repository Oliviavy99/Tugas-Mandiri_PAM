# Eksperimen Menu Bawah dan Back Stack

## Nomor 2 — `navigate()` biasa

Urutan uji di emulator Android 17: mulai dari Beranda, pilih Asisten, lalu Profil. Setiap tab memakai `navController.navigate(rute)` tanpa opsi back-stack.

Hasil menekan Kembali sistem:

1. Kembali pertama: Profil → Asisten.
2. Kembali kedua: Asisten → Beranda.
3. Kembali ketiga: aplikasi keluar ke launcher.

Jadi, perlu **2 kali Kembali untuk kembali ke Beranda** (atau **3 kali sampai aplikasi keluar**).

Screenshot menu bawah saat di Beranda: [bottom-nav-test.png](../screenshots/bottom-nav-test.png)
