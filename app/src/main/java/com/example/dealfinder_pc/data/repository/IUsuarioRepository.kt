package com.example.dealfinder_pc.data.repository

import com.example.dealfinder_pc.data.Usuario
import com.example.dealfinder_pc.modelo.ActualizarPerfilRequestDTO

/**
 * Interfaz que define las operaciones relacionadas con el perfil del usuario.
 */
interface IUsuarioRepository {
    /**
     * Obtiene los datos del perfil del usuario autenticado.
     *
     * @return [Result] con los datos del [Usuario].
     */
    suspend fun obtenerPerfil(): Result<Usuario>

    /**
     * Actualiza las preferencias o información básica del usuario.
     *
     * @param request DTO con los datos actualizados del perfil.
     * @return [Result] indicando el éxito o fallo de la operación.
     */
    suspend fun actualizarPreferencias(request: ActualizarPerfilRequestDTO): Result<Unit>

    /**
     * Cambia la dirección de correo electrónico del usuario.
     *
     * @param nuevoCorreo Nueva dirección de correo electrónico.
     * @return [Result] indicando el éxito o fallo de la operación.
     */
    suspend fun cambiarCorreo(nuevoCorreo: String): Result<Unit>

    /**
     * Cambia la contraseña del usuario.
     *
     * @param actual Contraseña actual del usuario.
     * @param nueva Nueva contraseña que se desea establecer.
     * @return [Result] indicando el éxito o fallo de la operación.
     */
    suspend fun cambiarContrasenha(actual: String, nueva: String): Result<Unit>
}
