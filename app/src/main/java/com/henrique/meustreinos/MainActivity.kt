package com.henrique.meustreinos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.henrique.meustreinos.ui.TreinosViewModel
import com.henrique.meustreinos.ui.telas.TelaHistorico
import com.henrique.meustreinos.ui.telas.TelaNovoRegistro
import com.henrique.meustreinos.ui.theme.MeusTreinosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MeusTreinosTheme {
                AppTreinos()
            }
        }
    }
}

enum class Tela { HISTORICO, NOVO_REGISTRO }

@Composable
fun AppTreinos(viewModel: TreinosViewModel = viewModel()) {
    var telaAtual by rememberSaveable { mutableStateOf(Tela.HISTORICO) }
    val registros by viewModel.registros.collectAsStateWithLifecycle()

    BackHandler(enabled = telaAtual == Tela.NOVO_REGISTRO) {
        telaAtual = Tela.HISTORICO
    }

    when (telaAtual) {
        Tela.HISTORICO -> TelaHistorico(
            registros = registros,
            onNovoRegistro = { telaAtual = Tela.NOVO_REGISTRO }
        )
        Tela.NOVO_REGISTRO -> TelaNovoRegistro(
            registros = registros,
            onSalvar = { exercicio, peso, repeticoes, calorias ->
                viewModel.salvar(exercicio, peso, repeticoes, calorias)
                telaAtual = Tela.HISTORICO
            },
            onVoltar = { telaAtual = Tela.HISTORICO }
        )
    }

}