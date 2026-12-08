# Bagian 1 — Kebutuhan di commonMain, caranya per platform

## Nomor 1 — Import Android dari commonMain

Eksperimen dilakukan dengan menambahkan sementara `import android.content.Context` di berkas commonMain, lalu menjalankan kompilasi metadata:

```sh
./gradlew :shared:compileCommonMainKotlinMetadata
```

Error yang membuktikan ketergantungan Android tidak tersedia di commonMain:

```text
Unresolved reference 'android'
Unresolved reference 'Context'
```

`:shared:compileAndroidMain` sendiri berhasil karena source set Android memiliki Android SDK di classpath; karena itu kompilasi metadata commonMain yang menunjukkan batas platform dengan jelas. Berkas probe sudah dihapus setelah error dicatat.

Kompilasi metadata juga menampilkan dua error lain yang tetap muncul setelah probe dihapus: `Unresolved reference 'IO'` dan `Unresolved reference 'id'` di `App.kt`. Keduanya bukan akibat eksperimen import ini.

## Nomor 2 — `actual` desktop yang dihapus sementara

Perintah pada materi dicoba di proyek ini:

```sh
./gradlew :composeApp:run
```

Gradle berhenti sebelum kompilasi dengan pesan:

```text
Project not found
Cannot locate tasks that match ':composeApp:run' as project 'composeApp' not found in root project 'PAM_TugasMandiri'.
```

Proyek ini memiliki modul `shared` dan `androidApp`, tetapi tidak memiliki modul `composeApp` maupun source set `desktopMain`. Karena itu tidak ada `actual fun vibrate()` desktop yang bisa dihapus atau dikembalikan di sini. Error missing-`actual` dari video hanya dapat direproduksi pada proyek yang memiliki target desktop; tidak ada kode desktop yang ditambahkan atau diubah.

## Nomor 3 — Contoh tabel fitur platform

Sebagai contoh fitur untuk tema kelompok, dipilih **getar/haptic**. Tabel ini menunjukkan pendekatan per platform; kolom desktop mengikuti contoh materi dan bukan target yang tersedia di proyek ini.

| Kebutuhan | Android | iOS | Desktop |
|---|---|---|---|
| Getar/haptic | `VibratorManager` (API 31+) atau `Vibrator` untuk versi lama, dengan `VibrationEffect`; deklarasikan izin `VIBRATE` | `UIImpactFeedbackGenerator` dari UIKit, misalnya gaya medium | Tidak tersedia; tampilkan `Desktop tidak mendukung getar` ke log |

Implementasinya dapat diekspos dari `commonMain` lewat `expect fun vibrate()` dan dipenuhi dengan `actual` di setiap target yang didukung.

## Nomor 4 — Ringkasan Langkah 1 dan 2 Modul 8

- Kode `commonMain` hanya memakai API yang tersedia lintas target; API Android/iOS khusus ditempatkan pada source set platform.
- `expect` adalah deklarasi bersama tanpa implementasi. Setiap target yang mendukung fitur menyediakan satu `actual` yang cocok persis dalam nama, paket, parameter, dan tipe kembalian.
- Jika suatu target tidak memiliki `actual`, kompilasi target tersebut gagal. Jika sebuah target memang tidak mendukung fitur, implementasinya tetap harus memenuhi kontrak, misalnya dengan no-op atau pesan informatif.
