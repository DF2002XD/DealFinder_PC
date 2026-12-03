package com.example.dealfinder_pc.viewmodel.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dealfinder_pc.data.repository.IUsuarioRepository
import com.example.dealfinder_pc.data.repository.UsuarioRepository
import com.example.dealfinder_pc.modelo.ActualizarPerfilRequestDTO
import com.example.dealfinder_pc.viewmodel.uistate.PerfilUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel encargado de la lógica y presentación del Perfil del usuario.
 * Carga los datos de usuario y permite la modificación de alertas u otras preferencias.
 *
 * @property repository Repositorio de usuario para consultar y actualizar datos del perfil.
 */
class PerfilViewModel(
    private val repository: IUsuarioRepository = UsuarioRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow(PerfilUIState())
    val uiState: StateFlow<PerfilUIState> = _uiState.asStateFlow()

    init {
        cargarDatosUsuario()
    }

    /**
     * Fuerza la recarga de los datos de usuario desde el servidor.
     */
    fun recargarDatos() {
        cargarDatosUsuario()
    }

    /**
     * Carga internamente los datos del usuario utilizando el repositorio y actualiza el estado (UIState).
     */
    private fun cargarDatosUsuario() {
        println("PerfilViewModel: cargarDatosUsuario() INICIADO")
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            val result = repository.obtenerPerfil()
            
            if (result.isSuccess) {
                val dto = result.getOrThrow()
                println("PerfilViewModel: Perfil obtenido correctamente -> $dto")
                _uiState.update {
                    it.copy(
                        nombreUsuario = dto.nombreUsuario,
                        correoUsuario = dto.correo,
                        presupuestoTexto = "$45.00 / $${dto.presupuestoMensual ?: 0.0} ${dto.monedaPreferida}", 
                        monedaActual = dto.monedaPreferida,
                        tiendasTexto = "${dto.tiendasPreferidas.size} tiendas",
                        avisosActivados = dto.alertasActivadas,
                        isLoading = false
                    )
                }
                println("PerfilViewModel: _uiState actualizado -> ${_uiState.value}")
            } else {
                println("PerfilViewModel: Error al obtener perfil -> ${result.exceptionOrNull()}")
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    /**
     * Activa o desactiva las alertas/avisos de ofertas y envía el cambio al servidor.
     * @param activo `true` para activar las notificaciones, `false` para desactivarlas.
     */
    fun toggleAvisos(activo: Boolean) {
        println("PerfilViewModel: toggleAvisos($activo)")
        _uiState.update { it.copy(avisosActivados = activo) }
        viewModelScope.launch {
            val request = ActualizarPerfilRequestDTO(
                correo = null,
                moneda = null,
                avisosOfertas = activo
            )
            val result = repository.actualizarPreferencias(request)
            println("PerfilViewModel: resultado de actualizarPreferencias -> $result")
        }
    }

    /**
     * Cierra la sesión del usuario limpiando el token local en la memoria y persistencia (SharedPreferences).
     */
    fun cerrarSesionLocal() {
        // Al cerrar sesión, limpiamos el token de la memoria RAM y de persistencia local
        com.example.dealfinder_pc.data.retrofit.network.NetworkModule.authToken = null
        com.example.dealfinder_pc.TokenManager.clearToken()
    }
}
