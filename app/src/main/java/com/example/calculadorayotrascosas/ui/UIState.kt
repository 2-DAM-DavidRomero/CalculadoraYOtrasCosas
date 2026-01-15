package com.example.calculadorayotrascosas.ui

import androidx.compose.ui.graphics.Color

data class UIState(
    var num1: String = "",
    var num2: String = "",
    var resultado: String = "",
    var editar: Int = 0,
    val tono: Float = 0f,

    // Variables para el color que ya se aceptó
    val tonoAplicado: Float = 0f,
    val destinoAplicado: Int = 0
) {
    // Color que se ve en la preview del slider
    val colorPreview: Color get() = Color.hsv(tono, 0.8f, 0.9f)

    // Color que realmente debe usar la TopAppBar
    val colorReal: Color get() = Color.hsv(tonoAplicado, 0.8f, 0.9f)
}