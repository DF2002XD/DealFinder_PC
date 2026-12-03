package com.example.dealfinder_pc.data

/**
 * Modelo de dominio para un juego guardado en la lista de deseos.
 *
 * @property id Identificador único del juego en la lista de deseos.
 * @property titulo Título del juego.
 * @property urlImagen URL de la imagen de portada o miniatura del juego.
 * @property mejorPrecioActual El precio más bajo disponible actualmente para este juego.
 * @property fechaAgregado Marca de tiempo (timestamp) que indica cuándo se agregó el juego a la lista de deseos.
 */
data class Deseo(
    val id: String,
    val titulo: String,
    val urlImagen: String,
    val mejorPrecioActual: Double,
    val fechaAgregado: Long
)
