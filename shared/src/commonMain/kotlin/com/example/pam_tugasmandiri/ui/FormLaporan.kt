package com.example.pam_tugasmandiri.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun FormLaporan() {
    var judulBy by remember { mutableStateOf("") }
    val judulState = remember { mutableStateOf("") }
    val (judulDestructuring, setJudulDestructuring) = remember {
        mutableStateOf("")
    }

    Column {
        TextField(
            value = judulBy,
            onValueChange = {
                println(it)
                judulBy = it
            },
            label = { Text("Judul (by)") },
            modifier = Modifier.fillMaxWidth()
        )
        TextField(
            value = judulState.value,
            onValueChange = {
                println(it)
                judulState.value = it
            },
            label = { Text("Judul (.value)") },
            modifier = Modifier.fillMaxWidth()
        )
        TextField(
            value = judulDestructuring,
            onValueChange = {
                println(it)
                setJudulDestructuring(it)
            },
            label = { Text("Judul (setJudul)") },
            modifier = Modifier.fillMaxWidth()
        )
    }
}
