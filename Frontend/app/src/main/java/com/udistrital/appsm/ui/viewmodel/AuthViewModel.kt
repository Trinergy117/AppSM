package com.udistrital.appsm.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.udistrital.appsm.domain.model.User
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel para gestionar el estado de Autenticación (Login/Registro).
 * Esta versión tiene lógica "Mock" (de prueba) para simular llamadas a la API.
 */
class AuthViewModel : ViewModel() {

    // Estado interno
    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)

    // Estado expuesto a la vista (solo lectura)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            // Ponemos estado de carga
            _uiState.value = AuthUiState.Loading

            // Simular retardo de red (2 segundos)
            delay(2000)

            // Lógica "Mock" para probar la UI
            if (email.isNotBlank() && password == "123456") {
                val mockUser = User(
                    id = "usr_001",
                    name = "Admin Domo",
                    email = email,
                    token = "mock_token_abc123"
                )
                _uiState.value = AuthUiState.Success(mockUser)
            } else {
                _uiState.value = AuthUiState.Error("Credenciales incorrectas (Usa pass: 123456)")
            }
        }
    }

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            delay(2000)

            if (name.isNotBlank() && email.isNotBlank() && password.length >= 6) {
                val mockUser = User(
                    id = "usr_002",
                    name = name,
                    email = email,
                    token = "mock_token_xyz987"
                )
                _uiState.value = AuthUiState.Success(mockUser)
            } else {
                _uiState.value = AuthUiState.Error("Datos inválidos. La contraseña debe tener min 6 caracteres.")
            }
        }
    }

    // Limpiar el estado de error o éxito si la vista necesita reiniciarse
    fun resetState() {
        _uiState.value = AuthUiState.Idle
    }
}

// Estados posibles de la pantalla de Autenticación
sealed class AuthUiState {
    object Idle : AuthUiState()
    object Loading : AuthUiState()
    data class Success(val user: User) : AuthUiState()
    data class Error(val message: String) : AuthUiState()
}
