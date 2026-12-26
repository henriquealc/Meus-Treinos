package com.henrique.meustreinos.ui.telas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.henrique.meustreinos.model.RegistroTreino
import com.henrique.meustreinos.model.registrosDeExemplo
import com.henrique.meustreinos.ui.theme.MeusTreinosTheme
import com.henrique.meustreinos.ui.formatarPeso

fun ultimoPeso(registros: List<RegistroTreino>, exercicio: String): Double? {
    return registros
        .filter { it.exercicio.equals(exercicio.trim(), ignoreCase = true) }
        .maxByOrNull { it.id }
        ?.pesoKg
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaNovoRegistro(
    registros: List<RegistroTreino>,
    onSalvar: (String, Double, Int, Int) -> Unit,
    onVoltar: () -> Unit
) {
    var exercicio by remember { mutableStateOf("") }
    var peso by remember { mutableStateOf("") }
    var repeticoes by remember { mutableStateOf("") }
    var calorias by remember { mutableStateOf("") }
    var erro by remember { mutableStateOf<String?>(null) }

    val anterior = ultimoPeso(registros, exercicio)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Novo registro") },
                navigationIcon = {
                    TextButton(onClick = onVoltar) { Text("<-") }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = exercicio,
                onValueChange = { exercicio = it },
                label = { Text("Exercício") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            if (exercicio.isNotBlank()) {
                if (anterior != null) {
                    Text("Último peso: ${formatarPeso(anterior)} kg")
                } else {
                    Text("Primeiro registro deste exercício")
                }
            }
            OutlinedTextField(
                value = peso,
                onValueChange = { peso = it },
                label = { Text("Peso (kg)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = repeticoes,
                onValueChange = { repeticoes = it },
                label = { Text("Repetições") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = calorias,
                onValueChange = { calorias = it },
                label = { Text("Calorias gastas (kcal)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            erro?.let {
                Text(it, color = MaterialTheme.colorScheme.error)
            }
            Button(
                onClick = {
                    val pesoNum = peso.replace(",", ".").toDoubleOrNull()
                    val repsNum = repeticoes.toIntOrNull()
                    val calNum = calorias.toIntOrNull()
                    erro = when {
                        exercicio.isBlank() -> "Informe o nome do exercício"
                        pesoNum == null || pesoNum <= 0 -> "Informe um peso válido, maior que zero"
                        repsNum == null || repsNum <= 0 -> "Informe repetições válidas, maior que zero"
                        calNum == null || calNum < 0 -> "Informe as calorias gastas (0 ou mais)"
                        else -> null
                    }
                    if (erro == null) {
                        onSalvar(exercicio.trim(), pesoNum!!, repsNum!!, calNum!!)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Salvar")
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun TelaNovoRegistroPreview() {
    MeusTreinosTheme {
        TelaNovoRegistro(
            registros = registrosDeExemplo,
            onSalvar = { _, _, _, _ -> },
            onVoltar = {}
        )
    }
}