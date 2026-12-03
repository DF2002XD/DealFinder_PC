package com.example.dealfinder_pc.vista.misComponentes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dealfinder_pc.R
import com.example.dealfinder_pc.ui.theme.DealFinder_PCTheme
import com.example.dealfinder_pc.ui.theme.bodyFontFamily
import com.example.dealfinder_pc.ui.theme.displayFontFamily

/**
 * Componente visual de la pantalla de registro.
 * Incluye los campos para introducir usuario, correo y contraseñas.
 *
 * @param usuario Valor actual del campo de nombre de usuario.
 * @param onUsuarioChange Callback para actualizar el nombre de usuario.
 * @param correo Valor actual del campo de correo electrónico.
 * @param onCorreoChange Callback para actualizar el correo.
 * @param contrasenha Valor actual del campo de contraseña.
 * @param onContrasenhaChange Callback para actualizar la contraseña.
 * @param repeticion Valor actual del campo de repetir contraseña.
 * @param onRepeticionChange Callback para actualizar la repetición de la contraseña.
 * @param errorMessage Mensaje de error a mostrar si el registro falla (ej. contraseñas no coinciden).
 * @param onRegistroClicked Callback invocado al hacer clic en el botón de registro.
 * @param onNavigateToLogin Callback para navegar a la pantalla de inicio de sesión si el usuario ya tiene cuenta.
 */
@Composable
fun Registro(
    usuario: String,
    onUsuarioChange: (String) -> Unit,
    correo: String,
    onCorreoChange: (String) -> Unit,
    contrasenha: String,
    onContrasenhaChange: (String) -> Unit,
    repeticion: String,
    onRepeticionChange: (String) -> Unit,
    errorMessage: String? = null,
    onRegistroClicked: () -> Unit,
    onNavigateToLogin: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.height(100.dp))

        Text(
            text = stringResource(R.string.registro_titulo),
            fontSize = 24.sp,
            fontFamily = displayFontFamily,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(R.string.registro_lema),
            fontSize = 22.sp,
            fontFamily = bodyFontFamily,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        CampoTexto(
            valor = usuario,
            onValorCambiado = onUsuarioChange,
            placeholder = R.string.registro_hint_usuario,
            esError = errorMessage != null
        )

        Spacer(modifier = Modifier.height(16.dp))

        CampoCorreo(
            valor = correo,
            onValorCambiado = onCorreoChange,
            placeholder = R.string.campo_correo,
            esError = errorMessage != null
        )

        Spacer(modifier = Modifier.height(16.dp))

        CampoContrasenha(
            valor = contrasenha,
            onValorCambiado = onContrasenhaChange,
            placeholder = R.string.campo_contrasena,
            esError = errorMessage != null
        )

        Spacer(modifier = Modifier.height(16.dp))

        CampoContrasenha(
            valor = repeticion,
            onValorCambiado = onRepeticionChange,
            placeholder = R.string.registro_hint_repetir_contrasena,
            esError = errorMessage != null
        )

        if (errorMessage != null) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                fontFamily = bodyFontFamily,
                fontSize = 18.sp,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Boton(
            nombre = R.string.registro_registrarme,
            onClick = onRegistroClicked,
            isPrimary = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Boton(
            nombre = R.string.registro_ya_tengo_cuenta,
            onClick = onNavigateToLogin,
            isPrimary = false,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(40.dp))
    }
}

@Preview
@Composable
fun RegistroPreview() {
    DealFinder_PCTheme {
        Registro(
            usuario = "",
            onUsuarioChange = {},
            correo = "",
            onCorreoChange = {},
            contrasenha = "",
            onContrasenhaChange = {},
            repeticion = "",
            onRepeticionChange = {},
            errorMessage = null,
            onRegistroClicked = {},
            onNavigateToLogin = {}
        )
    }
}