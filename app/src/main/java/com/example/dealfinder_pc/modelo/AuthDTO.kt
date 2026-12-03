package com.example.dealfinder_pc.modelo

/**
 * Data Transfer Object para registrar un nuevo usuario.
 *
 * @property nombreUsuario Nombre de usuario elegido.
 * @property correo Correo electrónico del usuario.
 * @property contrasena Contraseña seleccionada.
 */
data class RegistroRequestDTO(
    val nombreUsuario: String,
    val correo: String,
    val contrasena: String
)

/**
 * Data Transfer Object para realizar un inicio de sesión.
 *
 * @property correo Correo electrónico del usuario.
 * @property contrasena Contraseña del usuario.
 * @property mantenerSesion Indica si la sesión debe recordarse tras reiniciar la app.
 */
data class LoginRequestDTO(
    val correo: String,
    val contrasena: String,
    val mantenerSesion: Boolean
)

// TODO: Para un futuro refresco automático de sesión sin pedir clave.
// data class TokenRequestDTO(
//     val refreshToken: String
// )

/**
 * Data Transfer Object para solicitar la recuperación de contraseña.
 *
 * @property correo Correo al cual enviar el token de recuperación.
 */
data class RecuperarRequestDTO(
    val correo: String
)

/**
 * Data Transfer Object para restablecer la contraseña de un usuario.
 *
 * @property correo Correo del usuario que restablece la contraseña.
 * @property token Código o token de recuperación recibido por el usuario.
 * @property nuevaContrasena Nueva contraseña que se desea establecer.
 */
data class RestablecerRequestDTO(
    val correo: String,
    val token: String,
    val nuevaContrasena: String
)

/**
 * Data Transfer Object que devuelve el servidor tras un login o registro exitoso.
 *
 * @property accessToken Token de acceso principal (JWT) para realizar peticiones autenticadas.
 * @property refreshToken Token para renovar la sesión cuando caduque el accessToken.
 * @property expiraEnSegundos Tiempo de vida del accessToken.
 * @property usuario Objeto con la información pública del usuario.
 */
data class AuthRespuestaDTO(
    val accessToken: String,
    val refreshToken: String,
    val expiraEnSegundos: Long,
    val usuario: UsuarioRespuestaDTO
)
