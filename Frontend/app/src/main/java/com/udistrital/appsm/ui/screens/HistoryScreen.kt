package com.udistrital.appsm.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.patrykandpatrick.vico.compose.cartesian.CartesianChartHost
import com.patrykandpatrick.vico.compose.cartesian.axis.rememberBottomAxis
import com.patrykandpatrick.vico.compose.cartesian.axis.rememberStartAxis
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberLineCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.rememberCartesianChart
import com.patrykandpatrick.vico.core.cartesian.data.CartesianChartModelProducer
import com.patrykandpatrick.vico.core.cartesian.data.lineSeries
import com.udistrital.appsm.ui.util.AppStrings
import com.udistrital.appsm.ui.viewmodel.ControlViewModel
import com.udistrital.appsm.ui.viewmodel.SettingsViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(
    metric: String,
    controlViewModel: ControlViewModel = viewModel(),
    settingsViewModel: SettingsViewModel = viewModel(),
    onNavigateBack: () -> Unit = {}
) {
    var showFromDatePicker by remember { mutableStateOf(false) }
    var showToDatePicker by remember { mutableStateOf(false) }

    var selectedFromDateMillis by remember { mutableStateOf<Long?>(null) }
    var selectedToDateMillis by remember { mutableStateOf<Long?>(null) }

    val controlState by controlViewModel.uiState.collectAsState()
    val settingsState by settingsViewModel.uiState.collectAsState()
    val strings = AppStrings.get(settingsState.language)

    fun formatDate(millis: Long?): String {
        if (millis == null) return ""
        val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).apply {
            timeZone = TimeZone.getTimeZone("UTC")
        }
        return formatter.format(Date(millis))
    }

    val isTemperature = metric.contains("Temp", ignoreCase = true)
    val isHumidity = metric.contains("Hum", ignoreCase = true)

    val localizedMetric = when {
        isTemperature -> strings.metricTemperature
        isHumidity -> strings.metricHumidity
        else -> strings.metricPh
    }

    val dataPoints: List<Float> = remember(metric) {
        when {
            isTemperature -> listOf(
                19.5f, 20.0f, 18.5f, 21.0f, 25.5f, 21.5f, 19.0f, // Semana 1
                20.5f, 18.8f, 19.2f, 21.8f, 20.1f, 19.7f, 22.0f, // Semana 2
                18.2f, 20.8f, 21.4f, 26.0f, 21.9f, 19.3f, 20.0f  // Semana 3
            )
            isHumidity -> listOf(
                55.0f, 60.0f, 62.0f, 58.0f, 42.0f, 57.0f, 64.0f, // Semana 1
                66.0f, 53.0f, 61.0f, 68.0f, 59.0f, 65.0f, 52.0f, // Semana 2
                58.0f, 63.0f, 67.0f, 76.0f, 61.0f, 54.0f, 59.0f  // Semana 3
            )
            else -> listOf(
                5.8f, 6.1f, 6.0f, 6.3f, 7.2f, 6.2f, 5.9f, // Semana 1
                6.1f, 5.8f, 6.0f, 6.4f, 5.9f, 6.2f, 5.7f, // Semana 2
                5.8f, 6.1f, 6.3f, 4.8f, 6.0f, 5.9f, 6.1f  // Semana 3
            )
        }
    }

    val unit = when {
        isTemperature -> "°C"
        isHumidity -> "%"
        else -> "pH"
    }

    val idealRangeText = when {
        isTemperature -> "${controlState.minTemp} °C - ${controlState.maxTemp} °C"
        isHumidity -> "${controlState.minHumidity}% - ${controlState.maxHumidity}%"
        else -> "${controlState.minPh} - ${controlState.maxPh} pH"
    }

    val modelProducer = remember { CartesianChartModelProducer() }
    LaunchedEffect(dataPoints) {
        modelProducer.runTransaction {
            lineSeries {
                series(dataPoints)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(strings.historyTitle(localizedMetric)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = strings.back
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Date filters
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(onClick = { showFromDatePicker = true }) {
                    Icon(Icons.Default.DateRange, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (selectedFromDateMillis != null) {
                            formatDate(selectedFromDateMillis)
                        } else {
                            strings.fromDate
                        }
                    )
                }
                Text(" - ")
                OutlinedButton(onClick = { showToDatePicker = true }) {
                    Icon(Icons.Default.DateRange, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (selectedToDateMillis != null) {
                            formatDate(selectedToDateMillis)
                        } else {
                            strings.toDate
                        }
                    )
                }
            }

            // Summary Card
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = strings.summaryTitle(localizedMetric),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = strings.idealRange,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = idealRangeText,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = "Warning",
                            tint = Color(0xFFD32F2F),
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = strings.anomalyDetected,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFFD32F2F)
                        )
                    }
                }
            }

            // Vico Line Chart Container
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = strings.historyChartTitle(unit),
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    CartesianChartHost(
                        chart = rememberCartesianChart(
                            rememberLineCartesianLayer(),
                            startAxis = rememberStartAxis(),
                            bottomAxis = rememberBottomAxis()
                        ),
                        modelProducer = modelProducer,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(260.dp)
                    )
                }
            }
        }
    }

    if (showFromDatePicker) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = selectedFromDateMillis
        )
        DatePickerDialog(
            onDismissRequest = { showFromDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        selectedFromDateMillis = datePickerState.selectedDateMillis
                        showFromDatePicker = false
                    }
                ) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showFromDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    if (showToDatePicker) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = selectedToDateMillis
        )
        DatePickerDialog(
            onDismissRequest = { showToDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        selectedToDateMillis = datePickerState.selectedDateMillis
                        showToDatePicker = false
                    }
                ) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showToDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}
