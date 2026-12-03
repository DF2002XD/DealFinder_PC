package com.example.dealfinder_pc.vista.paginas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dealfinder_pc.ui.theme.DealFinder_PCTheme
import com.example.dealfinder_pc.viewmodel.vm.CuentaViewModel
import com.example.dealfinder_pc.vista.misComponentes.PanelCuenta
import com.example.dealfinder_pc.vista.navegacion.LocalSnackbarHostState
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope

/**
 * Pantalla que permite al usuario gestionar su cuenta.
 * Incluye opciones para actualizar el correo electrónico y cambiar la contraseña actual.
 *
 * @param onRecuperarContrasenhaClick Callback que se ejecuta cuando el usuario desea recuperar/restablecer su contraseña desde fuera de sesión o al olvidar la actual.
 * @param modifier Modificador opcional para ajustar el diseño del contenedor.
 * @param viewModel El [CuentaViewModel] que maneja la lógica de actualización de los datos del usuario.
 */
@Composable
fun PaginaCuenta(
    onRecuperarContrasenhaClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CuentaViewModel = viewModel()
) {
    val snackbarHostState = LocalSnackbarHostState.current
    val coroutineScope = rememberCoroutineScope()
    
    val uiState by viewModel.uiState.collectAsState()
    var inputCorreo by remember { mutableStateOf("") }
    var inputContrasenhaActual by remember { mutableStateOf("") }
    var inputContrasenhaNueva by remember { mutableStateOf("") }
    var inputRepeticion by remember { mutableStateOf("") }

    // Usamos Box porque la barra superior ya la provee el AppNavigation global
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF191636)) // Fondo global retro
    ) {
        // El componente principal que tiene el diseño de la cuenta
        PanelCuenta(
            correo = inputCorreo,
            onCorreoChange = { inputCorreo = it },
            contrasenhaActual = inputContrasenhaActual,
            onContrasenhaActualChange = { inputContrasenhaActual = it },
            contrasenhaNueva = inputContrasenhaNueva,
            onContrasenhaNuevaChange = { inputContrasenhaNueva = it },
            repeticionContrasenha = inputRepeticion,
            onRepeticionContrasenhaChange = { inputRepeticion = it },
            mensajeErrorCorreo = uiState.errorMessage,
            mensajeErrorContrasenha = null,
            onGuardarCorreoClick = {
                viewModel.cambiarCorreo(
                    nuevoCorreo = inputCorreo,
                    onSuccess = {
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Correo actualizado con éxito")
                        }
                        inputCorreo = ""
                    }
                )
            },
            onCambiarContrasenhaClick = {
                viewModel.cambiarContrasenha(
                    actual = inputContrasenhaActual,
                    nueva = inputContrasenhaNueva,
                    repeticion = inputRepeticion,
                    onSuccess = {
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Contraseña cambiada")
                        }
                        // Reseteamos campos
                        inputContrasenhaActual = ""
                        inputContrasenhaNueva = ""
                        inputRepeticion = ""
                    }
                )
            },
            onOlvidoContrasenhaClick = onRecuperarContrasenhaClick
        )
    }
}

@Preview
@Composable
fun PaginaCuentaPreview() {
    DealFinder_PCTheme {
        PaginaCuenta(
            onRecuperarContrasenhaClick = {}
        )
    }
}

