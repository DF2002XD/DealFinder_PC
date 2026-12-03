package com.example.dealfinder_pc.data

/**
 * Modelo de dominio con información ampliada de un juego.
 *
 * @property id Identificador único del juego.
 * @property titulo Título del juego.
 * @property urlImagen URL de la imagen principal del juego.
 * @property minimoHistoricoPrecio Precio mínimo histórico registrado para este juego.
 * @property minimoHistoricoFecha Marca de tiempo (timestamp) de cuándo se registró el precio mínimo histórico.
 * @property estaEnDeseos Indica si el juego se encuentra actualmente en la lista de deseos del usuario.
 * @property ofertasTiendas Lista de ofertas disponibles para este juego en diferentes tiendas representadas por [DealTienda].
 */
data class DetallesJuego(
    val id: String,
    val titulo: String,
    val urlImagen: String,
    val minimoHistoricoPrecio: Double,
    val minimoHistoricoFecha: Long,
    val estaEnDeseos: Boolean,
    val ofertasTiendas: List<DealTienda>
)

/**
 * Modelo de dominio para representar el precio de un juego en una tienda específica.
 *
 * @property idOferta Identificador único de la oferta específica.
 * @property idTienda Identificador de la tienda que ofrece el juego.
 * @property nombreTienda Nombre de la tienda donde está disponible la oferta.
 * @property precioActual Precio actual del juego en esta tienda.
 * @property precioNormal Precio original sin descuentos en esta tienda.
 * @property descuentoPorcentaje Porcentaje de rebaja aplicado en esta tienda.
 * @property enlace Enlace opcional directo a la página de la tienda para comprar el juego.
 */
data class DealTienda(
    val idOferta: String,
    val idTienda: String,
    val nombreTienda: String,
    val precioActual: Double,
    val precioNormal: Double,
    val descuentoPorcentaje: Double,
    val enlace: String? = null
)
