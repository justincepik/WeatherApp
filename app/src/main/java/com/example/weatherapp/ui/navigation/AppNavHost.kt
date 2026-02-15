package com.example.weatherapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.weatherapp.ui.screens.details.DetailsScreen
import com.example.weatherapp.ui.screens.dashboard.DashboardScreen

@Composable
fun AppNavHost() {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = Routes.DASHBOARD) {
        composable(Routes.DASHBOARD) {
            DashboardScreen(
                onOpenDetails = { nav.navigate(Routes.DETAILS) }
            )
        }
        composable(Routes.DETAILS) {
            DetailsScreen(
                onBack = { nav.popBackStack() }
            )
        }
    }
}