package com.henrique.meustreinos.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.henrique.meustreinos.data.AppDatabase
import com.henrique.meustreinos.data.RegistroRepository
import com.henrique.meustreinos.model.RegistroTreino
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class TreinosViewModel(application: Application) : AndroidViewModel(application) {

    private val repositorio =
        RegistroRepository(AppDatabase.obter(application).registroDao())

    val registros: StateFlow<List<RegistroTreino>> = repositorio.registros
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun salvar(exercicio: String, pesoKg: Double, repeticoes: Int, calorias: Int) {
        val hoje = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
        viewModelScope.launch {
            repositorio.inserir(
                RegistroTreino(
                    exercicio = exercicio,
                    pesoKg = pesoKg,
                    repeticoes = repeticoes,
                    calorias = calorias,
                    data = hoje
                )
            )
        }
    }

}