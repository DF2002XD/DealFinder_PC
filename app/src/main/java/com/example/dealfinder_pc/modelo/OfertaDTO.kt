package com.example.dealfinder_pc.modelo

/**
 * Data Transfer Object que representa una oferta concreta devuelta por la API.
 *
 * @property dealId Identificador único de la oferta (deal).
 * @property gameId Identificador único del juego asociado a esta oferta.
 * @property titulo Nombre del juego.
 * @property thumbUrl Enlace a la imagen o miniatura del juego.
 * @property tiendaId Identificador de la tienda que ofrece esta oferta.
 * @property tiendaNombre Nombre de la tienda.
 * @property precioOferta Precio rebajado actual.
 * @property precioNormal Precio original sin descuento.
 * @property descuento Porcentaje de descuento aplicado.
 * @property metacritic Puntuación de Metacritic (si está disponible).
 * @property enOferta Indica si realmente se considera una oferta o descuento activo.
 * @property enlace URL directa para acceder a la oferta en la tienda.
 */
data class OfertaRespuestaDTO(
    val dealId: String,
    val gameId: String,
    val titulo: String,
    val thumbUrl: String,
    val tiendaId: String,
    val tiendaNombre: String,
    val precioOferta: Double,
    val precioNormal: Double,
    val descuento: Double,
    val metacritic: Int?,
    val enOferta: Boolean,
    val enlace: String
)

/**
 * Data Transfer Object que agrupa una lista de ofertas con información de paginación.
 *
 * @property ofertas Lista de [OfertaRespuestaDTO] devueltas en la página actual.
 * @property pagina Número de página actual.
 * @property tamanio Cantidad de elementos por página solicitados.
 * @property totalPaginas Cantidad total de páginas disponibles.
 * @property hayMas Indica si existen páginas siguientes.
 * @property moneda Divisa en la que están expresados los precios (ej: "USD", "EUR").
 */
data class PaginaOfertasRespuestaDTO(
    val ofertas: List<OfertaRespuestaDTO>,
    val pagina: Int,
    val tamanio: Int,
    val totalPaginas: Int,
    val hayMas: Boolean,
    val moneda: String
)

/**
 * Data Transfer Object que expone información detallada de un juego y todas sus ofertas disponibles.
 *
 * @property id Identificador interno en nuestro backend (puede ser nulo si solo viene de API externa).
 * @property gameId Identificador oficial del juego.
 * @property titulo Nombre del videojuego.
 * @property thumbUrl URL de la imagen.
 * @property minimoHistorico El precio más bajo jamás registrado.
 * @property fechaMinimoHistorico Fecha en la que se alcanzó el precio mínimo histórico (en formato texto/ISO).
 * @property enDeseos Indica si el usuario actual tiene este juego guardado en su lista de deseos.
 * @property moneda Moneda utilizada para mostrar los precios.
 * @property ofertas Colección de [OfertaTiendaRespuestaDTO] correspondientes a las tiendas donde está listado.
 */
data class JuegoRespuestaDTO(
    val id: String?,
    val gameId: String?,
    val titulo: String,
    val thumbUrl: String,
    val minimoHistorico: Double, // Cambiado para que coincida con tu JSON
    val fechaMinimoHistorico: String, // Cambiado para que coincida con tu JSON (Viene como String, no Long)
    val enDeseos: Boolean,
    val moneda: String,
    val ofertas: List<OfertaTiendaRespuestaDTO>
)

/**
 * Data Transfer Object que representa el precio de un juego dentro del listado de detalles por tienda.
 *
 * @property dealId Identificador de la oferta.
 * @property tiendaId Identificador interno de la tienda.
 * @property tiendaNombre Nombre de la tienda proveedora (ej: Steam, Epic).
 * @property precio Precio de oferta actual.
 * @property precioNormal Precio base o sin descuento.
 * @property descuento Porcentaje descontado.
 * @property enlace Enlace o link a la tienda.
 */
data class OfertaTiendaRespuestaDTO(
    val dealId: String,
    val tiendaId: String,
    val tiendaNombre: String,
    val precio: Double,
    val precioNormal: Double,
    val descuento: Double,
    val enlace: String
)

/**
 * Data Transfer Object de una tienda soportada por la API.
 *
 * @property id Identificador único de la tienda.
 * @property nombre Nombre de la tienda.
 * @property iconoUrl URL con el logotipo o icono de la tienda (puede ser nula).
 */
data class TiendaRespuestaDTO(
    val id: String,
    val nombre: String,
    val iconoUrl: String?
)
