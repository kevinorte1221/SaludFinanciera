package com.example.saludfinanciera.bottom

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.saludfinanciera.Registro.RegisterScreen
import com.example.saludfinanciera.viewmodel.AuthViewModel


@Composable
fun MainNavGraph(navController: NavHostController, authViewModel: AuthViewModel) {

    NavHost(
        navController = navController,
        startDestination = if (authViewModel.currentUser.value != null) "main" else "login"
    ) {

        composable("login") {
            RegisterScreen(
                onLoginClick = authViewModel::loginUser,
                onRegisterClick = authViewModel::registerUser
            )
        }

        composable("main") {
            BottomNavContainer(authViewModel)
        }

    }
}