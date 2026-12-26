package com.henrique.meustreinos.ui

fun formatarPeso(peso: Double): String {
    val texto = if (peso % 1.0 == 0.0) peso.toInt().toString() else peso.toString()
    return texto.replace(".", ",")
}