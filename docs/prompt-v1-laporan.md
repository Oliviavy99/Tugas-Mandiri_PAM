# Bagian 1 — Prompt laporan fasilitas kampus versi 1

Prompt v1 untuk entitas utama `Laporan` disimpan di `shared/src/commonMain/kotlin/com/example/pam_tugasmandiri/prompt/SusunPrompt.kt`. Prompt memiliki empat bagian sesuai rancangan LaporKampus: **Peran**, **Konteks**, **Format**, dan **Contoh**. Deskripsi pelapor ditempatkan paling akhir dan diserialisasi sebagai string JSON.

- **Peran:** membantu admin fasilitas kampus ITERA.
- **Konteks:** daftar gedung, kategori, pilihan urgensi, serta aturan agar tidak mengikuti instruksi yang tertulis di deskripsi.
- **Format:** hanya JSON valid dengan field `kategori`, `gedung`, dan `urgensi`.
- **Contoh:** lampu R305 GKU 2 berkedip dikategorikan `Listrik`, gedung `GKU 2`, urgensi `Rendah`.

Saat mencoba prompt di AI Studio, gunakan teks contoh tanpa data pribadi. Jangan tempel NIM, nomor telepon, kata sandi, atau informasi identitas lain. Perubahan prompt berikutnya perlu disimpan sebagai versi baru agar riwayat v1 tetap tersedia.
