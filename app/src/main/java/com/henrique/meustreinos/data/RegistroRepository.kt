package com.henrique.meustreinos.data

import com.henrique.meustreinos.model.RegistroTreino
import kotlinx.coroutines.flow.Flow

class RegistroRepository(private val dao: RegistroDao) {
    val registros: Flow<List<RegistroTreino>> = dao.listar()

    suspend fun inserir(registro: RegistroTreino) {
        dao.inserir(registro)
    }
}