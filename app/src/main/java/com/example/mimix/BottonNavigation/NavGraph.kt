package com.example.mimix.BottonNavigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable

@Composable
fun NavGraph(
    navHostController: NavHostController,
    showGameScreen: Boolean,
    onShowGameScreenChange: (Boolean) -> Unit
) {
    NavHost(navController = navHostController, startDestination = "HomeScreen") {
        composable("HomeScreen") {
            HomeScreen(
                showGameScreen = showGameScreen,
                onShowGameScreenChange = onShowGameScreenChange
            )
        }
        composable("HightScoreScreen") {
            HightScoreScreen()
        }
        composable("PrivatePolicyScreen") {
            PrivatePolicyScreen()
        }
    }
}
