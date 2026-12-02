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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.material3.SnackbarDuration
import com.example.dealfinder_pc.vista.navegacion.LocalSnackbarHostState
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dealfinder_pc.ui.theme.DealFinder_PCTheme
import com.example.dealfinder_pc.viewmodel.vm.RestablecerContraViewModel
import com.example.dealfinder_pc.vista.misComponentes.TarjetaRestablecerContra
import com.example.dealfinder_pc.vista.navegacion.LocalSnackbarHostState
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope

@Composable
fun PaginaRestablecerContra(
    correoAsociado: String,
    onNavigateToLogin: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: RestablecerContraViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = LocalSnackbarHostState.current
    val coroutineScope = rememberCoroutineScope()

    // Mostramos el mensaje flotante al llegar a esta pantalla
    LaunchedEffect(Unit) {
        snackbarHostState.showSnackbar(
            message = "Si el correo es válido, te enviaremos un código.",
            actionLabel = "OK",
            duration = SnackbarDuration.Indefinite
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF191636))
    ) {
        TarjetaRestablecerContra(
            correo = correoAsociado,
            codigo = uiState.codigo,
            onCodigoChange = { viewModel.actualizarCodigo(it) },
            nuevaContrasena = uiState.nuevaContrasena,
            onNuevaContrasenaChange = { viewModel.actualizarNuevaContrasena(it) },
            repetirContrasena = uiState.repetirContrasena,
            onRepetirContrasenaChange = { viewModel.actualizarRepetirContrasena(it) },
            errorMessage = uiState.errorMessage,
            onCambiarClicked = {
                viewModel.restablecerContrasena(
                    correoAsociado = correoAsociado,
                    onSuccess = {
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Contraseña cambiada exitosamente")
                        }
                        onNavigateToLogin()
                    }
                )
            },
            onNavigateToLogin = onNavigateToLogin
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PaginaRestablecerContraPreview() {
    DealFinder_PCTheme {
        PaginaRestablecerContra(
            correoAsociado = "usuario@gmail.com",
            onNavigateToLogin = {}
        )
    }
}
