package com.example.dealfinder_pc.vista.misComponentes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dealfinder_pc.R
import com.example.dealfinder_pc.ui.theme.DealFinder_PCTheme
import com.example.dealfinder_pc.ui.theme.bodyFontFamily
import com.example.dealfinder_pc.ui.theme.displayFontFamily
import com.example.dealfinder_pc.ui.theme.extraColors

/**
 * Botón personalizado con un estilo "retro" que incluye un efecto de sombra dura (hard shadow) y bordes rectos.
 * Permite alternar entre un estilo principal (isPrimary = true) y uno secundario (isPrimary = false), 
 * aplicando los colores definidos en el tema de la aplicación.
 *
 * @param nombre ID del recurso de string (R.string...) que se mostrará como texto dentro del botón.
 * @param onClick Callback que se ejecuta cuando el usuario pulsa el botón.
 * @param modifier Modificador opcional para personalizar el diseño, tamaño o posición del componente (por defecto tiene un ancho de 300dp y alto de 50dp).
 * @param enabled Indica si el botón está habilitado o deshabilitado para recibir clics. Si es `false`, cambia su opacidad.
 * @param isPrimary Si es `true`, usa el color primario del tema (amarillo retro). Si es `false`, usa el color secundario/contenedor (morado retro).
 */
@Composable
fun Boton(
    nombre: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    nombreTextoDirecto: String? = null,
    enabled: Boolean = true,
    isPrimary: Boolean = true,
    isErrorAction: Boolean = false, // NUEVO: Si es true, el botón será rojo con texto blanco
) {
    // isPrimary usa el amarillo retro (primary)
    // isErrorAction usa el rojo (error)
    // de lo contrario el morado retro (primaryContainer)
    val containerColor = when {
        isErrorAction -> MaterialTheme.colorScheme.error
        isPrimary -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.primaryContainer
    }
    val contentColor = when {
        isErrorAction -> MaterialTheme.colorScheme.onError
        isPrimary -> MaterialTheme.colorScheme.onPrimary
        else -> MaterialTheme.colorScheme.onPrimaryContainer
    }

    // Obtenemos el color de la sombra directamente desde el tema retro
    val shadowColor = MaterialTheme.extraColors.hardShadow

    Button(
        onClick = onClick,
        modifier = modifier
            .width(300.dp)
            .height(50.dp)
            .drawBehind {
                drawRect(
                    color = shadowColor,
                    topLeft = Offset(4.dp.toPx(), 4.dp.toPx()),
                    size = size
                )
            },
        enabled = enabled,
        shape = RectangleShape,
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = containerColor.copy(alpha = 0.5f),
            disabledContentColor = contentColor.copy(alpha = 0.5f)
        )
    ) {
        Text(
            text = nombreTextoDirecto ?: stringResource(id = nombre),
            fontFamily = displayFontFamily,
            fontSize = 14.sp
        )
    }
}

@Composable
fun BotonVolverLimpiar(
    texto: String,
    onClick: () -> Unit,
    isPrimary: Boolean,
    modifier: Modifier = Modifier,
    mostrarIconoVolver: Boolean = false
) {
    val containerColor =
        if (isPrimary) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerLowest
    val contentColor =
        if (isPrimary) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
    val borderColor =
        if (isPrimary) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface

    Row(
        modifier = modifier
            .clickable { onClick() }
            .border(2.dp, borderColor, RectangleShape)
            .background(containerColor)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (mostrarIconoVolver) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier
                    .height(16.dp)
                    .width(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
        }
        Text(
            text = texto,
            fontFamily = displayFontFamily,
            color = contentColor,
            fontSize = 12.sp
        )
    }
}

@Composable
fun BotonFiltro(
    texto: String,
    seleccionado: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor =
        if (seleccionado) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.surfaceContainerLowest
    val textColor = if (seleccionado) Color.Black else MaterialTheme.colorScheme.onSurface
    val borderColor =
        if (seleccionado) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface

    Box(
        modifier = modifier
            .clickable { onClick() }
            .border(2.dp, borderColor, RectangleShape)
            .background(backgroundColor)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = texto.uppercase(),
            fontFamily = displayFontFamily,
            color = textColor,
            fontSize = 10.sp
        )
    }
}

@Composable
fun BaseOpcionMenu(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .border(2.dp, MaterialTheme.colorScheme.onSurface, RectangleShape)
            .background(MaterialTheme.colorScheme.surfaceContainerLowest)
            .padding(vertical = 10.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        content()
    }
}

@Composable
fun BotonCheckbox(
    textoRes: Int,
    marcado: Boolean,
    onMarcadoChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onMarcadoChange(!marcado) }
            .border(2.dp, MaterialTheme.colorScheme.onSurface, RectangleShape)
            .background(MaterialTheme.colorScheme.surfaceContainerLowest)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = marcado,
            onCheckedChange = null // Lo maneja el Row
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = stringResource(id = textoRes),
            fontFamily = bodyFontFamily,
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 18.sp
        )
    }
}

@Composable
fun BotonCheckboxTexto(
    texto: String, // Variante que acepta String directo
    marcado: Boolean,
    onMarcadoChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onMarcadoChange(!marcado) }
            .border(2.dp, MaterialTheme.colorScheme.onSurface, RectangleShape)
            .background(MaterialTheme.colorScheme.surfaceContainerLowest)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = marcado,
            onCheckedChange = null
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = texto,
            fontFamily = bodyFontFamily,
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 18.sp
        )
    }
}

