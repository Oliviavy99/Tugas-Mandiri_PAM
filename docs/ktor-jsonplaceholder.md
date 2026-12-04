# Ktor dan DTO Laporan

API latihan yang digunakan adalah JSONPlaceholder `https://jsonplaceholder.typicode.com/posts`.

| Method | Endpoint | Fungsi |
|---|---|---|
| GET | `/posts` | Mengambil seluruh post |
| GET | `/posts/{id}` | Mengambil satu post |
| POST | `/posts` | Mengirim post baru |

`LaporanDto` mengikuti JSON API (`userId`, `id`, `title`, `body`). `keLaporan()` memetakan `title` ke `judul` dan `body` ke `deskripsi`. API ini tidak menyediakan lokasi, foto, atau status laporan, sehingga nilai tersebut memakai default domain. `pesanUntuk()` membentuk DTO POST dari laporan; lokasi disertakan dalam body.

Ktor dipasang di `commonMain`, dengan engine Android di `androidMain` dan Darwin di `iosMain`. Manifest Android memiliki izin INTERNET. `buatClient()` menggunakan `ignoreUnknownKeys = false`.

## Eksperimen strict JSON

Tes `modeStrictMenolakPropertiYangTidakAdaDiDtoEksperimen` menjalankan `Json.decodeFromString` dengan DTO eksperimen yang tidak mendeklarasikan `userId`. Hasil aktual dari `:shared:testAndroidHostTest`:

```text
Encountered an unknown key 'userId' at offset 2 at path: $
Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.
JSON input: {"userId":1,"id":7,"title":"AC mati","body":"Ruang kelas panas"}
```

DTO produksi mencakup semua field JSONPlaceholder yang dipakai, jadi respons `/posts` normal lolos dalam mode strict. POST JSONPlaceholder hanya simulasi dan tidak menyimpan data secara permanen.

## Kode status HTTP 3xx

`artiStatus(301)` menghasilkan `Pengalihan (redirect)`. Tes `status301MenunjukkanPengalihan` memeriksa cabang 3xx.
