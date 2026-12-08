# Bagian 1 — Prompt laporan fasilitas kampus versi 1

Prompt v1 untuk entitas utama `Laporan` disimpan di `shared/src/commonMain/kotlin/com/example/pam_tugasmandiri/prompt/SusunPrompt.kt`. Prompt terdiri dari Peran, Tugas, Konteks, serta Format Jawaban dan Batasan. Deskripsi laporan disisipkan sebagai string JSON di bagian data agar kutipan dan baris baru tidak berubah menjadi struktur prompt.

Prompt ini ditujukan untuk merangkum laporan fasilitas kampus. Jawaban meminta ringkasan, kategori, tindak lanjut, dan klarifikasi singkat; prompt melarang model mengarang status penanganan atau mengulang informasi pribadi.

Saat mencoba prompt di AI Studio, gunakan teks contoh tanpa data pribadi. Jangan tempel NIM, nomor telepon, kata sandi, atau informasi identitas lain. Perubahan prompt berikutnya perlu disimpan sebagai versi baru agar riwayat v1 tetap tersedia.
