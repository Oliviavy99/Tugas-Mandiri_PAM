# Hasil Generate SQLDelight

Task `:shared:generateCommonMainAppDatabaseInterface` berhasil dijalankan. Berkas hasil generate berada di `shared/build/generated/sqldelight/` dan tidak perlu dimasukkan ke Git.

Untuk tabel `LaporanEntity`, SQLDelight menghasilkan properti:

| Kolom SQL | Tipe Kotlin |
|---|---|
| `id INTEGER` | `Long` |
| `judul TEXT NOT NULL` | `String` |
| `lokasi TEXT NOT NULL` | `String` |
| `status TEXT NOT NULL` | `String` |
| `petugas TEXT` | `String?` |

Query menghasilkan API berikut:

- `semua(): Query<LaporanEntity>`
- `byId(id: Long): Query<LaporanEntity>`; gunakan `executeAsOneOrNull()` jika baris mungkin tidak ditemukan.
- `simpan(id: Long?, judul: String, lokasi: String, status: String, petugas: String?)`; ID nullable pada parameter insert memungkinkan SQLite membuat row ID jika nilainya `null`.
- `hapusSemua()` untuk menghapus semua baris.
