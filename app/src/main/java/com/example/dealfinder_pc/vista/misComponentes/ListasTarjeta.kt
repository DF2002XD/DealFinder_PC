package com.example.dealfinder_pc.vista.misComponentes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.dealfinder_pc.R
import androidx.compose.ui.unit.dp
import com.example.dealfinder_pc.ui.theme.DealFinder_PCTheme
import com.example.dealfinder_pc.viewmodel.uistate.DeseoUIState
import com.example.dealfinder_pc.viewmodel.uistate.MonedaUIState
import com.example.dealfinder_pc.viewmodel.uistate.OfertaTiendaUIState
import com.example.dealfinder_pc.viewmodel.uistate.OfertaUIState

/**
 * Muestra una lista vertical (LazyColumn) de monedas disponibles para configurar en el perfil del usuario.
 * Cada elemento se dibuja como un [BotonRadio].
 *
 * @param monedasDisponibles Lista de modelos [MonedaUIState] con el nombre y código de las divisas.
 * @param monedaActual Código de la moneda actualmente configurada por el usuario (ej. "EUR").
 * @param onMonedaSeleccionada Callback ejecutado cuando el usuario elige una nueva moneda. Devuelve el código de la moneda seleccionada.
 * @param modifier Modificador opcional para personalizar el diseño del contenedor.
 */
@Composable
fun ListaMonedas(
    monedasDisponibles: List<MonedaUIState>,
    monedaActual: String,
    onMonedaSeleccionada: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(monedasDisponibles) { moneda ->
            BotonRadio(
                textoPrincipal = moneda.nombre,
                valorVerde = moneda.codigo,
                seleccionado = monedaActual == moneda.codigo,
                onClick = { onMonedaSeleccionada(moneda.codigo) }
            )
        }
    }
}

/**
 * Muestra una lista vertical y desplazable (LazyColumn) de tarjetas de ofertas.
 *
 * @param ofertas Lista de estados UI [OfertaUIState] que contiene la información de cada oferta.
 * @param onOfertaClick Callback que se ejecuta cuando el usuario pulsa sobre una oferta. Devuelve el ID de la oferta.
 * @param modifier Modificador opcional para personalizar el diseño del contenedor de la lista.
 */
@Composable
fun ListaOfertas(
    ofertas: List<OfertaUIState>,
    onOfertaClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    onLoadMore: () -> Unit = {}
) {
    val listState = androidx.compose.foundation.lazy.rememberLazyListState()

    // Detectar cuando llegamos al final de la lista
    val isAtBottom = androidx.compose.runtime.remember {
        androidx.compose.runtime.derivedStateOf {
            val layoutInfo = listState.layoutInfo
            val totalItems = layoutInfo.totalItemsCount
            val lastVisibleItem = layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
            
            // Cargamos más cuando falten menos de 20 elementos para llegar al final
            // Así garantizamos que Android dispare la petición al servidor MUCHO antes 
            // de que el usuario haya siquiera olido el fondo de la pantalla.
            if (totalItems > 0 && lastVisibleItem >= (totalItems - 20)) {
                true
            } else {
                false
            }
        }
    }

    androidx.compose.runtime.LaunchedEffect(isAtBottom.value) {
        if (isAtBottom.value && ofertas.isNotEmpty()) {
            onLoadMore()
        }
    }

    LazyColumn(
        state = listState,
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(ofertas) { oferta ->
            TarjetaOferta(
                titulo = oferta.titulo,
                tienda = oferta.tiendaYMeta,
                precioOriginal = oferta.precioOriginal,
                precioRebajado = oferta.precioRebajado,
                descuento = oferta.descuento,
                urlImagen = oferta.urlImagen,
                onClick = { onOfertaClick(oferta.id) }
            )
        }
    }
}

/**
 * Muestra una lista vertical y desplazable (LazyColumn) de tarjetas pertenecientes a la lista de deseos.
 *
 * @param juegosEnDeseos Lista de estados UI [DeseoUIState] que contiene la información de los juegos deseados.
 * @param onDeseoClick Callback que se ejecuta cuando el usuario pulsa sobre el cuerpo de la tarjeta de deseo. Devuelve el ID del juego.
 * @param onBotonComprarClick Callback que se ejecuta al pulsar el botón de acción (ej. "COMPRADO") de la tarjeta. Devuelve el ID del juego.
 * @param modifier Modificador opcional para personalizar el diseño del contenedor de la lista.
 */
@Composable
fun ListaDeseos(
    juegosEnDeseos: List<DeseoUIState>,
    onDeseoClick: (String) -> Unit,
    onBotonComprarClick: (String) -> Unit,
    onEliminarClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(), // Usa el modifier principal sin forzar el weight
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(juegosEnDeseos) { deseo ->
            TarjetaDeseo(
                titulo = deseo.titulo,
                precio = deseo.precioRebajado,
                urlImagen = deseo.urlImagen,
                textoBoton = deseo.textoBoton,
                onClick = { onDeseoClick(deseo.id) },
                onBotonClick = { onBotonComprarClick(deseo.id) },
                onEliminarClick = { onEliminarClick(deseo.id) }
            )
        }
    }
}

