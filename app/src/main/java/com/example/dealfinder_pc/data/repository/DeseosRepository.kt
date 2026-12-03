package com.example.dealfinder_pc.data.repository

import com.example.dealfinder_pc.data.Deseo
import com.example.dealfinder_pc.data.retrofit.repo.DeseosApiRepo
import com.example.dealfinder_pc.data.retrofit.repo.IDeseosApiRepo
import com.example.dealfinder_pc.modelo.DeseoRequestDTO

/**
 * Implementación del repositorio de la lista de deseos.
 * Transforma los Data Transfer Objects (DTO) recibidos de la API a modelos de dominio.
 *
 * @param apiRepo Repositorio de la API que gestiona las peticiones de deseos al servidor.
 */
class DeseosRepository(
    private val apiRepo: IDeseosApiRepo = DeseosApiRepo()
) : IDeseosRepository {

    /**
     * Obtiene la lista completa de deseos del usuario y la mapea a modelos de dominio [Deseo].
     *
     * @return Result que contiene una lista de juegos en la lista de deseos si la petición tiene éxito.
     */
    override suspend fun obtenerListaDeseos(): Result<List<Deseo>> {
        val result = apiRepo.obtenerListaDeseos()
        return if (result.isSuccess) {
            val dtos = result.getOrNull() ?: emptyList()
            Result.success(
                dtos.map { dto ->
                    Deseo(
                        id = dto.gameId,
                        titulo = dto.titulo,
                        urlImagen = dto.thumbUrl,
                        mejorPrecioActual = dto.precioReferencia,
                        fechaAgregado = 0L // TODO: Parse ISO date if needed
                    )
                }
            )
        } else {
            Result.failure(result.exceptionOrNull() ?: Exception("Error al cargar lista de deseos"))
        }
    }

    /**
     * Modifica el estado de un juego en la lista de deseos (por ejemplo, añadiéndolo o quitándolo).
     *
     * @param request Datos del juego a modificar (Game ID, alertas de precio y el estado de guardado).
     * @return Result que indica si la acción finalizó con éxito.
     */
    override suspend fun modificarDeseo(request: DeseoRequestDTO): Result<Unit> {
        return apiRepo.modificarDeseo(request)
    }

    /**
     * Marca un juego de la lista de deseos como comprado, procesándolo a través de la API.
     *
     * @param gameID Identificador único del juego a marcar como comprado.
     * @return Result que indica éxito o fallo tras comunicarse con el servidor.
     */
    override suspend fun marcarComoComprado(gameID: String): Result<Unit> {
        return apiRepo.marcarComoComprado(gameID)
    }
}
