package com.udistrital.appsm.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.udistrital.appsm.ui.screens.DashboardScreen
import com.udistrital.appsm.ui.screens.LoginScreen
import com.udistrital.appsm.ui.screens.RegisterScreen
import com.udistrital.appsm.ui.screens.ControlScreen
import com.udistrital.appsm.ui.screens.AlertsScreen
import com.udistrital.appsm.ui.screens.SettingsScreen
import com.udistrital.appsm.ui.screens.HistoryScreen
import androidx.navigation.NavType
import androidx.navigation.navArgument

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onNavigateToRegister = {
                    navController.navigate("register")
                },
                onLoginSuccess = {
                    // Navigate to dashboard and remove login from backstack
                    navController.navigate("dashboard") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }

        composable("register") {
            RegisterScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onRegisterSuccess = {
                    // For now, after register success navigate back to login
                    navController.popBackStack()
                }
            )
        }

        composable("dashboard") {
            DashboardScreen(
                onNavigateToAlerts = {
                    navController.navigate("alerts")
                },
                onNavigateToControl = {
                    navController.navigate("control")
                },
                onNavigateToSettings = {
                    navController.navigate("settings")
                },
                onNavigateToHistory = { metric ->
                    navController.navigate("history/$metric")
                },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                }
            )
        }

        composable("alerts") {
            AlertsScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("control") {
            ControlScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable("settings") {
            SettingsScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(
            route = "history/{metric}",
            arguments = listOf(navArgument("metric") { type = NavType.StringType })
        ) { backStackEntry ->
            val metric = backStackEntry.arguments?.getString("metric") ?: "Unknown"
            HistoryScreen(
                metric = metric,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
