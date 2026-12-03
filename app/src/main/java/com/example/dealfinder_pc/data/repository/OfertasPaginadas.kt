package com.example.dealfinder_pc.data.repository

import com.example.dealfinder_pc.data.PaginaOferta
import kotlin.time.Duration.Companion.milliseconds

/**
 * Función interna utilitaria para cargar automáticamente todas las páginas de ofertas disponibles.
 * Emite las páginas cargadas a través de un callback y respeta las pausas necesarias para evitar saturar la API.
 *
 * @param paginaInicial Número de página por la que iniciar (debe estar entre 0 y MAX_NUMERO_PAGINA).
 * @param obtenerPagina Función suspendida que realiza la llamada a la API para obtener una página específica.
 * @param alCargarPagina Función de callback que se invoca por cada [PaginaOferta] cargada exitosamente.
 * @return [Result] indicando si se completó la carga de todas las páginas exitosamente o si ocurrió un error.
 */
internal suspend fun cargarTodasLasPaginas(
    paginaInicial: Int,
    obtenerPagina: suspend (Int) -> Result<PaginaOferta>,
    alCargarPagina: (PaginaOferta) -> Unit
): Result<Unit> {
    if (paginaInicial !in 0..MAX_NUMERO_PAGINA) {
        return Result.failure(IllegalArgumentException("La página inicial está fuera del rango permitido"))
    }

    var pagina = paginaInicial

    while (pagina <= MAX_NUMERO_PAGINA) {
        val respuesta = obtenerPagina(pagina).getOrElse { return Result.failure(it) }
        if (respuesta.hayMas && respuesta.ofertas.isEmpty()) {
            return Result.failure(IllegalStateException("El servidor indicó que hay más páginas, pero no devolvió ofertas"))
        }

        alCargarPagina(respuesta)
        if (!respuesta.hayMas) {
            return Result.success(Unit)
        }
        if (pagina == MAX_NUMERO_PAGINA) {
            return Result.failure(IllegalStateException("Se alcanzó el límite de páginas de ofertas"))
        }
        
        // PAUSA de 1 segundo (1000ms) para no saturar la API y evitar el Error HTTP 503
        kotlinx.coroutines.delay(1000.milliseconds)
        
        pagina++
    }

    return Result.failure(IllegalStateException("Se alcanzó el límite de páginas de ofertas"))
}

private const val MAX_NUMERO_PAGINA = 10_000
