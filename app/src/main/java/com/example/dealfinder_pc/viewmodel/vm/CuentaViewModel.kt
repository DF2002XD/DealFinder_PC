package com.example.dealfinder_pc.viewmodel.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dealfinder_pc.data.repository.IUsuarioRepository
import com.example.dealfinder_pc.data.repository.UsuarioRepository
import com.example.dealfinder_pc.viewmodel.uistate.CuentaUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CuentaViewModel(
    private val repository: IUsuarioRepository = UsuarioRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow(CuentaUIState(nombreUsuario = "", correo = ""))
    val uiState: StateFlow<CuentaUIState> = _uiState.asStateFlow()

    fun cambiarCorreo(nuevoCorreo: String, onSuccess: () -> Unit) {
        if (nuevoCorreo.isBlank() || !nuevoCorreo.contains("@")) {
            _uiState.update { it.copy(errorMessage = "El correo no es válido") }
            return
        }

        _uiState.update { it.copy(errorMessage = null) }

        viewModelScope.launch {
            val result = repository.cambiarCorreo(nuevoCorreo)
            if (result.isSuccess) {
                _uiState.update { it.copy(correo = nuevoCorreo, errorMessage = null) }
                onSuccess()
            } else {
                _uiState.update { it.copy(errorMessage = "Error al cambiar el correo") }
            }
        }
    }

    fun cambiarContrasenha(actual: String, nueva: String, repeticion: String, onSuccess: () -> Unit) {
        if (actual.isBlank() || nueva.isBlank() || repeticion.isBlank()) {
            _uiState.update { it.copy(errorMessage = "Rellena todos los campos de contraseña") }
            return
        }
        if (nueva.length < 8) {
            _uiState.update { it.copy(errorMessage = "La nueva contraseña debe tener al menos 8 caracteres") }
            return
        }
        if (nueva != repeticion) {
            _uiState.update { it.copy(errorMessage = "Las contraseñas nuevas no coinciden") }
            return
        }

        _uiState.update { it.copy(isCambiandoContrasenha = true, errorMessage = null) }

        viewModelScope.launch {
            val result = repository.cambiarContrasenha(actual, nueva)
            if (result.isSuccess) {
                _uiState.update { it.copy(isCambiandoContrasenha = false) }
                onSuccess()
            } else {
                _uiState.update { it.copy(isCambiandoContrasenha = false, errorMessage = result.exceptionOrNull()?.message ?: "Error al cambiar la contraseña") }
            }
        }
    }
}
