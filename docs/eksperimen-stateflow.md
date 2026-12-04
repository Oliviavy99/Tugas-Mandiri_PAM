# Eksperimen StateFlow

## Prediksi sebelum dijalankan

Urutan nilai yang diuji adalah nilai awal `""`, lalu `"AC mati"`, `"AC"`, dan `"AC"` sekali lagi. Prediksi keluaran:

```text
UI menggambar: ''
UI menggambar: 'AC mati'
UI menggambar: 'AC'
```

Nilai `"AC"` yang diulang diprediksi tidak dicetak lagi karena sama dengan nilai StateFlow sebelumnya.

## Kode yang dijalankan

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun main() = runBlocking {
    val state = MutableStateFlow("")
    val ui = launch {
        state.collect { println("UI menggambar: '$it'") }
    }

    delay(100)
    state.value = "AC mati"
    delay(100)
    state.value = "AC"
    delay(100)
    state.value = "AC"
    delay(100)
    ui.cancel()
}
```

## Hasil aktual

Kode dijalankan melalui compiler service Kotlin Playground. Hasilnya sesuai prediksi:

```text
UI menggambar: ''
UI menggambar: 'AC mati'
UI menggambar: 'AC'
```

StateFlow mengirim nilai saat ini kepada collector baru dan hanya mengirim perubahan nilai yang berbeda; penetapan nilai yang sama tidak menghasilkan emisi baru.
