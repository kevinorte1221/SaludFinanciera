package com.example.saludfinanciera.menu

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.saludfinanciera.model.Profile
import com.example.saludfinanciera.viewmodel.AuthViewModel



@Composable
fun PerfilScreen(authViewModel: AuthViewModel) {
    val profile = authViewModel.profile

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Perfil del Usuario",
                style = MaterialTheme.typography.headlineSmall
            )
            Spacer(modifier = Modifier.height(20.dp))

            Text(text = "Nombre: ${profile?.displayName ?: "No disponible"}")
            Text(text = "Correo: ${profile?.photoUri ?: "No disponible"}")

            Spacer(modifier = Modifier.height(30.dp))

            Button(onClick = { authViewModel.logout() }) {
                Text(text = "Cerrar sesión")
            }
        }
    }
}