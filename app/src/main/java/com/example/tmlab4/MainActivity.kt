package com.example.tmlab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.ln

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab4()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Lab4() {
    var xText by rememberSaveable { mutableStateOf("") }
    var nText by rememberSaveable { mutableStateOf("") }
    var answer by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().safeDrawingPadding()
            .verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Лабораторная работа №4", fontSize = 22.sp)
        Text("Вариант 1", fontSize = 18.sp)
        Text("ln((x + 1)/(x − 1)) = 2(1/x + 1/(3x³) + 1/(5x⁵) + …)")

        OutlinedTextField(
            value = xText,
            onValueChange = { xText = it; answer = "" },
            label = { Text("x < −1 или x > 1") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = nText,
            onValueChange = { nText = it; answer = "" },
            label = { Text("N — последний индекс") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                val x = xText.trim().replace(',', '.').toDoubleOrNull()
                val n = nText.trim().toIntOrNull()

                if (x == null || !x.isFinite() || x in -1.0..1.0) {
                    answer = "Введите x меньше −1 или больше 1"
                } else if (n == null || n < 0 || n > 1000000) {
                    answer = "Введите целое N от 0 до 1000000"
                } else {
                    val sum = calculate(x, n)
                    val exact = ln((x + 1) / (x - 1))
                    answer = "Сумма ряда: $sum\nЛогарифм: $exact"
                }
            }
        ) {
            Text("Посчитать")
        }

        Text(answer, fontSize = 18.sp)
    }
}

