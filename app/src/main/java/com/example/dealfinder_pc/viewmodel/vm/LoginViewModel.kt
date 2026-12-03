package com.example.dealfinder_pc.viewmodel.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dealfinder_pc.data.repository.IAuthRepository
import com.example.dealfinder_pc.data.repository.AuthRepository
import com.example.dealfinder_pc.modelo.LoginRequestDTO
import com.example.dealfinder_pc.viewmodel.uistate.LoginUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel que maneja la lógica de inicio de sesión de la aplicación.
 * Administra el estado de la pantalla de login, validaciones y la comunicación con el repositorio de autenticación.
 *
 * @property repository Repositorio para operaciones de autenticación.
 */
class LoginViewModel(
    private val repository: IAuthRepository = AuthRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUIState())
    val uiState: StateFlow<LoginUIState> = _uiState.asStateFlow()

    /**
     * Actualiza el correo electrónico en el estado actual.
     * @param correo Correo electrónico ingresado por el usuario.
     */
    fun actualizarCorreo(correo: String) {
        _uiState.update { it.copy(correo = correo, errorMessage = null) }
    }

    /**
     * Actualiza la contraseña en el estado actual.
     * @param contrasenha Contraseña ingresada por el usuario.
     */
    fun actualizarContrasenha(contrasenha: String) {
        _uiState.update { it.copy(contrasenha = contrasenha, errorMessage = null) }
    }

    /**
     * Alterna la opción de mantener la sesión iniciada.
     * @param keepLogged Estado de la casilla de verificación.
     */
    fun toggleKeepLogged(keepLogged: Boolean) {
        _uiState.update { it.copy(keepLogged = keepLogged) }
    }

    /**
     * Intenta iniciar sesión con los datos actuales del estado.
     * Realiza validaciones previas de campos vacíos y formato de correo.
     * @param onSuccess Callback que se ejecuta si el inicio de sesión es exitoso.
     */
    fun iniciarSesion(onSuccess: () -> Unit) {
        val actualState = _uiState.value

        if (actualState.correo.isBlank() || actualState.contrasenha.isBlank()) {
            _uiState.update { it.copy(errorMessage = "Por favor, completa todos los campos.") }
            return
        }
        
        // Validación de formato de correo electrónico
        val emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$".toRegex()
        if (!actualState.correo.matches(emailRegex)) {
            _uiState.update { it.copy(errorMessage = "Formato de correo electrónico inválido") }
            return
        }

        _uiState.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            val request = LoginRequestDTO(
                // Al iniciar sesión, siempre enviamos el correo en minúsculas 
                // eliminando posibles espacios extra generados por el teclado del móvil.
                correo = actualState.correo.trim().lowercase(),
                contrasena = actualState.contrasenha,
                mantenerSesion = actualState.keepLogged
            )
            val result = repository.iniciarSesion(request)
            
            if (result.isSuccess) {
                _uiState.update { it.copy(isLoading = false) }
                onSuccess()
            } else {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Correo o contraseña incorrectos."
                    )
                }
            }
        }
    }
}
