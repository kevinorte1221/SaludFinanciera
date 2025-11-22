package com.example.saludfinanciera.bottom

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.navigation.NavController
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.material.icons.filled.*



@Composable
fun BottomNavBar(
    navController: NavController
) {
    NavigationBar {

        val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

        NavigationBarItem(
            selected = currentRoute == "home",
            onClick = { navController.navigate("home") },
            label = { Text("Inicio") },
            icon = { Icon(Icons.Default.Home, contentDescription = null) }
        )

        NavigationBarItem(
            selected = currentRoute == "estadisticas",
            onClick = { navController.navigate("estadisticas") },
            label = { Text("Estadísticas") },
            icon = { Icon(Icons.Default.Info, contentDescription = null) }
        )

        NavigationBarItem(
            selected = currentRoute == "perfil",
            onClick = { navController.navigate("perfil") },
            label = { Text("Perfil") },
            icon = { Icon(Icons.Default.Person, contentDescription = null) }
        )
    }
}