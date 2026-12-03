package com.example.dealfinder_pc.data.retrofit.repo

import com.example.dealfinder_pc.modelo.JuegoRespuestaDTO
import com.example.dealfinder_pc.modelo.PaginaOfertasRespuestaDTO
import com.example.dealfinder_pc.modelo.TiendaRespuestaDTO

/**
 * Interfaz que define las llamadas de red para buscar ofertas y tiendas a través de Retrofit.
 */
interface IOfertasApiRepo {
    /**
     * Llama a la API para consultar ofertas paginadas y filtradas.
     *
     * @param query Texto para filtrar por nombre (opcional).
     * @param maxPrice Límite superior de precio (opcional).
     * @param onSale Booleano para filtrar solo juegos rebajados (opcional).
     * @param sortBy Criterio de ordenamiento (opcional).
     * @param storeIds IDs de las tiendas a filtrar (opcional).
     * @param page Número de página, base 0 (opcional).
     * @return [Result] con [PaginaOfertasRespuestaDTO].
     */
    suspend fun obtenerOfertas(query: String? = null, maxPrice: Double? = null, onSale: Boolean? = null, sortBy: String? = null, storeIds: String? = null, page: Int = 0): Result<PaginaOfertasRespuestaDTO>

    /**
     * Llama a la API para obtener el detalle exhaustivo de un juego específico.
     *
     * @param gameID Identificador del juego consultado.
     * @return [Result] con [JuegoRespuestaDTO].
     */
    suspend fun obtenerDetallesJuego(gameID: String): Result<JuegoRespuestaDTO>

    /**
     * Llama a la API para obtener la lista de todas las tiendas compatibles.
     *
     * @return [Result] con una lista de [TiendaRespuestaDTO].
     */
    suspend fun obtenerTiendas(): Result<List<TiendaRespuestaDTO>>
}
