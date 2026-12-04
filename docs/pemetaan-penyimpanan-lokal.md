# Pemetaan Penyimpanan Lokal LaporKampus

Mengacu pada materi di screenshot, pilih tempat penyimpanan berdasarkan bentuk dan cara penggunaan datanya: preferensi untuk nilai kecil, database untuk data terstruktur yang perlu dicari atau diubah, dan berkas untuk konten besar seperti foto.

| Data | Tempat | Alasan |
|---|---|---|
| Tema gelap/terang | Preferensi | Satu nilai kecil yang dibaca saat aplikasi dibuka dan jarang berubah. |
| Gedung favorit | Preferensi | Nilai pilihan sederhana; tidak membutuhkan daftar atau query kompleks. |
| Daftar laporan | Database | Banyak baris terstruktur yang perlu ditampilkan, dicari, diurutkan, dan diperbarui. |
| Draf form laporan | Database | Terdiri dari beberapa kolom dan perlu dipulihkan setelah aplikasi ditutup atau perangkat offline. |
| Foto bukti laporan | Berkas | Data biner berukuran besar; simpan berkasnya di penyimpanan lokal dan simpan path/URI serta relasi laporan di database. |

Preferensi cocok untuk nilai konfigurasi kecil, bukan untuk daftar laporan. Database menyimpan metadata dan relasi, sedangkan foto tetap berada sebagai berkas agar database tidak menampung blob besar.
