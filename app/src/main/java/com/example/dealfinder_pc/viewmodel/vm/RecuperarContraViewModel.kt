package com.example.dealfinder_pc.viewmodel.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dealfinder_pc.data.repository.IAuthRepository
import com.example.dealfinder_pc.data.repository.AuthRepository
import com.example.dealfinder_pc.viewmodel.uistate.RecuperarContraUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel encargado del primer paso en el flujo de recuperación de contraseña olvidada.
 * Envía una solicitud de recuperación a un correo electrónico para que reciba un código de verificación.
 *
 * @property repository Repositorio de autenticación encargado del restablecimiento.
 */
class RecuperarContraViewModel(
    private val repository: IAuthRepository = AuthRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow(RecuperarContraUIState())
    val uiState: StateFlow<RecuperarContraUIState> = _uiState.asStateFlow()

    /**
     * Actualiza el valor del correo en el estado (UI).
     * @param correo El correo tecleado por el usuario.
     */
    fun actualizarCorreo(correo: String) {
        _uiState.update { it.copy(correo = correo, errorMessage = null) }
    }

    /**
     * Valida el formato del correo y realiza la petición al backend para iniciar la recuperación.
     * @param onSuccess Callback ejecutado si la solicitud se envía correctamente al servidor.
     */
    fun enviarCorreoRecuperacion(onSuccess: () -> Unit) {
        val state = _uiState.value
        if (state.correo.isBlank() || !state.correo.contains("@")) {
            _uiState.update { it.copy(errorMessage = "Introduce un correo electrónico válido") }
            return
        }

        _uiState.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            val result = repository.recuperarContrasenha(state.correo)
            
            if (result.isSuccess) {
                _uiState.update { it.copy(isLoading = false, isSuccess = true) }
                onSuccess()
            } else {
                _uiState.update { 
                    it.copy(
                        isLoading = false, 
                        errorMessage = result.exceptionOrNull()?.message ?: "Error enviando correo"
                    ) 
                }
            }
        }
    }
}
