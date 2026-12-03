package com.example.dealfinder_pc.vista.paginas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.SavedStateHandle
import com.example.dealfinder_pc.ui.theme.DealFinder_PCTheme
import com.example.dealfinder_pc.viewmodel.vm.OfertasViewModel
import com.example.dealfinder_pc.vista.misComponentes.PanelOfertas

/**
 * Pantalla principal que muestra una lista de ofertas de juegos.
 * Permite buscar juegos por nombre, abrir la pantalla de filtros y navegar a los detalles de una oferta específica.
 * Maneja la recarga de datos al regresar de aplicar filtros.
 *
 * @param onNavigateToFiltros Callback para navegar a la pantalla de configuración de filtros.
 * @param onNavigateToDetalles Callback para navegar a los detalles de un juego. Recibe el identificador de la oferta.
 * @param modifier Modificador opcional para el contenedor principal de la pantalla.
 * @param viewModel El [OfertasViewModel] que gestiona el estado de las ofertas, búsqueda y paginación.
 * @param savedStateHandle Utilizado para recuperar parámetros de filtro devueltos al regresar a esta pantalla desde [PaginaFiltro].
 */
@Composable
fun PaginaOfertas(
    onNavigateToFiltros: () -> Unit, // Cuando el usuario pincha el botón "FILTROS"
    onNavigateToDetalles: (String) -> Unit, // Cuando el usuario pincha en un juego (le pasamos el ID)
    modifier: Modifier = Modifier,
    viewModel: OfertasViewModel = viewModel(),
    savedStateHandle: SavedStateHandle? = null
) {
    val uiState by viewModel.uiState.collectAsState()

    // Leer filtros de savedStateHandle si existen
    LaunchedEffect(savedStateHandle) {
        if (savedStateHandle != null) {
            val hasUpdates = savedStateHandle.keys().contains("precioMaximo") || savedStateHandle.keys().contains("ordenSeleccionado")
            if (hasUpdates) {
                val precioMaximo = savedStateHandle.get<String>("precioMaximo") ?: ""
                val soloGratis = savedStateHandle.get<Boolean>("soloGratis") ?: false
                val soloEnOferta = savedStateHandle.get<Boolean>("soloEnOferta") ?: false
                val ordenSeleccionado = savedStateHandle.get<String>("ordenSeleccionado") ?: ""
                val tiendasSeleccionadas = savedStateHandle.get<List<String>>("tiendasSeleccionadas") ?: emptyList()
                
                viewModel.aplicarFiltros(precioMaximo, soloGratis, soloEnOferta, ordenSeleccionado, tiendasSeleccionadas)
                
                savedStateHandle.remove<String>("precioMaximo")
                savedStateHandle.remove<Boolean>("soloGratis")
                savedStateHandle.remove<Boolean>("soloEnOferta")
                savedStateHandle.remove<String>("ordenSeleccionado")
                savedStateHandle.remove<List<String>>("tiendasSeleccionadas")
            }
        }
    }

    // Recargar ofertas siempre que entremos a la pestaña para no mostrar una pantalla vacía
    androidx.compose.runtime.LaunchedEffect(Unit) {
        viewModel.recargarDatos()
    }

    // Contenedor "tonto" para acoplarse al NavHost de la app principal
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF191636)) // Fondo retro
    ) {
        PanelOfertas(
            monedaActual = uiState.monedaActual,
            busquedaActual = uiState.busquedaActual,
            onBusquedaChange = { viewModel.buscarJuego(it) }, // Actualiza el texto de búsqueda y filtra
            onFiltrosClick = onNavigateToFiltros,
            textoFiltroActivo = uiState.textoFiltroActivo,
            ofertas = uiState.ofertas, // Le pasamos la lista ya gestionada por el ViewModel
            isLoading = uiState.isLoading,
            errorMessage = uiState.errorMessage,
            onOfertaClick = { idOferta -> 
                onNavigateToDetalles(idOferta) 
            },
            onLoadMore = {
                viewModel.cargarMasOfertas()
            }
        )
    }
}

@Preview
@Composable
fun PaginaOfertasPreview() {
    DealFinder_PCTheme {
        PaginaOfertas(
            onNavigateToFiltros = {},
            onNavigateToDetalles = {}
        )
    }
}

