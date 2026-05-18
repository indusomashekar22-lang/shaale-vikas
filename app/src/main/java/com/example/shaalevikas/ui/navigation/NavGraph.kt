package com.example.shaalevikas.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.shaalevikas.ui.screens.*

@Composable
fun ShaaleVikasNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "dashboard"
    ) {
        composable("dashboard") {
            DashboardScreen(
                onNavigateToHallOfFame = {
                    navController.navigate("hall_of_fame")
                },
                onNavigateToImpact = {
                    navController.navigate("impact_photos")
                },
                onNavigateToAddNeed = {
                    navController.navigate("admin_add")
                },
                isAdmin = true // Set to true for demonstration
            )
        }
        composable("hall_of_fame") {
            HallOfFameScreen(onBack = { navController.popBackStack() })
        }
        composable("impact_photos") {
            ImpactPhotosScreen(onBack = { navController.popBackStack() })
        }
        composable("admin_add") {
            AdminAddNeedScreen(onBack = { navController.popBackStack() })
        }
    }
}
