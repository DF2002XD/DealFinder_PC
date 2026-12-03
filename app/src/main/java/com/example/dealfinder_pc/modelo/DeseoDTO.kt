package com.example.dealfinder_pc.modelo

/**
 * Data Transfer Object devuelto por el servidor con los detalles de un juego en la lista de deseos.
 *
 * @property id Identificador interno del registro de la lista de deseos.
 * @property gameId Identificador del juego (generalmente proveniente de la API externa).
 * @property titulo Título o nombre del juego.
 * @property thumbUrl URL de la imagen de portada o miniatura del juego.
 * @property precioReferencia Precio al que estaba el juego o que se usa como base.
 * @property fechaAlta Fecha en la que se añadió a la lista de deseos (formato ISO).
 */
data class DeseoRespuestaDTO(
    val id: Long,
    val gameId: String,
    val titulo: String,
    val thumbUrl: String,
    val precioReferencia: Double,
    val fechaAlta: String // Viene como cadena ISO desde Spring Boot (LocalDateTime)
)

/**
 * Data Transfer Object para enviar un juego y agregarlo a la lista de deseos.
 *
 * @property gameId Identificador único del juego.
 * @property titulo Nombre del juego.
 * @property thumbUrl Enlace a la miniatura del juego.
 * @property precioReferencia Precio a partir del cual se toma como referencia para avisos o mostrar en la tarjeta.
 */
data class DeseoRequestDTO(
    val gameId: String,
    val titulo: String,
    val thumbUrl: String,
    val precioReferencia: Double
)
