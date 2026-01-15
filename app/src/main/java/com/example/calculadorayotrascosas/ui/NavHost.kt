package com.example.calculadorayotrascosas.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.calculadorayotrascosas.ui.theme.CalculadoraYOtrasCosasTheme


@Composable
fun AppNavHost(
    navController: NavHostController,
    calculadoraViewModel: CalculadoraViewModel, // Recibimos el ViewModel compartido
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "pantalla1",
        modifier = modifier
    ) {
        // Se lo pasamos a cada pantalla
        composable("pantalla1") { Screen(calculadoraViewModel) }
        composable("pantalla2") { PersoScren(calculadoraViewModel) }
        composable("pantalla3") { ResultadosScren(calculadoraViewModel)  }
    }
}