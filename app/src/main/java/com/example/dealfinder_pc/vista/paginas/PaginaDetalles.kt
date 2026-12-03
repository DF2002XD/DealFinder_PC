package com.example.dealfinder_pc.vista.paginas

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dealfinder_pc.ui.theme.DealFinder_PCTheme
import com.example.dealfinder_pc.viewmodel.vm.DetallesViewModel
import com.example.dealfinder_pc.viewmodel.uistate.OfertaTiendaUIState
import com.example.dealfinder_pc.vista.misComponentes.PanelDetalles

/**
 * Pantalla que muestra los detalles detallados de un juego y sus ofertas en diversas tiendas.
 * Incluye información como el precio mínimo histórico, imagen de portada y opciones para agregar a deseos.
 *
 * @param idOferta Identificador único del juego o de la oferta a consultar.
 * @param modifier Modificador opcional para personalizar el diseño.
 * @param onVolver Callback ejecutado al presionar un botón de volver (en caso de haber TopBar).
 * @param onTiendaClick Callback que se dispara al pulsar sobre una oferta específica en una tienda. Recibe el estado de la oferta seleccionada.
 * @param viewModel El [DetallesViewModel] encargado de cargar la información del juego.
 */
@Composable
fun PaginaDetalles(
    idOferta: String,
    modifier: Modifier = Modifier,
    onVolver: () -> Unit = {},
    onTiendaClick: (OfertaTiendaUIState) -> Unit = {},
    viewModel: DetallesViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(idOferta) {
        viewModel.cargarDetalles(idOferta)
    }

    // Llamada al componente visual puro
    PanelDetalles(
        tituloJuego = uiState.tituloJuego,
        urlImagen = uiState.urlImagen,
        minimoHistoricoInfo = uiState.minimoHistoricoInfo,
        precioMinimoHistorico = uiState.precioMinimoHistorico,
        precioNormal = uiState.precioNormal,
        ofertasEnTiendas = uiState.ofertasEnTiendas,
        isEnDeseos = uiState.isEnDeseos,
        onTiendaClick = onTiendaClick,
        onAgregarDeseosClick = {
            viewModel.toggleDeseos()
        },
        modifier = modifier.fillMaxSize()
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF191636)
@Composable
fun PaginaDetallesPreview() {
    DealFinder_PCTheme {
        PaginaDetalles(
            idOferta = "demo-123"
        )
    }
}
