package com.example.dealfinder_pc.data.repository

import com.example.dealfinder_pc.data.DetallesJuego
import com.example.dealfinder_pc.data.PaginaOferta
import com.example.dealfinder_pc.data.Tienda

/**
 * Interfaz que define las operaciones para consultar ofertas y tiendas.
 */
interface IOfertasRepository {
    /**
     * Obtiene una página de ofertas de juegos aplicando filtros opcionales.
     *
     * @param query Texto para buscar por título del juego (opcional).
     * @param maxPrice Precio máximo de la oferta (opcional).
     * @param onSale Filtra solo los juegos con descuento aplicado (opcional).
     * @param sortBy Criterio de ordenamiento (ej. Precio, Descuento, etc.) (opcional).
     * @param storeIds Lista de identificadores de tiendas separados por coma para filtrar (opcional).
     * @param page Número de página a consultar (por defecto 0).
     * @return [Result] con la [PaginaOferta] que contiene las ofertas y si hay más páginas disponibles.
     */
    suspend fun obtenerOfertas(query: String? = null, maxPrice: Double? = null, onSale: Boolean? = null, sortBy: String? = null, storeIds: String? = null, page: Int = 0): Result<PaginaOferta>

    /**
     * Obtiene los detalles extendidos de un juego específico.
     *
     * @param gameID Identificador único del juego.
     * @return [Result] con los [DetallesJuego] incluyendo información histórica de precios y ofertas actuales.
     */
    suspend fun obtenerDetallesJuego(gameID: String): Result<DetallesJuego>

    /**
     * Obtiene la lista completa de tiendas disponibles.
     *
     * @return [Result] con la lista de [Tienda].
     */
    suspend fun obtenerTiendas(): Result<List<Tienda>>
}
