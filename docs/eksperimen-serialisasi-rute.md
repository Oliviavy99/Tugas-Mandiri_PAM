# Eksperimen `@Serializable` pada Rute

Saya menghapus sementara `@Serializable` dari `RuteDetail`.

- `:androidApp:assembleDebug` tetap berhasil; masalahnya tidak muncul saat kompilasi.
- Saat APK dijalankan di emulator Android 17, aplikasi berhenti ketika `NavHost` membangun destination `RuteDetail`.
- Pesan dari Logcat:

```text
kotlinx.serialization.SerializationException: Serializer for class 'RuteDetail' is not found.
Please ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.
```

Setelah eksperimen, `@Serializable` dikembalikan ke `RuteDetail`. Build kembali berhasil dan aplikasi terbuka ke Daftar Laporan.
