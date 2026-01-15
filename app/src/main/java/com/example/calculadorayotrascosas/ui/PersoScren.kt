package com.example.calculadorayotrascosas.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PersoScren(    calculadoraViewModle: CalculadoraViewModel = viewModel()){

    val uiState by calculadoraViewModle.uiState

    Column(
        modifier = Modifier.fillMaxSize()
            .systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Personalizacion",
            fontSize = 24.sp
        )

        Row {
            RadioButton(
                selected = uiState.editar == 1,
                onClick = {calculadoraViewModle.onEditarChange(1)}
            )
            Text(
                text = "TopAppBar"
            )
        }
        Row {
            RadioButton(
                selected = uiState.editar == 2,
                onClick = {calculadoraViewModle.onEditarChange(2)}
            )
            Text(
                text = "BottomAppBar"
            )
        }
        Box(
            modifier = Modifier.padding(10.dp)
        ) {
            Slider(
                value = uiState.tono,
                onValueChange = { calculadoraViewModle.onTonoChange(it) },
                valueRange = 0f..360f,
                modifier = Modifier.fillMaxWidth(),
                colors = SliderDefaults.colors(
                    thumbColor = uiState.colorPreview,
                    activeTrackColor = uiState.colorPreview.copy(alpha = 0.5f)
                )
            )
        }

        OutlinedButton(
            onClick = {calculadoraViewModle.aplicarCambios()}
        ) {
            Text("Aplicar")
        }

    }

}