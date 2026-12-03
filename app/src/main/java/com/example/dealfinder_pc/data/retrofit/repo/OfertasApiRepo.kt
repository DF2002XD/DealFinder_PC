package com.example.dealfinder_pc.data.retrofit.repo

import com.example.dealfinder_pc.data.retrofit.network.NetworkModule
import com.example.dealfinder_pc.modelo.JuegoRespuestaDTO
import com.example.dealfinder_pc.modelo.PaginaOfertasRespuestaDTO
import com.example.dealfinder_pc.modelo.TiendaRespuestaDTO

/**
 * Implementación de las llamadas a la API de ofertas utilizando Retrofit.
 */
class OfertasApiRepo : IOfertasApiRepo {
    private val api = NetworkModule.apiService

    /**
     * Llama al endpoint de la API para obtener una lista paginada de ofertas.
     *
     * @param query Búsqueda de texto (opcional).
     * @param maxPrice Precio máximo a mostrar (opcional).
     * @param onSale Filtro para obligar a que el juego tenga un descuento > 0% (opcional).
     * @param sortBy Criterio de ordenación proporcionado al backend (opcional).
     * @param storeIds Filtro de tiendas separadas por coma (opcional).
     * @param page Número de página a cargar.
     * @return Result que envuelve un [PaginaOfertasRespuestaDTO] con las ofertas y el metadato de paginación.
     */
    override suspend fun obtenerOfertas(query: String?, maxPrice: Double?, onSale: Boolean?, sortBy: String?, storeIds: String?, page: Int): Result<PaginaOfertasRespuestaDTO> {
        return try {
            val response = api.getOfertas(query = query, page = page, size = 40, maxPrice = maxPrice, onSale = onSale, sortBy = sortBy, storeIds = storeIds)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Error HTTP: ${response.code()}"))
            }
        } catch (e: kotlinx.coroutines.CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Llama al endpoint de la API para obtener toda la información y precios disponibles de un juego en concreto.
     *
     * @param gameID Identificador (interno o de CheapShark) del juego.
     * @return Result conteniendo la respuesta estructurada [JuegoRespuestaDTO].
     */
    override suspend fun obtenerDetallesJuego(gameID: String): Result<JuegoRespuestaDTO> {
        return try {
            val response = api.getDetallesJuego(gameID)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Error HTTP: ${response.code()}"))
            }
        } catch (e: kotlinx.coroutines.CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Llama al endpoint de la API para descargar el listado maestro de tiendas admitidas en la plataforma.
     *
     * @return Result devolviendo una lista de [TiendaRespuestaDTO].
     */
    override suspend fun obtenerTiendas(): Result<List<TiendaRespuestaDTO>> {
        return try {
            val response = api.getTiendas()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Error HTTP: ${response.code()}"))
            }
        } catch (e: kotlinx.coroutines.CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
