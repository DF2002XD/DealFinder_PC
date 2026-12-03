package com.example.dealfinder_pc.vista.paginas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dealfinder_pc.ui.theme.DealFinder_PCTheme
import com.example.dealfinder_pc.viewmodel.vm.FiltrosViewModel
import com.example.dealfinder_pc.vista.misComponentes.PanelTiendasFavoritas
import com.example.dealfinder_pc.vista.navegacion.LocalSnackbarHostState
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope

/**
 * Pantalla para la selección y configuración de tiendas favoritas del usuario.
 * Presenta una lista de tiendas disponibles mediante casillas de verificación (checkboxes) y permite guardar las preferencias.
 *
 * @param modifier Modificador opcional para ajustar el diseño del contenedor.
 * @param viewModel El [FiltrosViewModel] utilizado para manejar el estado de las tiendas seleccionadas.
 */
@Composable
fun PaginaTienda(
    modifier: Modifier = Modifier,
    viewModel: FiltrosViewModel = viewModel()
) {
    val snackbarHostState = LocalSnackbarHostState.current
    val coroutineScope = rememberCoroutineScope()
    
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF191636)) // Fondo global retro
    ) {
        // La barra de arriba se ha ido al AppNavigation

        // El componente principal que tiene la lista de checkboxes
        PanelTiendasFavoritas(
            tiendasDisponibles = uiState.tiendasDisponibles,
            tiendasSeleccionadas = uiState.tiendasSeleccionadas,
            onTiendaToggle = { viewModel.toggleTienda(it) },
            onGuardarClick = {
                viewModel.guardarTiendasFavoritas(
                    onSuccess = {
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Tiendas guardadas")
                        }
                    }
                )
            }
        )
    }
}

@Preview
@Composable
fun PaginaTiendaPreview() {
    DealFinder_PCTheme {
        PaginaTienda()
    }
}

