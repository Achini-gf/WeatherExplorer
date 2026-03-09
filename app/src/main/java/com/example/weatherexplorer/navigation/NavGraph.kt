package com.example.weatherexplorer.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.weatherexplorer.ui.screens.MainScreen
import com.example.weatherexplorer.ui.screens.InfoScreen

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "main"
    ) {

        composable("main") {
            MainScreen(navController)
        }

        composable("info") {
            InfoScreen(navController)
        }

    }
}