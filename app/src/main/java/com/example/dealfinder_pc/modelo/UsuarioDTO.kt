package com.example.dealfinder_pc.modelo

/**
 * Data Transfer Object que representa el perfil público del usuario enviado desde el servidor.
 *
 * @property id ID del usuario en la base de datos.
 * @property nombreUsuario Nombre o alias del usuario.
 * @property correo Correo electrónico registrado.
 * @property moneda Moneda preferida para mostrar precios (ej: "EUR", "USD").
 * @property avisosOfertas Indica si tiene habilitadas las notificaciones de alerta de bajada de precios.
 * @property tiendasPreferidas Lista opcional de identificadores de tiendas favoritas que el usuario prefiere ver.
 */
data class UsuarioRespuestaDTO(
    val id: Long,
    val nombreUsuario: String,
    val correo: String,
    val moneda: String,
    val avisosOfertas: Boolean,
    val tiendasPreferidas: List<String>? = null,
)

/**
 * Data Transfer Object para enviar un cambio en la configuración o datos del usuario al backend.
 * Todos los campos son opcionales, permitiendo actualizaciones parciales.
 *
 * @property correo Nuevo correo a actualizar (opcional).
 * @property moneda Nueva moneda preferida (opcional).
 * @property avisosOfertas Activa o desactiva alertas (opcional).
 * @property tiendasPreferidas Lista de tiendas que quiere guardar como preferidas (opcional).
 */
data class ActualizarPerfilRequestDTO(
    val correo: String?,
    val moneda: String?,
    val avisosOfertas: Boolean?,
    val tiendasPreferidas: List<String>? = null,
)

/**
 * Data Transfer Object para el cambio de la contraseña de un usuario autenticado.
 *
 * @property actual Contraseña que tiene actualmente el usuario.
 * @property nueva Nueva contraseña a asignar a la cuenta.
 */
data class CambiarContrasenaRequestDTO(
    val actual: String,
    val nueva: String
)

// TODO: Para futuras features de sincronización, podría usarse TiendasRequestDTO.
// data class TiendasRequestDTO(
//     val tiendaIds: List<String>
// )
