package com.example.dealfinder_pc.viewmodel.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dealfinder_pc.data.repository.IDeseosRepository
import com.example.dealfinder_pc.data.repository.DeseosRepository
import com.example.dealfinder_pc.viewmodel.uistate.DeseoUIState
import com.example.dealfinder_pc.viewmodel.uistate.DeseosUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Locale

/**
 * ViewModel que maneja la lógica de la lista de deseos del usuario.
 * Permite cargar, recargar y eliminar juegos de la lista de deseos.
 *
 * @property repository Repositorio que maneja las operaciones de la lista de deseos.
 */
class DeseosViewModel(
    private val repository: IDeseosRepository = DeseosRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow(DeseosUIState())
    val uiState: StateFlow<DeseosUIState> = _uiState.asStateFlow()

    init {
        cargarDeseos()
    }
    
    /**
     * Fuerza la recarga de los datos de la lista de deseos desde el servidor.
     */
    fun recargarDatos() {
        cargarDeseos()
    }

    /**
     * Carga internamente la lista de deseos desde el repositorio y actualiza el estado de la UI,
     * transformando los datos de dominio al formato de presentación.
     */
    private fun cargarDeseos() {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            val result = repository.obtenerListaDeseos()
            
            if (result.isSuccess) {
                val dtoList = result.getOrDefault(emptyList())
                
                // Mapeamos Modelo de Dominio -> UIState
                val lista = dtoList.map { deseo ->
                    DeseoUIState(
                        id = deseo.id, 
                        titulo = deseo.titulo, 
                        precioRebajado = "$${deseo.mejorPrecioActual}", 
                        urlImagen = deseo.urlImagen
                    )
                }

                // Calculamos la nueva suma total de los precios
                val sumaTotal = lista.sumOf { deseo ->
                    deseo.precioRebajado.replace("$", "").toDoubleOrNull() ?: 0.0
                }
                
                // Formateamos la suma a dos decimales
                val sumaTotalFormateada = String.format(Locale.US, "%.2f", sumaTotal)

                _uiState.update {
                    it.copy(
                        juegosEnDeseos = lista,
                        precioTotalEstimado = "${lista.size} juegos · aprox. $$sumaTotalFormateada",
                        isLoading = false
                    )
                }
            } else {
                _uiState.update { it.copy(isLoading = false, errorMessage = "Error al cargar deseos") }
            }
        }
    }

    /**
     * Marca un juego de la lista de deseos como comprado.
     * Actualmente ejecuta el mismo flujo que borrar el juego de la lista.
     *
     * @param idJuego Identificador del juego.
     */
    fun marcarComoComprado(idJuego: String) {
        // En la realidad, esto actualizaría el presupuesto mensual y borraría o marcaría el juego en DB.
        eliminarJuego(idJuego)
    }

    /**
     * Elimina un juego de la lista de deseos y actualiza el estado visual inmediatamente.
     * Envía la petición al backend en segundo plano y revierte si hay fallo.
     *
     * @param idJuego Identificador del juego a eliminar.
     */
    fun eliminarJuego(idJuego: String) {
        val listaActualizada = _uiState.value.juegosEnDeseos.filter { it.id != idJuego }
        val juegoABorrar = _uiState.value.juegosEnDeseos.find { it.id == idJuego }
        
        // Calculamos la nueva suma total de los precios
        val sumaTotal = listaActualizada.sumOf { deseo ->
            // Quitamos el símbolo '$' para poder sumar los números
            deseo.precioRebajado.replace("$", "").toDoubleOrNull() ?: 0.0
        }
        
        // Formateamos la suma a dos decimales
        val sumaTotalFormateada = String.format(Locale.US, "%.2f", sumaTotal)

        // 1. Borramos el juego visualmente para que el usuario tenga respuesta inmediata
        _uiState.update {
            it.copy(
                juegosEnDeseos = listaActualizada,
                precioTotalEstimado = "${listaActualizada.size} juegos · aprox. $$sumaTotalFormateada"
            )
        }
        
        // 2. Comunicamos el borrado al servidor de Spring Boot usando toggleDeseos
        if (juegoABorrar != null) {
            viewModelScope.launch {
                val request = com.example.dealfinder_pc.modelo.DeseoRequestDTO(
                    gameId = juegoABorrar.id,
                    titulo = juegoABorrar.titulo,
                    thumbUrl = juegoABorrar.urlImagen,
                    precioReferencia = juegoABorrar.precioRebajado.replace("$", "").toDoubleOrNull() ?: 0.0
                )
                val result = repository.modificarDeseo(request)
                
                // Opcional: si fallara la API, aquí podríamos deshacer el borrado visual y volver a añadir el juego a la lista
                if (result.isFailure) {
                    recargarDatos()
                }
            }
        }
    }
}
