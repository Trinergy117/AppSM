package com.udistrital.appsm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.udistrital.appsm.ui.navigation.AppNavigation
import com.udistrital.appsm.ui.theme.AppSMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppSMTheme {
                // Removido el Scaffold que generaba doble padding en las demás pantallas
                AppNavigation()
            }
        }
    }
}
