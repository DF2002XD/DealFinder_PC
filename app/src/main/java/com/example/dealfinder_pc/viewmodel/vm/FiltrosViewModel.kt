package com.example.dealfinder_pc.viewmodel.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dealfinder_pc.data.repository.IUsuarioRepository
import com.example.dealfinder_pc.data.repository.UsuarioRepository
import com.example.dealfinder_pc.data.repository.IOfertasRepository
import com.example.dealfinder_pc.data.repository.OfertasRepository
import com.example.dealfinder_pc.modelo.ActualizarPerfilRequestDTO
import com.example.dealfinder_pc.viewmodel.uistate.FiltrosUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel que gestiona el estado de los filtros y criterios de ordenamiento para las búsquedas.
 * Se encarga de cargar las tiendas disponibles del backend y cruzar esa información con las tiendas favoritas.
 *
 * @property usuarioRepository Repositorio para acceder y actualizar las preferencias del usuario.
 * @property ofertasRepository Repositorio para acceder al listado de tiendas disponibles.
 */
class FiltrosViewModel(
    private val usuarioRepository: IUsuarioRepository = UsuarioRepository(),
    private val ofertasRepository: IOfertasRepository = OfertasRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow(
        FiltrosUIState(
            tiendasDisponibles = emptyList(),
            tiendasSeleccionadas = emptyList() // Hacemos que ninguna esté marcada por defecto hasta que cargue
        )
    )
    val uiState: StateFlow<FiltrosUIState> = _uiState.asStateFlow()

    init {
        cargarTiendasGuardadas()
        cargarTiendasDisponibles()
    }

    /**
     * Carga el listado general de tiendas disponibles para filtrar.
     */
    private fun cargarTiendasDisponibles() {
        viewModelScope.launch {
            val result = ofertasRepository.obtenerTiendas()
            if (result.isSuccess) {
                val tiendas = result.getOrNull() ?: emptyList()
                _uiState.update { it.copy(tiendasDisponibles = tiendas.map { t -> t.nombre }) }
            }
        }
    }

    /**
     * Carga las tiendas favoritas guardadas por el usuario en su perfil.
     */
    private fun cargarTiendasGuardadas() {
        viewModelScope.launch {
            val result = usuarioRepository.obtenerPerfil()
            if (result.isSuccess) {
                val usuario = result.getOrNull()
                if (usuario != null) {
                    _uiState.update { it.copy(tiendasSeleccionadas = usuario.tiendasPreferidas) }
                }
            }
        }
    }

    /**
     * Actualiza el criterio de ordenamiento en el estado.
     * @param orden La opción seleccionada (ej: "Mejor Oferta Primero", "Menor Precio").
     */
    fun actualizarOrden(orden: String) {
        _uiState.update { it.copy(ordenSeleccionado = orden) }
    }

    /**
     * Añade o elimina una tienda de la lista de tiendas seleccionadas localmente en el filtro.
     * @param tienda El nombre de la tienda a alternar.
     */
    fun toggleTienda(tienda: String) {
        _uiState.update { state ->
            val nuevasTiendas = if (state.tiendasSeleccionadas.contains(tienda)) {
                state.tiendasSeleccionadas - tienda
            } else {
                state.tiendasSeleccionadas + tienda
            }
            state.copy(tiendasSeleccionadas = nuevasTiendas)
        }
    }

    /**
     * Inicializa o sincroniza los valores de los filtros desde el estado general (OfertasUIState).
     * @param precioMaximo Precio máximo actual configurado.
     * @param soloGratis Estado actual del filtro "solo gratis".
     * @param soloEnOferta Estado actual del filtro "solo en oferta".
     * @param ordenSeleccionado Criterio de orden seleccionado.
     * @param tiendasSeleccionadas Lista de tiendas actualmente filtradas.
     */
    fun inicializarFiltros(precioMaximo: String, soloGratis: Boolean, soloEnOferta: Boolean, ordenSeleccionado: String, tiendasSeleccionadas: List<String>) {
        _uiState.update {
            it.copy(
                precioMaximo = precioMaximo,
                soloGratis = soloGratis,
                soloEnOferta = soloEnOferta,
                ordenSeleccionado = ordenSeleccionado,
                tiendasSeleccionadas = tiendasSeleccionadas.ifEmpty { it.tiendasSeleccionadas } // Conservar las del repo si vienen vacías
            )
        }
    }

    /**
     * Actualiza el valor del precio máximo ingresado por el usuario.
     * @param precio Texto que representa el precio máximo.
     */
    fun actualizarPrecioMaximo(precio: String) {
        _uiState.update { it.copy(precioMaximo = precio) }
    }

    /**
     * Alterna la opción de mostrar únicamente juegos gratuitos.
     * @param activo `true` si se quiere filtrar solo juegos gratis.
     */
    fun toggleSoloGratis(activo: Boolean) {
        _uiState.update { it.copy(soloGratis = activo) }
    }

    /**
     * Alterna la opción de mostrar únicamente juegos que se encuentren en oferta actualmente.
     * @param activo `true` si se quiere ver únicamente los que tienen un descuento aplicado.
     */
    fun toggleSoloEnOferta(activo: Boolean) {
        _uiState.update { it.copy(soloEnOferta = activo) }
    }

    /**
     * Limpia todos los filtros (precio, opciones de gratis/oferta y orden)
     * y restaura las tiendas seleccionadas según el perfil del usuario.
     */
    fun limpiarFiltros() {
        // Al limpiar, restauramos las tiendas guardadas en el perfil para que no se desmarquen
        cargarTiendasGuardadas()
        
        _uiState.update {
            it.copy(
                ordenSeleccionado = "",
                precioMaximo = "",
                soloGratis = false,
                soloEnOferta = false
            )
        }
    }

    /**
     * Envía al servidor la lista actual de tiendas seleccionadas para establecerlas como favoritas en el perfil del usuario.
     * @param onSuccess Callback que se ejecuta cuando el servidor confirma el guardado.
     */
    fun guardarTiendasFavoritas(onSuccess: () -> Unit) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            val requestDto = ActualizarPerfilRequestDTO(
                correo = null,
                moneda = null,
                avisosOfertas = null,
                tiendasPreferidas = _uiState.value.tiendasSeleccionadas // Mandamos las que hemos marcado
            )
            val result = usuarioRepository.actualizarPreferencias(requestDto)
            
            if (result.isSuccess) {
                _uiState.update { it.copy(isLoading = false) }
                onSuccess()
            } else {
                _uiState.update { it.copy(isLoading = false) } // Opcionalmente mostrar un mensaje de error
            }
        }
    }
}
