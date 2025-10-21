package com.example.appmobile.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.appmobile.ui.a.Screens.DetalhesProdutoScreen
import com.example.appmobile.ui.a.Screens.HomeScreen
import com.example.appmobile.ui.a.Screens.LoginScreen
import com.example.appmobile.ui.a.Screens.PerfilScreen

@Composable
fun NavGraph(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = "login") {
        composable("login") { LoginScreen(navController) }
        composable("home") { HomeScreen(navController) }
        composable("detalhes") { DetalhesProdutoScreen(navController) }
        composable("perfil") { PerfilScreen(navController) }
    }
}