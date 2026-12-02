package com.udistrital.appsm.ui.util

import com.udistrital.appsm.ui.viewmodel.AppLanguage

object AppStrings {

    fun get(language: AppLanguage): StringsDefinition {
        return when (language) {
            AppLanguage.ESPANOL -> SpanishStrings
            AppLanguage.ENGLISH -> EnglishStrings
        }
    }
}

interface StringsDefinition {
    // Navigation
    val navDashboard: String
    val navControls: String
    val navSettings: String

    // Login
    val loginTitle: String
    val loginEmail: String
    val loginPassword: String
    val loginButton: String
    val loginNoAccount: String

    // Register
    val registerTitle: String
    val registerName: String
    val registerEmail: String
    val registerPassword: String
    val registerConfirmPassword: String
    val registerButton: String
    val registerPassMismatch: String
    val registerAlreadyAccount: String

    // Dashboard
    val dashboardTitle: String
    val dashboardStatusHeader: String
    val metricTemperature: String
    val metricHumidity: String
    val metricPh: String
    val statusNormal: String
    val statusWarning: String
    val statusCritical: String
    val downloadReport: String

    // Control
    val controlTitle: String
    val climateThresholds: String
    val maxTempLabel: (Int) -> String
    val minHumidityLabel: (Int) -> String
    val manualActuators: String
    val waterPump1: String
    val ventilationFans: String
    val saveConfiguration: String
    val configSaved: String

    // Alerts
    val alertsTitle: String
    val alertCriticalBanner: String
    val recentAlerts: String
    val alertHighTemp: String
    val alertLowHumid: String
    val alertPumpActivated: String
    val alertSettings: String
    val enablePushNotifications: String
    val emailAlertsCritical: String
    val alertPreferencesSaved: String

    // History
    val historyTitle: (String) -> String
    val fromDate: String
    val toDate: String
    val summaryTitle: (String) -> String
    val idealRange: String
    val anomalyDetected: String
    val historyChartTitle: (String) -> String

    // Settings
    val settingsTitle: String
    val enableNotifications: String
    val languageLabel: String
    val languageChanged: String
    val back: String
}

private object SpanishStrings : StringsDefinition {
    override val navDashboard = "Panel"
    override val navControls = "Controles"
    override val navSettings = "Ajustes"

    override val loginTitle = "Iniciar Sesión"
    override val loginEmail = "Correo Electrónico"
    override val loginPassword = "Contraseña"
    override val loginButton = "Ingresar"
    override val loginNoAccount = "¿No tienes una cuenta? Regístrate"

    override val registerTitle = "Crear Cuenta"
    override val registerName = "Nombre Completo"
    override val registerEmail = "Correo Electrónico"
    override val registerPassword = "Contraseña"
    override val registerConfirmPassword = "Confirmar Contraseña"
    override val registerButton = "Crear Cuenta"
    override val registerPassMismatch = "Las contraseñas no coinciden"
    override val registerAlreadyAccount = "¿Ya tienes una cuenta? Inicia sesión"

    override val dashboardTitle = "Sistema de Monitoreo"
    override val dashboardStatusHeader = "Estado Actual"
    override val metricTemperature = "Temperatura"
    override val metricHumidity = "Humedad"
    override val metricPh = "Nivel de pH"
    override val statusNormal = "Normal"
    override val statusWarning = "Advertencia"
    override val statusCritical = "Crítico"
    override val downloadReport = "Descargar Reporte"

    override val controlTitle = "Controles del Sistema"
    override val climateThresholds = "Umbrales Climáticos"
    override val maxTempLabel: (Int) -> String = { temp -> "Temp. Máxima: $temp°C" }
    override val minHumidityLabel: (Int) -> String = { hum -> "Humedad Mínima: $hum%" }
    override val manualActuators = "Actuadores Manuales"
    override val waterPump1 = "Bomba de Agua 1"
    override val ventilationFans = "Ventiladores de Ventilación"
    override val saveConfiguration = "Guardar Configuración"
    override val configSaved = "Configuración guardada exitosamente"