@Composable
fun BotonRadio(
    textoPrincipal: String,
    valorVerde: String,
    seleccionado: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .border(2.dp, MaterialTheme.colorScheme.onSurface, RectangleShape)
            .background(MaterialTheme.colorScheme.surfaceContainerLowest)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = seleccionado,
                onClick = null, // Lo maneja el Row
                colors = RadioButtonDefaults.colors(
                    selectedColor = MaterialTheme.colorScheme.onSurface,
                    unselectedColor = MaterialTheme.colorScheme.onSurface
                )
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = textoPrincipal,
                fontFamily = bodyFontFamily,
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 16.sp
            )
        }
        Text(
            text = valorVerde,
            fontFamily = displayFontFamily,
            color = MaterialTheme.extraColors.success,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun BotonOpciones(
    textoRes: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    valorVerde: String? = null,
    valorGris: String? = null,
    mostrarFlecha: Boolean = true
) {
    val retroGreen = MaterialTheme.extraColors.success

    BaseOpcionMenu(onClick = onClick, modifier = modifier) {
        TextoSombra(textoRes)
        Row(verticalAlignment = Alignment.CenterVertically) {
            valorVerde?.let {
                Text(
                    text = it,
                    fontFamily = displayFontFamily,
                    color = retroGreen,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            valorGris?.let {
                Text(
                    text = it,
                    fontFamily = bodyFontFamily,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 14.sp
                )
            }
            if (mostrarFlecha) {
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
fun BotonAvisos(
    textoRes: Int,
    activado: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val retroGreen = MaterialTheme.extraColors.success

    BaseOpcionMenu(onClick = onClick, modifier = modifier) {
        TextoSombra(textoRes)

        Box(
            modifier = Modifier
                .background(if (activado) retroGreen else Color.Gray)
                .padding(horizontal = 4.dp, vertical = 2.dp)
        ) {
            Text(
                text = if (activado) "ON" else "OFF",
                fontFamily = displayFontFamily,
                color = Color.Black,
                fontSize = 8.sp, // Muy pequeñito, encajado en su caja
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun BotonPerfilSalir(
    textoRes: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .border(2.dp, MaterialTheme.colorScheme.onSurface, RectangleShape)
            .background(MaterialTheme.colorScheme.surfaceContainerLowest)
            .padding(vertical = 12.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(id = textoRes),
            fontFamily = displayFontFamily,
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 10.sp, // Mucho más pequeño, como en la imagen
            fontWeight = FontWeight.Bold
        )
    }
}


@Suppress("unused")
@Preview
@Composable
fun BotonPreview() {
    DealFinder_PCTheme {
        Boton(
            nombre = R.string.login_iniciar_sesion,
            onClick = {},
            enabled = true,
            isPrimary = true
        )
    }

}

@Suppress("unused")
@Preview
@Composable
fun BotonPreview1() {
    DealFinder_PCTheme {
        Boton(nombre = R.string.login_crear_cuenta, onClick = {}, enabled = true, isPrimary = false)
    }

}

@Suppress("unused")
@Preview
@Composable
fun BotonVolverLimpiarPreview() {
    DealFinder_PCTheme {
        BotonVolverLimpiar(
            texto = "Volver",
            onClick = {},
            isPrimary = false,
            mostrarIconoVolver = true
        )
    }
}

@Suppress("unused")
@Preview
@Composable
fun BotonFiltroPreview() {
    DealFinder_PCTheme {
        BotonFiltro(
            texto = "STEAM",
            seleccionado = false,
            onClick = {}
        )
    }
}

@Suppress("unused")
@Preview
@Composable
fun BotonCheckboxPreview() {
    DealFinder_PCTheme {
        BotonCheckbox(
            textoRes = R.string.login_crear_cuenta,
            marcado = false,
            onMarcadoChange = {}
        )
    }
}

@Suppress("unused")
@Preview
@Composable
fun BotonOpcionesPreview() {
    DealFinder_PCTheme {
        BotonOpciones(
            textoRes = R.string.perfil_moneda,
            valorVerde = "USD",
            valorGris = null,
            mostrarFlecha = true,
            onClick = {}
        )
    }
}

@Suppress("unused")
@Preview
@Composable
fun BotonAvisosPreview() {
    DealFinder_PCTheme {
        BotonAvisos(
            textoRes = R.string.perfil_avisos_ofertas,
            activado = true,
            onClick = {}
        )
    }
}

@Suppress("unused")
@Preview
@Composable
fun BotonPerfilSalirPreview() {
    DealFinder_PCTheme {
        BotonPerfilSalir(
            textoRes = R.string.perfil_cerrar_sesion,
            onClick = {}
        )
    }
}

@Suppress("unused")
@Preview
@Composable
fun BotonRadioPreview() {
    DealFinder_PCTheme {
        BotonRadio(
            textoPrincipal = "Dólar estadounidense",
            valorVerde = "USD",
            seleccionado = true,
            onClick = {}
        )
    }
}

@Preview
@Composable
fun BaseOpcionMenuPreview() {
    DealFinder_PCTheme {
        BaseOpcionMenu(
            onClick = {},
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = "Opción de menú mock")
        }
    }
}

@Preview
@Composable
fun BotonCheckboxTextoPreview() {
    DealFinder_PCTheme {
        BotonCheckboxTexto(
            texto = "Acepto los términos",
            marcado = false,
            onMarcadoChange = {}
        )
    }
}