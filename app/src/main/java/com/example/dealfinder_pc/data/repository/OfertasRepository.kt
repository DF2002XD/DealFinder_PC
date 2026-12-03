package com.example.dealfinder_pc.data.repository

import com.example.dealfinder_pc.data.DealTienda
import com.example.dealfinder_pc.data.DetallesJuego
import com.example.dealfinder_pc.data.Oferta
import com.example.dealfinder_pc.data.PaginaOferta
import com.example.dealfinder_pc.data.Tienda
import com.example.dealfinder_pc.data.retrofit.repo.IOfertasApiRepo
import com.example.dealfinder_pc.data.retrofit.repo.OfertasApiRepo

/**
 * Implementación del repositorio de ofertas y juegos.
 * Transforma los DTOs en modelos de dominio y aplica caché a ciertos datos como la lista de tiendas.
 *
 * @param apiRepo Repositorio de la API para acceder a las ofertas y catálogos.
 */
class OfertasRepository(
    private val apiRepo: IOfertasApiRepo = OfertasApiRepo()
) : IOfertasRepository {

    private var tiendasCached: List<Tienda>? = null

    /**
     * Pide una página de ofertas de la API basándose en los filtros pasados y lo mapea al dominio [PaginaOferta].
     *
     * @param query Búsqueda de texto (opcional).
     * @param maxPrice Precio máximo (opcional).
     * @param onSale Filtro para mostrar solo juegos en oferta (opcional).
     * @param sortBy Campo por el que ordenar los resultados (opcional).
     * @param storeIds Lista de tiendas separada por comas para filtrar las ofertas (opcional).
     * @param page Página de resultados que se desea descargar (por defecto 0).
     * @return Result conteniendo la página de ofertas obtenida o una excepción.
     */
    override suspend fun obtenerOfertas(query: String?, maxPrice: Double?, onSale: Boolean?, sortBy: String?, storeIds: String?, page: Int): Result<PaginaOferta> {
        val result = apiRepo.obtenerOfertas(query, maxPrice, onSale, sortBy, storeIds, page)
        return if (result.isSuccess) {
            val dto = result.getOrThrow()
            val ofertasDominio = dto.ofertas.map { ofertaDto ->
                Oferta(
                    id = ofertaDto.gameId,
                    titulo = ofertaDto.titulo,
                    precioRebajado = ofertaDto.precioOferta,
                    precioOriginal = ofertaDto.precioNormal,
                    descuentoPorcentaje = ofertaDto.descuento,
                    urlImagen = ofertaDto.thumbUrl,
                    nombreTienda = ofertaDto.tiendaNombre,
                    puntuacionMetacritic = ofertaDto.metacritic
                )
            }
            Result.success(PaginaOferta(ofertasDominio, dto.hayMas))
        } else {
            Result.failure(result.exceptionOrNull() ?: Exception("Error desconocido"))
        }
    }

    /**
     * Obtiene todos los detalles ampliados (incluyendo precios en todas las tiendas) de un juego en particular.
     *
     * @param gameID Identificador del juego (ej: de la base de datos o de CheapShark).
     * @return Result que contiene el modelo [DetallesJuego] con la información recopilada del servidor.
     */
    override suspend fun obtenerDetallesJuego(gameID: String): Result<DetallesJuego> {
        val result = apiRepo.obtenerDetallesJuego(gameID)
        return if (result.isSuccess) {
            val dto = result.getOrNull()
            if (dto != null) {
                // El backend puede estar enviando el ID como "id" o como "gameId"
                val finalId = dto.id ?: dto.gameId ?: gameID
                val dominio = DetallesJuego(
                    id = finalId,
                    titulo = dto.titulo,
                    urlImagen = dto.thumbUrl,
                    minimoHistoricoPrecio = dto.minimoHistorico,
                    minimoHistoricoFecha = 0L, // Lo ignoramos temporalmente ya que viene en un formato diferente al original
                    estaEnDeseos = dto.enDeseos,
                    ofertasTiendas = dto.ofertas.map { dealDto ->
                        DealTienda(
                            idOferta = dealDto.dealId,
                            idTienda = dealDto.tiendaId,
                            nombreTienda = dealDto.tiendaNombre,
                            precioActual = dealDto.precio,
                            precioNormal = dealDto.precioNormal,
                            descuentoPorcentaje = dealDto.descuento,
                            enlace = dealDto.enlace
                        )
                    }
                )
                Result.success(dominio)
            } else {
                Result.failure(Exception("Juego no encontrado"))
            }
        } else {
            Result.failure(result.exceptionOrNull() ?: Exception("Error desconocido"))
        }
    }

    /**
     * Descarga la lista de tiendas activas desde el servidor y las mapea al dominio.
     * Guarda la lista localmente en caché para evitar llamadas reduntantes, ya que rara vez cambia.
     *
     * @return Result con la lista de objetos [Tienda] disponibles.
     */
    override suspend fun obtenerTiendas(): Result<List<Tienda>> {
        tiendasCached?.let { return Result.success(it) }

        val result = apiRepo.obtenerTiendas()
        return if (result.isSuccess) {
            val dtoList = result.getOrThrow()
            val tiendasDominio = dtoList.map { dto ->
                Tienda(
                    id = dto.id,
                    nombre = dto.nombre,
                    iconoUrl = dto.iconoUrl
                )
            }
            tiendasCached = tiendasDominio
            Result.success(tiendasDominio)
        } else {
            Result.failure(result.exceptionOrNull() ?: Exception("Error desconocido"))
        }
    }
}
