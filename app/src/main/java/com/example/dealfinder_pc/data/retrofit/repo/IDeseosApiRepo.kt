package com.example.dealfinder_pc.data.retrofit.repo

import com.example.dealfinder_pc.modelo.DeseoRequestDTO
import com.example.dealfinder_pc.modelo.DeseoRespuestaDTO

/**
 * Interfaz que define las llamadas de red para la lista de deseos a través de Retrofit.
 */
interface IDeseosApiRepo {
    /**
     * Llama a la API para obtener todos los deseos guardados por el usuario.
     *
     * @return [Result] con una lista de [DeseoRespuestaDTO].
     */
    suspend fun obtenerListaDeseos(): Result<List<DeseoRespuestaDTO>>

    /**
     * Llama a la API para añadir o eliminar un juego de la lista de deseos.
     *
     * @param request DTO con el identificador del juego y el tipo de acción.
     * @return [Result] indicando si la operación se completó con éxito.
     */
    suspend fun modificarDeseo(request: DeseoRequestDTO): Result<Unit>

    /**
     * Llama a la API para marcar un juego de la lista de deseos como comprado.
     *
     * @param gameID Identificador del juego que se acaba de comprar.
     * @return [Result] indicando si la operación se completó con éxito.
     */
    suspend fun marcarComoComprado(gameID: String): Result<Unit>
}
