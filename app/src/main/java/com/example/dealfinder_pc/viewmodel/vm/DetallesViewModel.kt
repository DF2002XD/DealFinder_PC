package com.example.dealfinder_pc.viewmodel.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dealfinder_pc.data.repository.IDeseosRepository
import com.example.dealfinder_pc.data.repository.DeseosRepository
import com.example.dealfinder_pc.data.repository.IOfertasRepository
import com.example.dealfinder_pc.data.repository.OfertasRepository
import com.example.dealfinder_pc.modelo.DeseoRequestDTO
import com.example.dealfinder_pc.viewmodel.uistate.DetallesUIState
import com.example.dealfinder_pc.viewmodel.uistate.OfertaTiendaUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Locale

/**
 * ViewModel encargado de la lógica y presentación detallada de un juego en particular, 
 * junto con sus diferentes opciones de compra o comparativa en múltiples tiendas.
 *
 * @property repository Repositorio de ofertas para obtener los detalles e históricos de un juego específico.
 * @property deseosRepo Repositorio para la gestión de la lista de deseos.
 */
class DetallesViewModel(
    private val repository: IOfertasRepository = OfertasRepository(),
    private val deseosRepo: IDeseosRepository = DeseosRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow(DetallesUIState())
    val uiState: StateFlow<DetallesUIState> = _uiState.asStateFlow()

    /**
     * Pide los detalles completos del juego especificado al backend para su renderizado en la UI.
     * @param idOferta El identificador único del juego en el sistema u oferta (ej: el que devuelve CheapShark o el proxy).
     */
    fun cargarDetalles(idOferta: String) {
        _uiState.update { it.copy(isLoading = true, idOferta = idOferta, errorMessage = null) }

        viewModelScope.launch {
            val result = repository.obtenerDetallesJuego(idOferta)
            
            if (result.isSuccess) {
                val detalles = result.getOrNull()
                if (detalles != null) {
                    
                    // Como el backend ahora nos envía la fecha ya formateada o como queramos, 
                    // la pillamos directamente del original (aunque sea un 0L en el dominio)
                    // Para ser más rápidos y evitar crasheos si el backend cambia, pintamos el dato si está, o "--"
                    val pHistorico = detalles.minimoHistoricoPrecio
                    
                    // Buscamos cuál es el precio normal en la primera oferta (todos tienen el mismo precio normal del juego base)
                    val pNormal = detalles.ofertasTiendas.firstOrNull()?.precioNormal ?: 0.0

                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            tituloJuego = detalles.titulo,
                            urlImagen = detalles.urlImagen,
                            minimoHistoricoInfo = "Mínimo histórico", // Ya no calculamos la fecha a mano aquí
                            precioMinimoHistorico = "$$pHistorico",
                            precioNormal = "$$pNormal",
                            ofertasEnTiendas = detalles.ofertasTiendas.mapIndexed { index, tienda ->
                                OfertaTiendaUIState(
                                    nombreTienda = tienda.nombreTienda,
                                    precio = "$${tienda.precioActual}",
                                    descuentoTexto = if (tienda.descuentoPorcentaje > 0.0) "-${String.format(Locale.US, "%.0f", tienda.descuentoPorcentaje)}%" else null,
                                    // Consideramos la mejor oferta la primera de la lista (Cheapshark suele ordenarlas por precio)
                                    esLaMejor = index == 0,
                                    // URL generica para la tienda
                                    urlLogo = "https://www.cheapshark.com/img/stores/banners/${tienda.idTienda}.png",
                                    urlEnlace = tienda.enlace
                                )
                            },
                            isEnDeseos = detalles.estaEnDeseos 
                        )
                    }
                }
            } else {
                _uiState.update { it.copy(isLoading = false, errorMessage = "Error al cargar detalles") }
            }
        }
    }

    /**
     * Alterna la adición/eliminación del juego actual de la lista de deseos del usuario.
     * Lo actualiza inmediatamente de forma optimista en la interfaz, y luego notifica al servidor en segundo plano.
     */
    fun toggleDeseos() {
        val currentState = _uiState.value
        val gameId = currentState.idOferta
        if (gameId.isBlank()) return
        
        // Invertimos el estado (si estaba en deseos lo quitamos, si no estaba lo añadimos) visualmente de inmediato
        val nuevoEstado = !currentState.isEnDeseos 
        _uiState.update { it.copy(isEnDeseos = nuevoEstado) }
        
        viewModelScope.launch {
            val request = DeseoRequestDTO(
                gameId = gameId,
                titulo = currentState.tituloJuego,
                thumbUrl = currentState.urlImagen,
                // Le guardamos el mejor precio como referencia, quitándole el símbolo del dólar
                precioReferencia = currentState.ofertasEnTiendas.firstOrNull()?.precio?.replace("$", "")?.toDoubleOrNull() ?: 0.0
            )
            
            val result = deseosRepo.modificarDeseo(request)
            
            // Si hubo un error en la API, devolvemos el estado visual a como estaba antes
            // Si funciona correctamente, refrescamos los detalles desde el servidor para asegurarnos de que la base de datos y la pantalla muestran lo mismo
            if (result.isFailure) {
                _uiState.update { it.copy(isEnDeseos = currentState.isEnDeseos) }
            } else {
                cargarDetalles(gameId)
            }
        }
    }
}