    override val alertsTitle = "Alertas"
    override val alertCriticalBanner = "Crítico: ¡El nivel de pH del agua es muy alto!"
    override val recentAlerts = "Alertas Recientes"
    override val alertHighTemp = "Alta Temperatura del Agua (28°C) - hace 5 min"
    override val alertLowHumid = "Baja Humedad del Aire (35%) - hace 30 min"
    override val alertPumpActivated = "Bomba de Agua 1 activada - hace 1 hora"
    override val alertSettings = "Ajustes de Alertas"
    override val enablePushNotifications = "Habilitar Notificaciones Push"
    override val emailAlertsCritical = "Alertas por Correo para Incidentes Críticos"
    override val alertPreferencesSaved = "Preferencias de alertas guardadas"

    override val historyTitle: (String) -> String = { metric -> "Historial de $metric" }
    override val fromDate = "Desde"
    override val toDate = "Hasta"
    override val summaryTitle: (String) -> String = { metric -> "Resumen de $metric (3 Semanas)" }
    override val idealRange = "Rango Óptimo:"
    override val anomalyDetected = "Se detectaron 2 días fuera del rango óptimo."
    override val historyChartTitle: (String) -> String = { unit -> "Histórico de 21 Días ($unit)" }

    override val settingsTitle = "Ajustes"
    override val enableNotifications = "Habilitar Notificaciones"
    override val languageLabel = "Idioma"
    override val languageChanged = "Cambio de idioma aplicado (Español)"
    override val back = "Volver"
}

private object EnglishStrings : StringsDefinition {
    override val navDashboard = "Dashboard"
    override val navControls = "Controls"
    override val navSettings = "Settings"

    override val loginTitle = "Sign In"
    override val loginEmail = "Email Address"
    override val loginPassword = "Password"
    override val loginButton = "Sign In"
    override val loginNoAccount = "Don't have an account? Sign up"

    override val registerTitle = "Create Account"
    override val registerName = "Full Name"
    override val registerEmail = "Email Address"
    override val registerPassword = "Password"
    override val registerConfirmPassword = "Confirm Password"
    override val registerButton = "Create Account"
    override val registerPassMismatch = "Passwords do not match"
    override val registerAlreadyAccount = "Already have an account? Sign in"

    override val dashboardTitle = "Monitoring System"
    override val dashboardStatusHeader = "Current Status"
    override val metricTemperature = "Temperature"
    override val metricHumidity = "Humidity"
    override val metricPh = "pH Level"
    override val statusNormal = "Normal"
    override val statusWarning = "Warning"
    override val statusCritical = "Critical"
    override val downloadReport = "Download Report"

    override val controlTitle = "System Controls"
    override val climateThresholds = "Climate Thresholds"
    override val maxTempLabel: (Int) -> String = { temp -> "Max Temp: $temp°C" }
    override val minHumidityLabel: (Int) -> String = { hum -> "Min Humidity: $hum%" }
    override val manualActuators = "Manual Actuators"
    override val waterPump1 = "Water Pump 1"
    override val ventilationFans = "Ventilation Fans"
    override val saveConfiguration = "Save Configuration"
    override val configSaved = "Configuration saved successfully"

    override val alertsTitle = "Alerts"
    override val alertCriticalBanner = "Critical: Water pH level is too high!"
    override val recentAlerts = "Recent Alerts"
    override val alertHighTemp = "High Water Temperature (28°C) - 5 min ago"
    override val alertLowHumid = "Low Air Humidity (35%) - 30 min ago"
    override val alertPumpActivated = "Water Pump 1 activated - 1 hour ago"
    override val alertSettings = "Alert Settings"
    override val enablePushNotifications = "Enable Push Notifications"
    override val emailAlertsCritical = "Email Alerts for Critical Issues"
    override val alertPreferencesSaved = "Alert preferences saved"

    override val historyTitle: (String) -> String = { metric -> "$metric History" }
    override val fromDate = "From Date"
    override val toDate = "To Date"
    override val summaryTitle: (String) -> String = { metric -> "$metric Summary (3 Weeks)" }
    override val idealRange = "Ideal Range:"
    override val anomalyDetected = "2 days detected out of optimal range."
    override val historyChartTitle: (String) -> String = { unit -> "21-Day History ($unit)" }

    override val settingsTitle = "Settings"
    override val enableNotifications = "Enable Notifications"
    override val languageLabel = "Language"
    override val languageChanged = "Language change applied (English)"
    override val back = "Back"
}
