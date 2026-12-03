package com.example.dealfinder_pc.data.retrofit.repo

import com.example.dealfinder_pc.modelo.ActualizarPerfilRequestDTO
import com.example.dealfinder_pc.modelo.UsuarioRespuestaDTO

/**
 * Interfaz que define las llamadas de red para la gestión de cuenta de usuario a través de Retrofit.
 */
interface IUsuarioApiRepo {
    /**
     * Llama a la API para obtener los datos del perfil del usuario en sesión.
     *
     * @return [Result] con el DTO [UsuarioRespuestaDTO].
     */
    suspend fun obtenerPerfil(): Result<UsuarioRespuestaDTO>

    /**
     * Llama a la API para actualizar las preferencias y ajustes del usuario.
     *
     * @param request Datos modificados del perfil.
     * @return [Result] indicando el éxito de la actualización.
     */
    suspend fun actualizarPreferencias(request: ActualizarPerfilRequestDTO): Result<Unit>

    /**
     * Llama a la API para cambiar la dirección de correo electrónico del usuario.
     *
     * @param nuevoCorreo Nueva dirección de correo.
     * @return [Result] indicando el éxito del cambio de correo.
     */
    suspend fun cambiarCorreo(nuevoCorreo: String): Result<Unit>

    /**
     * Llama a la API para cambiar la contraseña actual del usuario por una nueva.
     *
     * @param actual Contraseña actual por motivos de seguridad.
     * @param nueva Nueva contraseña.
     * @return [Result] indicando el éxito del cambio de contraseña.
     */
    suspend fun cambiarContrasenha(actual: String, nueva: String): Result<Unit>
}
