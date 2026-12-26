package com.henrique.meustreinos.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "registros")
data class RegistroTreino(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val exercicio: String,
    val pesoKg: Double,
    val repeticoes: Int,
    val calorias: Int,
    val data: String
)

val registrosDeExemplo = listOf(
    RegistroTreino(1, "Supino reto", 40.0, 10, 120, "22/12/2026"),
    RegistroTreino(2, "Agachamento", 60.0, 8, 180, "23/12/2026"),
    RegistroTreino(3, "Remada curva", 35.5, 12, 110, "24/12/2026")
)