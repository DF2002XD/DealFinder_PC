package com.example.dealfinder_pc.data.retrofit.repo

import com.example.dealfinder_pc.data.retrofit.network.NetworkModule
import com.example.dealfinder_pc.modelo.DeseoRequestDTO
import com.example.dealfinder_pc.modelo.DeseoRespuestaDTO

/**
 * Implementación de las llamadas a la API de deseos utilizando Retrofit.
 */
class DeseosApiRepo : IDeseosApiRepo {
    private val api = NetworkModule.apiService

    /**
     * Llama al endpoint de la API para obtener los juegos guardados en la lista de deseos del usuario.
     *
     * @return Result con una lista de [DeseoRespuestaDTO] devueltos por el servidor.
     */
    override suspend fun obtenerListaDeseos(): Result<List<DeseoRespuestaDTO>> {
        return try {
            val response = api.getWishlist()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Error HTTP: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Llama al endpoint de la API para agregar o quitar un juego de la lista de deseos.
     *
     * @param request Datos de la operación (incluye ID del juego y estado).
     * @return Result que indica éxito si se modificó correctamente.
     */
    override suspend fun modificarDeseo(request: DeseoRequestDTO): Result<Unit> {
        return try {
            val response = api.toggleWishlistItem(request)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error HTTP: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Llama al endpoint de la API para marcar un juego específico como comprado (elimina de deseos o mueve a compras).
     *
     * @param gameID Identificador del juego a marcar como comprado.
     * @return Result que indica si la petición HTTP devolvió éxito.
     */
    override suspend fun marcarComoComprado(gameID: String): Result<Unit> {
        return try {
            val response = api.markAsPurchased(gameID)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error HTTP: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
