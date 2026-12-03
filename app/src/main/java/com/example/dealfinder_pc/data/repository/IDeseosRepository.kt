package com.example.dealfinder_pc.data.repository

import com.example.dealfinder_pc.data.Deseo
import com.example.dealfinder_pc.modelo.DeseoRequestDTO

/**
 * Interfaz que define las operaciones relacionadas con la lista de deseos del usuario.
 */
interface IDeseosRepository {
    /**
     * Obtiene la lista de deseos del usuario actual.
     *
     * @return [Result] con una lista de [Deseo] guardados por el usuario.
     */
    suspend fun obtenerListaDeseos(): Result<List<Deseo>>

    /**
     * Añade o elimina un juego de la lista de deseos.
     *
     * @param request DTO que contiene el ID del juego y la acción a realizar.
     * @return [Result] indicando el éxito o fallo de la operación.
     */
    suspend fun modificarDeseo(request: DeseoRequestDTO): Result<Unit>

    /**
     * Marca un juego como comprado y lo procesa según las reglas de negocio (ej. eliminarlo de la lista).
     *
     * @param gameID Identificador del juego que se marcará como comprado.
     * @return [Result] indicando el éxito o fallo de la operación.
     */
    suspend fun marcarComoComprado(gameID: String): Result<Unit>
}
