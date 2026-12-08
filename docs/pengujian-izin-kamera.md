# Bagian 3 — Izin kamera dan foto bukti

## Nomor 2 — Uji tiga jalur dan rekaman layar

Jalankan pengujian pada HP Android agar dialog izin dan aplikasi kamera berasal dari perangkat. Buka form laporan, lalu tekan **Ambil foto bukti**.

1. **Diizinkan:** pilih Izinkan, ambil foto di kamera, lalu pastikan form menampilkan ukuran foto terlampir.
2. **Ditolak sekali:** mulai dari data aplikasi yang bersih, tekan tombol foto, pilih Jangan izinkan satu kali, lalu pastikan dialog penolakan tampil dan kamera tidak terbuka.
3. **Ditolak dua kali:** mulai dari data bersih, tekan tombol foto dan tolak; tekan tombol lagi dan tolak permintaan kedua. Pastikan dialog menawarkan **Buka Pengaturan**. Jalur ini bergantung pada keputusan sistem Android untuk menganggap izin ditolak permanen.

Rekam setiap jalur sebagai video terpisah dan simpan di `screenshots/` dengan nama:

- `izin-kamera-diizinkan.mp4`
- `izin-kamera-ditolak-sekali.mp4`
- `izin-kamera-ditolak-dua-kali.mp4`

**Status bukti:** belum direkam. Lingkungan ini tidak menyediakan `adb` (`adb devices` gagal karena perintah tidak ditemukan), sehingga saya tidak dapat memasang aplikasi atau merekam layar perangkat. Jangan anggap jalur kamera sudah diuji secara langsung; build Android berhasil, tetapi pengujian izin perlu dilakukan di HP.

## Nomor 4 — Mengulang dialog izin

Untuk mengulang pengujian dari awal, buka **Setelan Android → Aplikasi → PAM Tugas Mandiri → Penyimpanan → Hapus data**, atau uninstall aplikasi lalu instal ulang. Ini menghapus penghitung permintaan izin yang disimpan aplikasi dan mereset keputusan izin untuk instalasi tersebut. Setelah reset, buka form laporan dan tekan **Ambil foto bukti** untuk memulai jalur uji yang diinginkan.

## Implementasi lintas platform

Kontrak `rememberAmbilFoto` dan state lampiran berada di `commonMain`; Android meminta izin, membuka `TakePicturePreview`, lalu mengubah bitmap menjadi JPEG `ByteArray`. Lampiran saat ini ditampilkan di form, belum dikirim atau disimpan bersama laporan.

Proyek ini tidak mengonfigurasi target atau source set desktop, jadi tidak ada `desktopMain` untuk implementasi `FileDialog`. Target iOS tetap memerlukan `actual`; implementasi saat ini mengembalikan `null` dan belum membuka kamera.
