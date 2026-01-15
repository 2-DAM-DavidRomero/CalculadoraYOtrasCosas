package com.example.calculadorayotrascosas.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.calculadorayotrascosas.ui.theme.CalculadoraYOtrasCosasTheme
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun Screen(
    calculadoraViewModle: CalculadoraViewModel = viewModel(),
) {
    val uiState by calculadoraViewModle.uiState

    Column(
        modifier = Modifier.fillMaxSize()
            .systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,

    ) {

        OutlinedTextField(
            value = uiState.num1,
            onValueChange = { calculadoraViewModle.onNum1Change(it) },
            placeholder = { Text("Numero1") },
            singleLine = true,
            modifier = Modifier
                .padding(start = 8.dp, end = 8.dp, top = 8.dp),
            colors = TextFieldDefaults.colors(
                Color.Black
            )
        )

        OutlinedTextField(
            value = uiState.num2,
            onValueChange = { calculadoraViewModle.onNum2Change(it) },
            placeholder = { Text("Numero2") },
            singleLine = true,
            modifier = Modifier
                .padding(start = 8.dp, end = 8.dp, top = 8.dp),
            colors = TextFieldDefaults.colors(
                Color.Black
            )
        )

        Column {
            Row {
                OutlinedButton(
                    onClick = { calculadoraViewModle.sumar() }
                ) {
                    Text("Suma")
                }
                OutlinedButton(
                    onClick = { calculadoraViewModle.resta() }
                ) {
                    Text("Resta")
                }
            }
            Row {
                OutlinedButton(
                    onClick = { calculadoraViewModle.division() }
                ) {
                    Text("Division")
                }
                OutlinedButton(
                    onClick = { calculadoraViewModle.mutiplicacion() }
                ) {
                    Text("Mutiplicacion")
                }
            }
        }



        Text(
            text = "Resultado: ${uiState.resultado}"
        )

    }

}

@Preview(showBackground = true,
    showSystemUi = true)
@Composable
fun GreetingPreview() {
    CalculadoraYOtrasCosasTheme {
        Screen()
    }
}