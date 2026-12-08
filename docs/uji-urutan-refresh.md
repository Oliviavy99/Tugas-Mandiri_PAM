# Uji urutan refresh

Query `semua` pada `Laporan.sq` menetapkan urutan `id DESC`. Tes host memberikan laporan ke sumber dengan urutan kedatangan terbalik dan memverifikasi bahwa Flow database tetap mengeluarkan ID `[8, 7]`. Dengan demikian, urutan tampilan berasal dari query database dan tidak berubah mengikuti urutan respons server. Implementasi produksi dibiarkan menggunakan urutan semula.
