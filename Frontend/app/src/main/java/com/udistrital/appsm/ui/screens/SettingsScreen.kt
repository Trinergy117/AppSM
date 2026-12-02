package com.udistrital.appsm.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.udistrital.appsm.ui.util.AppStrings
import com.udistrital.appsm.ui.viewmodel.AppLanguage
import com.udistrital.appsm.ui.viewmodel.SettingsViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    settingsViewModel: SettingsViewModel = viewModel(),
    onNavigateToDashboard: () -> Unit = {},
    onNavigateToControl: () -> Unit = {}
) {
    val settingsState by settingsViewModel.uiState.collectAsState()
    val strings = AppStrings.get(settingsState.language)

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text(strings.settingsTitle) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToDashboard,
                    icon = { Icon(Icons.Default.Speed, contentDescription = strings.navDashboard) },
                    label = { Text(strings.navDashboard) },
                    colors = NavigationBarItemDefaults.colors(
                        unselectedIconColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f),
                        unselectedTextColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f)
                    )
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToControl,
                    icon = { Icon(Icons.Default.Tune, contentDescription = strings.navControls) },
                    label = { Text(strings.navControls) },
                    colors = NavigationBarItemDefaults.colors(
                        unselectedIconColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f),
                        unselectedTextColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f)
                    )
                )
                NavigationBarItem(
                    selected = true,
                    onClick = { /* Already on Settings */ },
                    icon = { Icon(Icons.Default.Settings, contentDescription = strings.navSettings) },
                    label = { Text(strings.navSettings) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.onPrimary,
                        indicatorColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Notifications Toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.enableNotifications,
                    style = MaterialTheme.typography.titleMedium
                )
                Switch(
                    checked = settingsState.notificationsEnabled,
                    onCheckedChange = { settingsViewModel.setNotificationsEnabled(it) }
                )
            }

            // Language Selector
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = strings.languageLabel,
                    style = MaterialTheme.typography.titleMedium
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable {
                            if (settingsState.language != AppLanguage.ESPANOL) {
                                settingsViewModel.setLanguage(AppLanguage.ESPANOL)
                                scope.launch {
                                    snackbarHostState.currentSnackbarData?.dismiss()
                                    snackbarHostState.showSnackbar(AppStrings.get(AppLanguage.ESPANOL).languageChanged)
                                }
                            }
                        }
                    ) {
                        RadioButton(
                            selected = settingsState.language == AppLanguage.ESPANOL,
                            onClick = {
                                if (settingsState.language != AppLanguage.ESPANOL) {
                                    settingsViewModel.setLanguage(AppLanguage.ESPANOL)
                                    scope.launch {
                                        snackbarHostState.currentSnackbarData?.dismiss()
                                        snackbarHostState.showSnackbar(AppStrings.get(AppLanguage.ESPANOL).languageChanged)
                                    }
                                }
                            }
                        )
                        Text("Español")
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable {
                            if (settingsState.language != AppLanguage.ENGLISH) {
                                settingsViewModel.setLanguage(AppLanguage.ENGLISH)
                                scope.launch {
                                    snackbarHostState.currentSnackbarData?.dismiss()
                                    snackbarHostState.showSnackbar(AppStrings.get(AppLanguage.ENGLISH).languageChanged)
                                }
                            }
                        }
                    ) {
                        RadioButton(
                            selected = settingsState.language == AppLanguage.ENGLISH,
                            onClick = {
                                if (settingsState.language != AppLanguage.ENGLISH) {
                                    settingsViewModel.setLanguage(AppLanguage.ENGLISH)
                                    scope.launch {
                                        snackbarHostState.currentSnackbarData?.dismiss()
                                        snackbarHostState.showSnackbar(AppStrings.get(AppLanguage.ENGLISH).languageChanged)
                                    }
                                }
                            }
                        )
                        Text("English")
                    }
                }
            }
        }
    }
}