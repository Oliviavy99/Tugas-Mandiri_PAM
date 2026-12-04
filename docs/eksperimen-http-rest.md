# Eksperimen HTTP dan REST

## Poin 1 — method, endpoint, dan status

Sesi Chrome tidak menyediakan endpoint DevTools remote-debugging, jadi tab Network tidak dapat dibaca dari sesi ini. Tiga request GET berikut diverifikasi langsung dengan `curl` (tanpa mengikuti redirect); catatan ini bukan hasil observasi DevTools:

| Situs | Method | Endpoint | Status |
|---|---|---|---:|
| example.com | GET | `/` | 200 |
| httpbin.org | GET | `/status/301` | 301 |
| jsonplaceholder.typicode.com | GET | `/users/1` | 200 |

## Poin 2 — `curl -i` untuk user yang ada dan tidak ada

Kedua request mengembalikan JSON, tetapi kode status dan isi body berbeda:

| Request | Status | Body |
|---|---:|---|
| `GET /users/1` | 200 OK | Objek user, termasuk `id: 1` dan `name: "Leanne Graham"` |
| `GET /users/999` | 404 Not Found | `{}` |

Hasil ini sesuai: ID 1 ditemukan, sedangkan ID 999 tidak memiliki resource user.

## Poin 3 — rancangan REST untuk entitas `Laporan`

Aplikasi kelompok saat ini memakai penyimpanan lokal (`PenyimpananLaporan`), belum menyediakan server REST. Tabel berikut adalah rancangan endpoint jika data laporan dilayani lewat API:

| Method | Endpoint | Arti |
|---|---|---|
| GET | `/laporan` | Mengambil semua laporan |
| GET | `/laporan/{id}` | Mengambil satu laporan berdasarkan ID; 404 jika tidak ada |
| POST | `/laporan` | Membuat laporan baru dari body, misalnya `judul`, `lokasi`, `fotoUrl`; server menetapkan `id` dan status awal |
| PUT | `/laporan/{id}` | Mengganti data laporan dengan ID tersebut, termasuk status yang diperbarui |
| DELETE | `/laporan/{id}` | Menghapus laporan berdasarkan ID |
