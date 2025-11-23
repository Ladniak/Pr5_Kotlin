package com.example.pr5_kotlin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.math.exp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MainScreen()
                }
            }
        }
    }
}

@Composable
fun MainScreen() {
    var mode by remember { mutableStateOf(1) }

    Column(
        Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Мобільний калькулятор", style = MaterialTheme.typography.titleLarge)

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { mode = 1 }) { Text("Надійність ЛЕП") }
            Button(onClick = { mode = 2 }) { Text("Збитки ГПП") }
        }

        if (mode == 1) ReliabilityScreen()
        else LossesScreen()
    }
}

@Composable
fun ReliabilityScreen() {
    var lambda by remember { mutableStateOf("0.3") }
    var tRepair by remember { mutableStateOf("5") }

    var result by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {

        Text("Порівняння надійності одноколової та двоколової ЛЕП")

        OutlinedTextField(
            value = lambda,
            onValueChange = { lambda = it },
            label = { Text("Інтенсивність відмов λ (1/рік)") }
        )
        OutlinedTextField(
            value = tRepair,
            onValueChange = { tRepair = it },
            label = { Text("Час ремонту t (год)") }
        )

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = {
                try {
                    val λ = lambda.replace(",", ".").toDouble()
                    val t = tRepair.replace(",", ".").toDouble()

                    val A1 = exp(-λ * t)
                    val A2 = 1 - (1 - A1) * (1 - A1)

                    result = """
                        Одноколова A₁ = ${"%.4f".format(A1)}
                        Двоколова A₂ = ${"%.4f".format(A2)}
                        Висновок: двоколова лінія надійніша.
                    """.trimIndent()

                } catch (e: Exception) {
                    result = "Помилка вводу!"
                }
            }) { Text("Розрахувати") }

            Button(onClick = {
                lambda = "0.3"
                tRepair = "5"
                result = ""
            }) { Text("Скинути") }
        }

        Text(result)
    }
}

@Composable
fun LossesScreen() {
    var P by remember { mutableStateOf("1000") }
    var price by remember { mutableStateOf("5") }
    var tOut by remember { mutableStateOf("2") }

    var result by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {

        Text("Розрахунок збитків від перерв електропостачання (ГПП)")

        OutlinedTextField(
            value = P,
            onValueChange = { P = it },
            label = { Text("Потужність споживача P (кВт)") }
        )
        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            label = { Text("Вартість 1 кВт⋅год (грн)") }
        )
        OutlinedTextField(
            value = tOut,
            onValueChange = { tOut = it },
            label = { Text("Тривалість перерви t (год)") }
        )

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = {
                try {
                    val p = P.replace(",", ".").toDouble()
                    val c = price.replace(",", ".").toDouble()
                    val t = tOut.replace(",", ".").toDouble()

                    val loss = p * c * t

                    result = "Збитки = ${"%.2f".format(loss)} грн"

                } catch (e: Exception) {
                    result = "Помилка вводу!"
                }
            }) { Text("Розрахувати") }

            Button(onClick = {
                P = "1000"
                price = "5"
                tOut = "2"
                result = ""
            }) { Text("Скинути") }
        }

        Text(result)
    }
}
