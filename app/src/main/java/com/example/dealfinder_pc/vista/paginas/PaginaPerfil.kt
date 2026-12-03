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
import com.example.dealfinder_pc.ui.theme.DealFinder_PCTheme
import com.example.dealfinder_pc.viewmodel.vm.PerfilViewModel
import com.example.dealfinder_pc.vista.misComponentes.TarjetaPerfil

/**
 * Pantalla que muestra el perfil del usuario con opciones para navegar a diferentes ajustes.
 * Incluye acceso a la gestión de cuenta, presupuesto, moneda, tiendas favoritas, así como la opción de activar avisos y cerrar sesión.
 *
 * @param onNavigateToCuenta Callback para navegar a la pantalla de configuración de cuenta.
 * @param onNavigateToPresupuesto Callback para navegar a la pantalla de configuración de presupuesto.
 * @param onNavigateToMoneda Callback para navegar a la pantalla de selección de moneda.
 * @param onNavigateToTiendas Callback para navegar a la pantalla de selección de tiendas favoritas.
 * @param onCerrarSesionClick Callback que se ejecuta al presionar el botón de cerrar sesión.
 * @param modifier Modificador opcional para el diseño de la pantalla.
 * @param viewModel El [PerfilViewModel] encargado de cargar y actualizar los datos del perfil del usuario.
 */
@Composable
fun PaginaPerfil(
    onNavigateToCuenta: () -> Unit,
    onNavigateToPresupuesto: () -> Unit,
    onNavigateToMoneda: () -> Unit,
    onNavigateToTiendas: () -> Unit,
    onCerrarSesionClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: PerfilViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    // Cada vez que la pantalla de perfil entra en composición (nos movemos a ella), recargamos los datos
    LaunchedEffect(Unit) {
        viewModel.recargarDatos()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF191636)) // Fondo global retro
    ) {
        TarjetaPerfil(
            perfilData = uiState,
            onCuentaClick = onNavigateToCuenta,
            onPresupuestoClick = onNavigateToPresupuesto,
            onMonedaClick = onNavigateToMoneda,
            onTiendasClick = onNavigateToTiendas,
            onAvisosToggle = { viewModel.toggleAvisos(!uiState.avisosActivados) },
            onCerrarSesionClick = {
                viewModel.cerrarSesionLocal()
                onCerrarSesionClick()
            }
        )
    }
}

@Preview
@Composable
fun PaginaPerfilPreview() {
    DealFinder_PCTheme {
        PaginaPerfil(
            onNavigateToCuenta = {},
            onNavigateToPresupuesto = {},
            onNavigateToMoneda = {},
            onNavigateToTiendas = {},
            onCerrarSesionClick = {}
        )
    }
}

