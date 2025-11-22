package com.example.saludfinanciera.bottom

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.saludfinanciera.viewmodel.AuthViewModel
import com.example.saludfinanciera.bottom.BottomNavBar
import com.example.saludfinanciera.Registro.HomeScreen
import com.example.saludfinanciera.menu.EstadisticasScreen
import com.example.saludfinanciera.menu.PerfilScreen


import com.example.saludfinanciera.valores.AddGastoScreen
import com.example.saludfinanciera.valores.AddIngresoScreen

@Composable
fun BottomNavContainer(authViewModel: AuthViewModel) {

    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomNavBar(navController = navController)
        }
    ) { paddingValues ->

        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(paddingValues)
        ) {

            composable("home") {
                HomeScreen(
                    profile = authViewModel.profile,
                    ingresosTotales = authViewModel.ingresosTotales.collectAsState().value,
                    gastosTotales = authViewModel.gastosTotales.collectAsState().value,
                    onUpdateProfile = { name, uri ->
                        authViewModel.updateProfileUser(name, uri)
                    },
                    onLogoutClick = { authViewModel.logout() },
                    onAddIngreso = { navController.navigate("add_ingreso") },
                    onAddGasto = { navController.navigate("add_gasto") }
                )
            }

            composable("add_ingreso") {
                AddIngresoScreen(
                    onSave = { monto ->
                        authViewModel.addIngreso(monto)
                        navController.popBackStack()
                    },
                    onCancel = { navController.popBackStack() }
                )
            }

            composable("add_gasto") {
                AddGastoScreen(
                    onSave = { monto ->
                        authViewModel.addGasto(monto)
                        navController.popBackStack()
                    },
                    onCancel = { navController.popBackStack() }
                )
            }


            composable("estadisticas") {
                EstadisticasScreen(ingresosTotales = authViewModel.ingresosTotales.collectAsState().value,
                    gastosTotales = authViewModel.gastosTotales.collectAsState().value,
                    ingresos = authViewModel.ingresosList.collectAsState().value,
                    gastos = authViewModel.gastosList.collectAsState().value
                )
            }

            composable("perfil") {
                PerfilScreen(authViewModel)
            }
        }
    }
}