/**
 * Muestra una lista vertical (LazyColumn) con las tiendas de videojuegos disponibles.
 * Permite marcar o desmarcar cada tienda usando el componente [BotonCheckboxTexto].
 *
 * @param tiendasDisponibles Lista de nombres de todas las tiendas (ej. "Steam", "Epic Games Store").
 * @param tiendasSeleccionadas Lista de nombres de las tiendas que el usuario ya ha marcado como preferidas.
 * @param onTiendaToggle Callback ejecutado cuando el usuario toca una tienda. Devuelve el nombre de la tienda para que el ViewModel añada o quite de la lista.
 * @param modifier Modificador opcional para personalizar el diseño del contenedor.
 */
@Composable
fun ListaTiendas(
    tiendasDisponibles: List<String>,
    tiendasSeleccionadas: List<String>,
    onTiendaToggle: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(tiendasDisponibles) { tienda ->
            BotonCheckboxTexto(
                texto = tienda,
                marcado = tiendasSeleccionadas.contains(tienda),
                onMarcadoChange = { onTiendaToggle(tienda) }
            )
        }
    }
}


/**
 * Muestra una lista vertical (LazyColumn) de todas las tiendas que tienen en oferta un juego específico.
 * Se utiliza dentro de la pantalla de detalles de un juego, e incluye un `headerContent` para
 * renderizar la cabecera del juego justo por encima de los resultados de las tiendas.
 *
 * @param ofertasEnTiendas Lista de objetos [OfertaTiendaUIState] con el desglose de precios por tienda.
 * @param onTiendaClick Callback ejecutado al pulsar en una tienda. Devuelve el estado completo de esa oferta en esa tienda.
 * @param modifier Modificador opcional para personalizar el contenedor.
 * @param headerContent Composable lambda que se dibuja como el primer elemento de la lista (ej. el póster y título del juego).
 */
@Composable
fun ListaOfertasTiendas(
    ofertasEnTiendas: List<OfertaTiendaUIState>,
    onTiendaClick: (OfertaTiendaUIState) -> Unit,
    modifier: Modifier = Modifier,
    headerContent: @Composable () -> Unit
) {
    LazyColumn(
        modifier = modifier.fillMaxSize()
    ) {
        item {
            headerContent()
        }
        
        items(ofertasEnTiendas) { oferta ->
            FilaTiendaDetalle(
                oferta = oferta,
                onClick = { onTiendaClick(oferta) }
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
        
        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF191636)
@Composable
fun ListaOfertasPreview() {
    val urlMock = "https://images.igdb.com/igdb/image/upload/t_cover_big/co1q3k.jpg"
    val ofertasMock = listOf(
        OfertaUIState("1", "Silver Pines", "Steam · Meta 85", "$35.90", "$22.26", "-38%", urlMock),
        OfertaUIState("2", "Suicide Squad: Kill the Justice Le...", "Epic Games Store · Meta 63", "$69.99", "$3.49", "-95%", urlMock),
        OfertaUIState("3", "Frosthaven", "GameBillet · Steam 70%", "$39.99", "$23.19", "-42%", urlMock),
        OfertaUIState("4", "EA SPORTS PGA TOUR", "Epic Games Store · Meta 72", "$69.99", "$6.99", "-90%", urlMock),
        OfertaUIState("5", "Bad Cheese", "Epic Games Store · Meta 63", "$12.99", "GRATIS", "-100%", urlMock)
    )

    DealFinder_PCTheme {
        ListaOfertas(
            ofertas = ofertasMock,
            onOfertaClick = {}
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF191636)
@Composable
fun ListaDeseosPreview() {
    val urlMock = "https://images.igdb.com/igdb/image/upload/t_cover_big/co1q3k.jpg"
    val deseosMock = listOf(
        DeseoUIState("1", "Silver Pines", "$22.26", urlMock),
        DeseoUIState("3", "Frosthaven", "$23.19", urlMock),
        DeseoUIState("4", "EA SPORTS PGA TOUR", "$6.99", urlMock)
    )

    DealFinder_PCTheme {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                TituloPantalla(textoRes = R.string.lista_titulo)
                Spacer(modifier = Modifier.height(12.dp))
                TextoResumen(texto = "3 juegos · aprox. $52.44")
            }

            // Llamada al componente puro
            ListaDeseos(
                juegosEnDeseos = deseosMock,
                onDeseoClick = {},
                onBotonComprarClick = {},
                onEliminarClick = {},
                modifier = Modifier.weight(1f) // El weight va aquí, en la pantalla que lo contiene
            )

            TextoNota(
                textoRes = R.string.lista_nota,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Preview
@Composable
fun ListaMonedasPreview() {
    DealFinder_PCTheme {
        ListaMonedas(
            monedasDisponibles = listOf(
                MonedaUIState("Dólar Estadounidense", "USD"),
                MonedaUIState("Euro", "EUR")
            ),
            monedaActual = "USD",
            onMonedaSeleccionada = {}
        )
    }
}

@Preview
@Composable
fun ListaTiendasPreview() {
    DealFinder_PCTheme {
        ListaTiendas(
            tiendasDisponibles = listOf("Steam", "Epic Games", "GOG"),
            tiendasSeleccionadas = listOf("Steam"),
            onTiendaToggle = {}
        )
    }
}

@Preview
@Composable
fun ListaOfertasTiendasPreview() {
    DealFinder_PCTheme {
        ListaOfertasTiendas(
            ofertasEnTiendas = listOf(
                OfertaTiendaUIState("Steam", "$9.99", "-50%", true),
                OfertaTiendaUIState("Epic Games", "$8.99", "-55%", false)
            ),
            onTiendaClick = {},
            modifier = Modifier
        ) {
            androidx.compose.material3.Text("Elemento adicional en la lista")
        }
    }
}