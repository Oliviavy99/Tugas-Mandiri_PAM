# Validasi draf otomatis

Diuji pada emulator Android Studio `Medium Phone API 37.0`.

1. Isi judul, lokasi, dan deskripsi; tunggu debounce penyimpanan otomatis.
2. Paksa berhenti aplikasi, buka kembali, lalu masuk lagi ke form.
3. Isian draft dipulihkan tanpa mengirim laporan.

Bukti: [form setelah draft dipulihkan](../screenshots/demo-draft-restored.png).

Tes host memverifikasi draft dapat disimpan, dibaca kembali, ditimpa sebagai satu draft, dan dihapus. Draft hanya dihapus setelah pengiriman berhasil atau pengguna memilih `Kosongkan`.
