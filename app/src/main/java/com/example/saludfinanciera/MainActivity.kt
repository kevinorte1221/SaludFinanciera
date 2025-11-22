package com.example.saludfinanciera

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.saludfinanciera.Registro.HomeScreen
import com.example.saludfinanciera.Registro.RegisterScreen
import com.example.saludfinanciera.ui.theme.SaludFinancieraTheme
import com.example.saludfinanciera.viewmodel.AuthViewModel
import android.util.Log
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.saludfinanciera.bottom.BottomNavContainer
import com.example.saludfinanciera.valores.AddGastoScreen
import com.example.saludfinanciera.valores.AddIngresoScreen


class MainActivity : ComponentActivity() {

    private lateinit var authViewModel: AuthViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        authViewModel = AuthViewModel()

        setContent {
            SaludFinancieraTheme {

                val navController = rememberNavController()
                val currentUser = authViewModel.currentUser.collectAsState()

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    NavHost(
                        navController = navController,
                        startDestination = if (currentUser.value != null) "main" else "login"
                    ) {

                        // 🔵 LOGIN
                        composable("login") {
                            RegisterScreen(
                                onLoginClick = authViewModel::loginUser,
                                onRegisterClick = authViewModel::registerUser
                            )
                        }

                        // 🔵 CONTENEDOR CON BOTTOM NAV
                        composable("main") {
                            BottomNavContainer(authViewModel)
                        }

                    }
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        authViewModel.listenToAuthState()
    }
}

