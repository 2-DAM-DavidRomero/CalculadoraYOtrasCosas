package com.example.calculadorayotrascosas.ui

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class CalculadoraViewModel : ViewModel() {

    private val _uiState = mutableStateOf(UIState())
    val uiState: State<UIState> = _uiState

    fun onNum1Change(text: String) {
        _uiState.value = _uiState.value.copy(num1 = text)
    }

    fun onNum2Change(text: String) {
        _uiState.value = _uiState.value.copy(num2 = text)
    }

    fun onEditarChange(opcion: Int) {
        _uiState.value = _uiState.value.copy(editar = opcion)
    }

    fun onTonoChange(opcion: Float) {
        _uiState.value = _uiState.value.copy(tono = opcion)
    }

    fun aplicarCambios() {
        _uiState.value = _uiState.value.copy(
            tonoAplicado = _uiState.value.tono,
            destinoAplicado = _uiState.value.editar
        )
    }

    fun sumar() {
        val num1v = _uiState.value.num1.toFloatOrNull() ?: 0f
        val num2v = _uiState.value.num2.toFloatOrNull() ?: 0f

        _uiState.value = _uiState.value.copy(
            resultado = (num1v + num2v).toString()
        )
    }

    fun resta() {
        val num1v = _uiState.value.num1.toFloatOrNull() ?: 0f
        val num2v = _uiState.value.num2.toFloatOrNull() ?: 0f

        _uiState.value = _uiState.value.copy(
            resultado = (num1v - num2v).toString()
        )
    }

    fun division() {
        val num1v = _uiState.value.num1.toFloatOrNull() ?: 0f
        val num2v = _uiState.value.num2.toFloatOrNull() ?: 0f
        var resultado = (num1v / num2v).toString()

        if (num2v == 0f) {
            resultado = "Error"
        }

        _uiState.value = _uiState.value.copy(
            resultado = resultado
        )
    }


    fun mutiplicacion() {
        val num1v = _uiState.value.num1.toFloatOrNull() ?: 0f
        val num2v = _uiState.value.num2.toFloatOrNull() ?: 0f

        _uiState.value = _uiState.value.copy(
            resultado = (num1v * num2v).toString()
        )
    }


}
