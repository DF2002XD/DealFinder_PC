package com.example.dealfinder_pc.viewmodel.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dealfinder_pc.data.repository.AuthRepository
import com.example.dealfinder_pc.data.repository.IAuthRepository
import com.example.dealfinder_pc.modelo.RestablecerRequestDTO
import com.example.dealfinder_pc.viewmodel.uistate.RestablecerContraUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel encargado de la pantalla final de restablecimiento de contraseña.
 * Solicita el código recibido en el correo y los datos de la nueva contraseña.
 *
 * @property authRepository Repositorio de autenticación.
 */
class RestablecerContraViewModel(
    private val authRepository: IAuthRepository = AuthRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(RestablecerContraUIState())
    val uiState: StateFlow<RestablecerContraUIState> = _uiState.asStateFlow()

    /**
     * Guarda el código de recuperación en el estado.
     * @param codigo El código recibido en el correo.
     */
    fun actualizarCodigo(codigo: String) {
        _uiState.update { it.copy(codigo = codigo, errorMessage = null) }
    }

    /**
     * Guarda la nueva contraseña introducida por el usuario.
     * @param contrasena Contraseña deseada.
     */
    fun actualizarNuevaContrasena(contrasena: String) {
        _uiState.update { it.copy(nuevaContrasena = contrasena, errorMessage = null) }
    }

    /**
     * Guarda la confirmación de la contraseña introducida por el usuario.
     * @param contrasena Repetición de la contraseña.
     */
    fun actualizarRepetirContrasena(contrasena: String) {
        _uiState.update { it.copy(repetirContrasena = contrasena, errorMessage = null) }
    }

    /**
     * Comprueba localmente el formato y coincidencia de las contraseñas para luego consumar
     * el cambio definitivo de contraseña contra el backend usando el token de recuperación.
     *
     * @param correoAsociado El correo introducido previamente.
     * @param onSuccess Callback en caso de éxito.
     */
    fun restablecerContrasena(correoAsociado: String, onSuccess: () -> Unit) {
        val state = _uiState.value

        if (state.codigo.isBlank()) {
            _uiState.update { it.copy(errorMessage = "El código no puede estar vacío") }
            return
        }

        if (state.nuevaContrasena.length < 6) {
            _uiState.update { it.copy(errorMessage = "La contraseña debe tener al menos 6 caracteres") }
            return
        }

        if (state.nuevaContrasena != state.repetirContrasena) {
            _uiState.update { it.copy(errorMessage = "Las contraseñas no coinciden") }
            return
        }

        _uiState.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            val result = authRepository.restablecerContrasenha(
                RestablecerRequestDTO(
                    correo = correoAsociado,
                    token = state.codigo,
                    nuevaContrasena = state.nuevaContrasena
                )
            )

            if (result.isSuccess) {
                _uiState.update { it.copy(isLoading = false, isSuccess = true) }
                onSuccess()
            } else {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = result.exceptionOrNull()?.message ?: "Error desconocido"
                    )
                }
            }
        }
    }
}
