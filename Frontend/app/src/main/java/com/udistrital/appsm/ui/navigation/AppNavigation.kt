package com.udistrital.appsm.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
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
import com.udistrital.appsm.ui.viewmodel.ControlViewModel
import com.udistrital.appsm.ui.viewmodel.SettingsViewModel
import androidx.navigation.NavType
import androidx.navigation.navArgument

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val controlViewModel: ControlViewModel = viewModel()
    val settingsViewModel: SettingsViewModel = viewModel()

    val navigateToTab: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo("dashboard") {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                settingsViewModel = settingsViewModel,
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
                settingsViewModel = settingsViewModel,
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
                settingsViewModel = settingsViewModel,
                onNavigateToAlerts = {
                    navController.navigate("alerts")
                },
                onNavigateToControl = {
                    navigateToTab("control")
                },
                onNavigateToSettings = {
                    navigateToTab("settings")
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
                settingsViewModel = settingsViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("control") {
            ControlScreen(
                viewModel = controlViewModel,
                settingsViewModel = settingsViewModel,
                onNavigateToDashboard = {
                    navigateToTab("dashboard")
                },
                onNavigateToSettings = {
                    navigateToTab("settings")
                }
            )
        }
        
        composable("settings") {
            SettingsScreen(
                settingsViewModel = settingsViewModel,
                onNavigateToDashboard = {
                    navigateToTab("dashboard")
                },
                onNavigateToControl = {
                    navigateToTab("control")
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
                controlViewModel = controlViewModel,
                settingsViewModel = settingsViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
