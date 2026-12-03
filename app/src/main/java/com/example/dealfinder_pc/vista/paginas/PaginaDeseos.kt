package com.example.dealfinder_pc.vista.paginas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dealfinder_pc.ui.theme.DealFinder_PCTheme
import com.example.dealfinder_pc.viewmodel.vm.DeseosViewModel
import com.example.dealfinder_pc.vista.misComponentes.TarjetaDeseos

/**
 * Pantalla que muestra la lista de juegos deseados por el usuario.
 * Permite visualizar el precio estimado total, eliminar juegos de la lista o marcarlos como comprados.
 *
 * @param onDeseoClick Callback que se ejecuta al hacer clic en un juego para ver sus detalles. Recibe el identificador del juego.
 * @param modifier Modificador opcional para el contenedor de la pantalla.
 * @param viewModel El [DeseosViewModel] que provee el estado y las operaciones sobre la lista de deseos.
 */
@Composable
fun PaginaDeseos(
    onDeseoClick: (String) -> Unit, // Por si quieres ver los detalles del juego
    modifier: Modifier = Modifier,
    viewModel: DeseosViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    // Cada vez que entremos a la pestaña "Lista de deseos", le decimos al ViewModel que descargue la lista actualizada de la API
    LaunchedEffect(Unit) {
        viewModel.recargarDatos()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF191636)) // Fondo global retro
    ) {
        TarjetaDeseos(
            juegosEnDeseos = uiState.juegosEnDeseos,
            resumenTexto = uiState.precioTotalEstimado,
            onDeseoClick = onDeseoClick,
            onBotonComprarClick = { id ->
                viewModel.marcarComoComprado(id)
            },
            onEliminarClick = { id ->
                viewModel.eliminarJuego(id)
            }
        )
    }
}

@Preview
@Composable
fun PaginaDeseosPreview() {
    DealFinder_PCTheme {
        PaginaDeseos(
            onDeseoClick = {}
        )
    }
}

