package com.example.dealfinder_pc.data.repository

import com.example.dealfinder_pc.data.Usuario
import com.example.dealfinder_pc.modelo.LoginRequestDTO
import com.example.dealfinder_pc.modelo.RegistroRequestDTO
import com.example.dealfinder_pc.modelo.RestablecerRequestDTO

/**
 * Interfaz que define las operaciones de autenticación.
 */
interface IAuthRepository {
    /**
     * Inicia sesión con las credenciales proporcionadas.
     *
     * @param request DTO con los datos de inicio de sesión.
     * @return [Result] con el [Usuario] autenticado si tiene éxito.
     */
    suspend fun iniciarSesion(request: LoginRequestDTO): Result<Usuario>

    /**
     * Registra un nuevo usuario en el sistema.
     *
     * @param request DTO con la información de registro del usuario.
     * @return [Result] con el [Usuario] recién registrado si tiene éxito.
     */
    suspend fun registrarUsuario(request: RegistroRequestDTO): Result<Usuario>

    /**
     * Envía un correo electrónico para recuperar la contraseña.
     *
     * @param email Correo electrónico asociado a la cuenta.
     * @return [Result] indicando éxito o error de la operación.
     */
    suspend fun recuperarContrasenha(email: String): Result<Unit>

    /**
     * Restablece la contraseña utilizando el código o token de recuperación.
     *
     * @param request DTO con el token de recuperación y la nueva contraseña.
     * @return [Result] indicando éxito o error de la operación.
     */
    suspend fun restablecerContrasenha(request: RestablecerRequestDTO): Result<Unit>

    /**
     * Cierra la sesión del usuario actual.
     *
     * @return [Result] indicando éxito o error de la operación.
     */
    suspend fun cerrarSesion(): Result<Unit>
}
