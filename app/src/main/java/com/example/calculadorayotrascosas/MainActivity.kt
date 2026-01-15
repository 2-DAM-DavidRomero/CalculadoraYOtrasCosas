package com.example.calculadorayotrascosas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.calculadorayotrascosas.ui.AppNavHost
import com.example.calculadorayotrascosas.ui.CalculadoraViewModel
import com.example.calculadorayotrascosas.ui.Screen
import com.example.calculadorayotrascosas.ui.theme.CalculadoraYOtrasCosasTheme
import com.example.calculadorayotrascosas.ui.theme.PurpleGrey80
import kotlinx.coroutines.launch
import java.nio.file.WatchEvent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraYOtrasCosasTheme {
                // En tu MainActivity
                val miViewModel: CalculadoraViewModel = viewModel()
                Pantalla(miViewModel)            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Pantalla(
    calculadoraViewModle: CalculadoraViewModel = viewModel(),
) {
    val uiState by calculadoraViewModle.uiState
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val navController = rememberNavController()


    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            // 3. Este es el contenido visual del menú lateral
            ModalDrawerSheet {
                Text("Menú Principal", modifier = Modifier.padding(16.dp))
                HorizontalDivider()
                NavigationDrawerItem(
                    label = { Text("Presentación") },
                    selected = false,
                    onClick = { /* Navegar a Presentación */ }
                )
                NavigationDrawerItem(
                    label = { Text("Resultado") },
                    selected = false,
                    onClick = { navController.navigate("pantalla3")
                        scope.launch { drawerState.close() }}
                )
                NavigationDrawerItem(
                    label = { Text("Calculadora") },
                    selected = false,
                    onClick = { navController.navigate("pantalla1")
                    scope.launch { drawerState.close() }}
                )
                NavigationDrawerItem(
                    label = { Text("Aspecto") },
                    selected = false,
                    onClick = { navController.navigate("pantalla2")
                    scope.launch { drawerState.close() }}
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Mi Calculadora") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        // Si 'aplicarArriba' es true, usa el color. Si no, usa el de defecto.
                        containerColor = if (uiState.destinoAplicado==1) uiState.colorReal else MaterialTheme.colorScheme.surface
                    ),
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch { drawerState.open() }
                        }) {
                            // "Icons.Filled.Menu" es la referencia a un gráfico vectorial
                            Icon(
                                imageVector = Icons.Filled.Menu,
                                contentDescription = "Menú de navegación"
                            )
                        }
                    },
                    actions = {
                        IconButton(onClick = {
                            scope.launch {
                                snackbarHostState.showSnackbar("Ajustes")
                            }
                        }) {
                            // También puedes usar vectores propios desde la carpeta drawable
                            Icon(
                                imageVector = Icons.Filled.Settings,
                                contentDescription = "Ajustes"
                            )
                        }
                    }
                )
            },
            bottomBar = {
                BottomAppBar(
                    containerColor = if (uiState.destinoAplicado==2) uiState.colorReal else MaterialTheme.colorScheme.surface
                ) {
                    Text(
                        text = "BottomAppBar"
                    )
                }
            },
            snackbarHost = {
                SnackbarHost(snackbarHostState)
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = {
                        scope.launch {
                            snackbarHostState.showSnackbar("Floanting Button")
                        }
                    }
                ) {}
            },

            modifier = Modifier.systemBarsPadding(),
        ) { padding ->
            AppNavHost(
                navController = navController,
                calculadoraViewModel = calculadoraViewModle, // <-- ¡Importante!
                modifier = Modifier.padding(padding)
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CalculadoraYOtrasCosasTheme {
        Pantalla()
    }
}