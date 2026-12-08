# Bagian 2 — Interface dan titik masuk platform

## Nomor 1 — Prediksi `gedungTerdekat`

Fungsi memilih entri dengan nilai `(lat - posisi.lat)^2 + (lon - posisi.lon)^2` terkecil. Posisi dari contoh adalah `(1.2, 2.4)`. Sebelum Run, saya menambahkan gedung keempat `GKU 3` pada koordinat `(1.0, 2.0)` dan memprediksi hasil `GKU 3`.

| Gedung | Koordinat | Jarak kuadrat |
|---|---:|---:|
| GKU 1 | `(1.0, 1.0)` | `2.0` |
| GKU 2 | `(3.0, 3.0)` | `3.6` |
| Labtek 1 | `(4.0, 1.0)` | `9.8` |
| GKU 3 | `(1.0, 2.0)` | `0.2` |

Hasil yang diprediksi adalah `GKU 3`, karena nilai jarak kuadratnya paling kecil.

## Nomor 2 — `PemberitahuPalsu`

Interface dan fake ditempatkan di `commonMain`, sehingga tidak bergantung pada Android atau iOS:

```kotlin
interface Pemberitahu {
    fun tampilkan(judul: String, isi: String)
}

class PemberitahuPalsu : Pemberitahu {
    val pesan = mutableListOf<String>()

    override fun tampilkan(judul: String, isi: String) {
        pesan += "$judul: $isi"
    }
}
```

Tes common memastikan setiap pesan direkam dalam urutan pemanggilan.

## Nomor 3 — Interface dan implementasi fitur kelompok

Fitur yang dipakai adalah notifikasi status laporan. `Pemberitahu` menjadi kontrak bersama dan diinjeksi dari titik masuk platform: Android membuat `PemberitahuAndroid` di `MainActivity`, sedangkan iOS membuat `PemberitahuIOS` di `MainViewController`. Fake tetap dapat diinjeksi untuk pengujian.

Notifikasi dipanggil setelah laporan berhasil dikirim. Android membuat channel `status_laporan` sekali saat `PemberitahuAndroid` dibuat pada startup, lalu meminta izin `POST_NOTIFICATIONS` pada Android 13+ saat notifikasi pertama kali diperlukan. iOS meminta otorisasi melalui `UNUserNotificationCenter`. Jika izin ditolak, pengiriman laporan tetap berhasil dan pesan `Laporan terkirim` tetap terlihat pada form; penolakan izin tidak mengubah hasil pengiriman.

Bukti uji Android setelah izin notifikasi ditolak: [status pengiriman tetap terlihat](../screenshots/demo-notifikasi-ditolak.png).

## Nomor 4 — Tabel pola fitur platform

| Pola | Notifikasi status laporan |
|---|---|
| Diminta kapan | Setelah laporan pertama berhasil dikirim, saat konteks kebutuhan notifikasi sudah jelas |
| Kalau ditolak | Jangan tampilkan notifikasi; laporan tetap terkirim dan pesan status tetap terlihat di form |
| Desktop | Cetak `[Notifikasi] $judul: $isi` ke log; proyek ini belum memiliki target desktop |
| Versi palsu | `PemberitahuPalsu` menyimpan `"$judul: $isi"` dalam `mutableListOf<String>()`; common test memverifikasi urutan pesan |