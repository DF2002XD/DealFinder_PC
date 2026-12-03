package com.example.dealfinder_pc.viewmodel.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dealfinder_pc.data.repository.IUsuarioRepository
import com.example.dealfinder_pc.data.repository.UsuarioRepository
import com.example.dealfinder_pc.modelo.ActualizarPerfilRequestDTO
import com.example.dealfinder_pc.viewmodel.uistate.MonedaUIState
import com.example.dealfinder_pc.viewmodel.uistate.MonedasUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel que maneja la selección y guardado de la moneda preferida del usuario.
 *
 * @property repository Repositorio de usuario para actualizar las preferencias.
 */
class MonedaViewModel(
    private val repository: IUsuarioRepository = UsuarioRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow(
        MonedasUIState(
            monedasDisponibles = listOf(
                MonedaUIState("Dólar estadounidense", "USD"),
                MonedaUIState("Euro", "EUR"),
                MonedaUIState("Libra esterlina", "GBP"),
                MonedaUIState("Peso mexicano", "MXN"),
                MonedaUIState("Peso argentino", "ARS")
            ),
            monedaActual = "USD"
        )
    )
    val uiState: StateFlow<MonedasUIState> = _uiState.asStateFlow()

    /**
     * Selecciona una nueva moneda de forma local sin guardarla aún en el servidor.
     * @param codigoMoneda El código ISO de la moneda seleccionada (ej. "USD").
     */
    fun seleccionarMoneda(codigoMoneda: String) {
        _uiState.update { it.copy(monedaActual = codigoMoneda) }
    }

    /**
     * Envía la preferencia de moneda actual al servidor para guardarla.
     * @param onSuccess Callback que se ejecuta si la operación es exitosa.
     */
    fun guardarMoneda(onSuccess: () -> Unit) {
        _uiState.update { it.copy(isSaving = true) }
        viewModelScope.launch {
            val requestDto = ActualizarPerfilRequestDTO(
                correo = null,
                moneda = _uiState.value.monedaActual,
                avisosOfertas = null
            )
            
            val result = repository.actualizarPreferencias(requestDto)
            if (result.isSuccess) {
                _uiState.update { it.copy(isSaving = false) }
                onSuccess()
            } else {
                _uiState.update { it.copy(isSaving = false, errorMessage = "Error guardando moneda") }
            }
        }
    }
}
