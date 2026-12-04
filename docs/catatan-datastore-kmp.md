# Catatan DataStore untuk Kotlin Multiplatform

Sumber: [Set up DataStore for KMP — Android Developers](https://developer.android.com/kotlin/multiplatform/datastore) (diakses 5 Desember 2026).

## Ringkasan

- DataStore menyimpan data secara asinkron dan transaksional. Untuk KMP, dokumentasi saat ini menyatakan **DataStore Preferences** yang didukung.
- Dukungan KMP tersedia mulai DataStore 1.1.0; `PreferencesFileSerializer` memerlukan 1.2.0 atau lebih baru. Gunakan versi yang cocok dengan dependency dan target proyek.
- Logika bersama dapat berada di `commonMain`. Buat DataStore melalui `DataStoreFactory.create(storage = ...)` dan gunakan satu instance per file.
- Pembuatan `Storage`/lokasi file berbeda di setiap platform karena API filesystem-nya berbeda.

## Pembuatan per platform

| Source set | Cara menyiapkan penyimpanan |
|---|---|
| `commonMain` | Buat helper bersama yang menerima `Storage<Preferences>`, lalu panggil `DataStoreFactory.create(storage = storage)`. Tetapkan satu nama file, misalnya `settings.preferences_pb`. |
| `androidMain` | Gunakan `Context` untuk menentukan file di `context.filesDir`, misalnya melalui `FileStorage` dan `PreferencesFileSerializer`. Teruskan `Context` dari entry point Android; jangan membuat instance baru berulang kali. |
| `iosMain` | Dapatkan lokasi `NSDocumentDirectory` lewat `NSFileManager`, gabungkan dengan nama file, konversi menjadi `Path`, lalu gunakan `OkioStorage` dengan `FileSystem.SYSTEM` dan serializer Preferences. |
| `desktopMain` / JVM | Gunakan `FileStorage` dan `PreferencesFileSerializer`; pilih direktori data aplikasi yang persisten. Hindari direktori temporer jika data harus bertahan setelah restart atau pembersihan sistem. |
| `jsMain` / Web (bila menjadi target) | Gunakan `WebLocalStorage` untuk penyimpanan lintas sesi atau `WebSessionStorage` untuk data sesi, bersama `PreferencesSerializer`. |

## Pola implementasi

1. Tambahkan dependency DataStore core dan Preferences yang sesuai di `commonMain`.
2. Definisikan nama file dan helper pembuatan DataStore di kode bersama.
3. Sediakan pembuatan `Storage` di source set setiap target: `Context`/`filesDir` di Android, direktori dokumen di iOS, path file persisten di Desktop, dan Web Storage di JS.
4. Pastikan setiap platform menggunakan satu instance DataStore untuk file yang sama dalam proses aplikasi.
5. Akses preferensi melalui `data` (`Flow`) untuk membaca dan `edit` untuk memperbarui secara atomik.

Contoh nama file dan detail API di atas mengikuti halaman resmi; sesuaikan import serta artifact dengan versi library dan target yang dipakai proyek.
