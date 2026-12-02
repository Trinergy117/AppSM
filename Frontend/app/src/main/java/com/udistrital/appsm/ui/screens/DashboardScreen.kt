package com.udistrital.appsm.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.udistrital.appsm.domain.model.TelemetryStatus
import com.udistrital.appsm.ui.theme.AppSMTheme
import com.udistrital.appsm.ui.util.AppStrings
import com.udistrital.appsm.ui.viewmodel.DashboardUiState
import com.udistrital.appsm.ui.viewmodel.DashboardViewModel
import com.udistrital.appsm.ui.viewmodel.SettingsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel = viewModel(),
    settingsViewModel: SettingsViewModel = viewModel(),
    onNavigateToAlerts: () -> Unit = {},
    onNavigateToControl: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {},
    onNavigateToHistory: (String) -> Unit = {},
    onLogout: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()
    val settingsState by settingsViewModel.uiState.collectAsState()
    val strings = AppStrings.get(settingsState.language)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(strings.dashboardTitle) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { viewModel.downloadReport() }) {
                Icon(imageVector = Icons.Default.Download, contentDescription = strings.downloadReport)
            }
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                NavigationBarItem(
                    selected = true,
                    onClick = { /* TODO */ },
                    icon = { Icon(Icons.Default.Speed, contentDescription = strings.navDashboard) },
                    label = { Text(strings.navDashboard) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.onPrimary,
                        indicatorColor = MaterialTheme.colorScheme.onPrimary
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
                    selected = false,
                    onClick = onNavigateToSettings,
                    icon = { Icon(Icons.Default.Settings, contentDescription = strings.navSettings) },
                    label = { Text(strings.navSettings) },
                    colors = NavigationBarItemDefaults.colors(
                        unselectedIconColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f),
                        unselectedTextColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f)
                    )
                )
            }
        }
    ) { innerPadding ->
        when (uiState) {
            is DashboardUiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is DashboardUiState.Success -> {
                val telemetry = (uiState as DashboardUiState.Success).telemetry
                
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        Text(
                            text = strings.dashboardStatusHeader,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Temperature Card
                    item {
                        val statusText = when (telemetry.status) {
                            TelemetryStatus.NORMAL -> strings.statusNormal
                            TelemetryStatus.WARNING -> strings.statusWarning
                            TelemetryStatus.CRITICAL -> strings.statusCritical
                        }
                        TelemetryCard(
                            title = strings.metricTemperature,
                            value = "%.1f °C".format(telemetry.temperature),
                            status = statusText,
                            isWarning = telemetry.status != TelemetryStatus.NORMAL && telemetry.temperature > 28.0,
                            onClick = { onNavigateToHistory("Temperature") }
                        )
                    }

                    // Humidity Card
                    item {
                        TelemetryCard(
                            title = strings.metricHumidity,
                            value = "%.1f %%".format(telemetry.humidity),
                            status = strings.statusNormal,
                            isWarning = false,
                            onClick = { onNavigateToHistory("Humidity") }
                        )
                    }

                    // pH Level Card
                    item {
                        val statusText = when (telemetry.status) {
                            TelemetryStatus.NORMAL -> strings.statusNormal
                            TelemetryStatus.WARNING -> strings.statusWarning
                            TelemetryStatus.CRITICAL -> strings.statusCritical
                        }
                        TelemetryCard(
                            title = strings.metricPh,
                            value = "%.2f pH".format(telemetry.phLevel),
                            status = statusText,
                            isWarning = telemetry.status != TelemetryStatus.NORMAL && (telemetry.phLevel < 5.5 || telemetry.phLevel > 6.5),
                            onClick = { onNavigateToHistory("pH") }
                        )
                    }
                }
            }
            else -> {
                // Handle error state or others if necessary
            }
        }
    }
}

@Composable
fun TelemetryCard(
    title: String,
    value: String,
    status: String,
    isWarning: Boolean,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = if (isWarning) MaterialTheme.colorScheme.errorContainer
                             else MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium
                )
                if (isWarning) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = "Warning",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = value,
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold,
                color = if (isWarning) MaterialTheme.colorScheme.onErrorContainer
                        else MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = status,
                style = MaterialTheme.typography.bodyMedium,
                color = if (isWarning) MaterialTheme.colorScheme.error
                        else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenPreview() {
    AppSMTheme {
        DashboardScreen()
    }
}
