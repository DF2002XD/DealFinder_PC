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
import com.example.dealfinder_pc.ui.theme.DealFinder_PCTheme
import com.example.dealfinder_pc.viewmodel.vm.MonedaViewModel
import com.example.dealfinder_pc.vista.misComponentes.PanelMoneda
import com.example.dealfinder_pc.vista.navegacion.LocalSnackbarHostState
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope

/**
 * Pantalla para la selección de la moneda de preferencia del usuario.
 * Muestra una lista de monedas disponibles y permite guardar la selección.
 *
 * @param modifier Modificador opcional para personalizar el diseño del contenedor.
 * @param viewModel El [MonedaViewModel] que maneja la lógica de selección y persistencia de la moneda.
 */
@Composable
fun PaginaMoneda(
    modifier: Modifier = Modifier,
    viewModel: MonedaViewModel = viewModel()
) {
    val snackbarHostState = LocalSnackbarHostState.current
    val coroutineScope = rememberCoroutineScope()
    val uiState by viewModel.uiState.collectAsState()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF191636)) // Fondo global retro
    ) {
        // El componente principal que tiene la lista de radios
        PanelMoneda(
            monedasDisponibles = uiState.monedasDisponibles,
            monedaActual = uiState.monedaActual,
            onMonedaSeleccionada = { nuevaMoneda -> 
                viewModel.seleccionarMoneda(nuevaMoneda) 
            },
            onGuardarClick = {
                viewModel.guardarMoneda(
                    onSuccess = {
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Moneda guardada con éxito")
                        }
                    }
                )
            }
        )
    }
}

@Preview
@Composable
fun PaginaMonedaPreview() {
    DealFinder_PCTheme {
        PaginaMoneda()
    }
}

