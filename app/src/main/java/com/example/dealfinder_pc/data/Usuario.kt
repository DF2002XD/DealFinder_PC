package com.example.dealfinder_pc.data

/**
 * Modelo de dominio que representa al usuario actual.
 *
 * @property id Identificador único del usuario.
 * @property nombreUsuario Nombre de usuario elegido por el usuario.
 * @property correo Correo electrónico asociado a la cuenta.
 * @property token Token de autenticación del usuario.
 * @property presupuestoMensual Presupuesto límite mensual establecido por el usuario (opcional).
 * @property monedaPreferida Moneda seleccionada por el usuario para mostrar los precios.
 * @property tiendasPreferidas Lista de IDs de las tiendas preferidas del usuario.
 * @property alertasActivadas Indica si el usuario tiene activadas las notificaciones o alertas.
 */
data class Usuario(
    val id: String,
    val nombreUsuario: String,
    val correo: String,
    val token: String,
    val presupuestoMensual: Double?,
    val monedaPreferida: String,
    val tiendasPreferidas: List<String>,
    val alertasActivadas: Boolean
)
