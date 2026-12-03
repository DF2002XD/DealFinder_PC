package com.example.dealfinder_pc.vista.paginas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.dealfinder_pc.viewmodel.uistate.OfertasUIState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dealfinder_pc.ui.theme.DealFinder_PCTheme
import com.example.dealfinder_pc.viewmodel.vm.FiltrosViewModel
import com.example.dealfinder_pc.vista.misComponentes.PanelFiltros

/**
 * Pantalla que permite al usuario configurar los filtros de búsqueda para las ofertas de juegos.
 * Incluye filtros por precio máximo, juegos gratuitos, juegos en oferta, tiendas y orden de resultados.
 *
 * @param onNavigateBack Callback que se invoca al aplicar los filtros para regresar a la pantalla anterior. Recibe los parámetros configurados: precio máximo, solo gratis, solo oferta, orden y tiendas.
 * @param modifier Modificador opcional para el contenedor principal.
 * @param viewModel El [FiltrosViewModel] encargado de manejar y guardar el estado de los filtros.
 * @param ofertasUiState El estado actual de las ofertas para inicializar los controles de filtro con los valores ya aplicados.
 */
@Composable
fun PaginaFiltro(
    onNavigateBack: (String, Boolean, Boolean, String, List<String>) -> Unit, // Para volver a Ofertas al darle a Aplicar
    modifier: Modifier = Modifier,
    viewModel: FiltrosViewModel = viewModel(),
    ofertasUiState: OfertasUIState? = null
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        if (ofertasUiState != null) {
            viewModel.inicializarFiltros(
                precioMaximo = ofertasUiState.precioMaximoActual,
                soloGratis = ofertasUiState.soloGratisActual,
                soloEnOferta = ofertasUiState.soloEnOfertaActual,
                ordenSeleccionado = ofertasUiState.ordenSeleccionadoActual,
                tiendasSeleccionadas = ofertasUiState.tiendasSeleccionadasActuales
            )
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF191636)) // Tu fondo retro
    ) {
        PanelFiltros(
            ordenSeleccionado = uiState.ordenSeleccionado,
            onOrdenSeleccionado = { viewModel.actualizarOrden(it) },
            tiendasDisponibles = uiState.tiendasDisponibles,
            tiendasSeleccionadas = uiState.tiendasSeleccionadas,
            onTiendaToggle = { viewModel.toggleTienda(it) },
            precioMaximo = uiState.precioMaximo,
            onPrecioMaximoChange = { viewModel.actualizarPrecioMaximo(it) },
            monedaTexto = "USD",
            soloGratis = uiState.soloGratis,
            onSoloGratisChange = { viewModel.toggleSoloGratis(it) },
            soloEnOferta = uiState.soloEnOferta,
            onSoloEnOfertaChange = { viewModel.toggleSoloEnOferta(it) },
            onLimpiarClick = { viewModel.limpiarFiltros() },
            onAplicarClick = {
                // Guarda las tiendas favoritas y luego vuelve
                viewModel.guardarTiendasFavoritas(onSuccess = {
                    onNavigateBack(
                        uiState.precioMaximo,
                        uiState.soloGratis,
                        uiState.soloEnOferta,
                        uiState.ordenSeleccionado,
                        uiState.tiendasSeleccionadas
                    )
                })
            }
        )
    }
}

@Preview
@Composable
fun PaginaFiltroPreview() {
    DealFinder_PCTheme {
        PaginaFiltro(
            onNavigateBack = { _, _, _, _, _ -> }
        )
    }
}

