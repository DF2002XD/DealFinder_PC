package com.example.dealfinder_pc.data

/**
 * Modelo de dominio para una Oferta.
 *
 * @property id Identificador único de la oferta.
 * @property titulo Título del juego en oferta.
 * @property precioRebajado Precio del juego con el descuento aplicado.
 * @property precioOriginal Precio base o normal del juego sin descuentos.
 * @property descuentoPorcentaje Porcentaje de descuento aplicado a la oferta.
 * @property urlImagen URL de la imagen promocional o de portada del juego.
 * @property nombreTienda Nombre de la tienda que ofrece este descuento.
 * @property puntuacionMetacritic Puntuación en Metacritic del juego, si está disponible.
 */
data class Oferta(
    val id: String,
    val titulo: String,
    val precioRebajado: Double,
    val precioOriginal: Double,
    val descuentoPorcentaje: Double,
    val urlImagen: String,
    val nombreTienda: String,
    val puntuacionMetacritic: Int?
)

/**
 * Modelo de dominio para la paginación de ofertas.
 *
 * @property ofertas Lista de [Oferta] obtenidas en la página actual.
 * @property hayMas Indica si existen más páginas de ofertas disponibles.
 */
data class PaginaOferta(
    val ofertas: List<Oferta>,
    val hayMas: Boolean
)

/**
 * Modelo de dominio que representa una tienda.
 *
 * @property id Identificador único de la tienda.
 * @property nombre Nombre de la tienda digital.
 * @property iconoUrl URL opcional del icono o logo de la tienda.
 */
data class Tienda(
    val id: String,
    val nombre: String,
    val iconoUrl: String? = null
)
