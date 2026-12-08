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

` :shared:compileAndroidMain` sendiri berhasil karena source set Android memiliki Android SDK di classpath; karena itu kompilasi metadata commonMain yang menunjukkan batas platform dengan jelas. Berkas probe sudah dihapus setelah error dicatat.

Kompilasi metadata juga menampilkan dua error lain yang tetap muncul setelah probe dihapus: `Unresolved reference 'IO'` dan `Unresolved reference 'id'` di `App.kt`. Keduanya bukan akibat eksperimen import ini.
