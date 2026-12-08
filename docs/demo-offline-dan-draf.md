# Demo Mode Pesawat dan Draf Form

Perangkat uji: emulator Android Studio `Medium Phone API 37.0`, proyek `Tugas-Mandiri_PAM`.

## Mode pesawat

1. Aktifkan mode pesawat.
2. Paksa berhenti lalu buka kembali aplikasi.
3. Daftar laporan gagal dimuat dan menampilkan pesan `Gagal memuat laporan: Tidak bisa terhubung. Periksa internet.` serta tombol `Coba lagi`.

Bukti: [daftar gagal dimuat saat offline](../screenshots/demo-daftar-offline.png).

## Draf form yang hilang

1. Buka form laporan dan isi judul, lokasi, serta deskripsi tanpa menekan `Kirim`.
2. Paksa berhenti aplikasi, lalu buka kembali dan masuk lagi ke form.
3. Kolom kembali kosong dan tombol `Kirim` nonaktif. Draf hanya berada di state dalam memori, belum dipulihkan dari penyimpanan lokal.

Bukti: [form kosong setelah aplikasi dibuka ulang](../screenshots/demo-draf-hilang.png).

## Kesimpulan

Demo mengonfirmasi dua masalah awal: daftar bergantung pada jaringan dan draf form hilang setelah proses aplikasi dihentikan. Mode pesawat dimatikan kembali setelah pengujian.
