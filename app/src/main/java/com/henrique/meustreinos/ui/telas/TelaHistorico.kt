package com.henrique.meustreinos.ui.telas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.henrique.meustreinos.model.RegistroTreino
import com.henrique.meustreinos.model.registrosDeExemplo
import com.henrique.meustreinos.ui.theme.MeusTreinosTheme
import com.henrique.meustreinos.ui.formatarPeso

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaHistorico(
    registros: List<RegistroTreino>,
    onNovoRegistro: () -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Meus Treinos") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onNovoRegistro) {
                Text("+")
            }
        }
    ) { innerPadding ->
        if (registros.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("Nenhum treino registrado ainda")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(registros) { registro ->
                    CartaoRegistro(registro)
                }
            }
        }
    }
}

@Composable
fun CartaoRegistro(registro: RegistroTreino) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(registro.exercicio, style = MaterialTheme.typography.titleMedium)
            Text("${formatarPeso(registro.pesoKg)} kg - ${registro.repeticoes} reps - ${registro.calorias} kcal")
            Text(registro.data, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TelaHistoricoPreview() {
    MeusTreinosTheme {
        TelaHistorico(registros = registrosDeExemplo, onNovoRegistro = {})
    }
}

@Preview(showBackground = true)
@Composable
fun TelaHistoricoVaziaPreview() {
    MeusTreinosTheme {
        TelaHistorico(registros = emptyList(), onNovoRegistro = {})
    }
}