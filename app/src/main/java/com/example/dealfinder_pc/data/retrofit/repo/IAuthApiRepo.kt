package com.example.dealfinder_pc.data.retrofit.repo

import com.example.dealfinder_pc.modelo.AuthRespuestaDTO
import com.example.dealfinder_pc.modelo.LoginRequestDTO
import com.example.dealfinder_pc.modelo.RegistroRequestDTO
import com.example.dealfinder_pc.modelo.RestablecerRequestDTO

/**
 * Interfaz que define las llamadas de red para la autenticación a través de Retrofit.
 */
interface IAuthApiRepo {
    /**
     * Llama a la API para iniciar sesión.
     *
     * @param request Datos de inicio de sesión (email y contraseña).
     * @return [Result] con el DTO de respuesta [AuthRespuestaDTO] que incluye los datos del usuario y el token de acceso.
     */
    suspend fun iniciarSesion(request: LoginRequestDTO): Result<AuthRespuestaDTO>

    /**
     * Llama a la API para registrar a un nuevo usuario.
     *
     * @param request Datos del nuevo usuario (nombre, correo, contraseña, moneda).
     * @return [Result] con el DTO de respuesta [AuthRespuestaDTO].
     */
    suspend fun registrarUsuario(request: RegistroRequestDTO): Result<AuthRespuestaDTO>

    /**
     * Llama a la API para solicitar la recuperación de contraseña de una cuenta.
     *
     * @param email Correo electrónico de la cuenta.
     * @return [Result] indicando si el correo de recuperación se envió con éxito.
     */
    suspend fun recuperarContrasenha(email: String): Result<Unit>

    /**
     * Llama a la API para restablecer la contraseña utilizando un token o código.
     *
     * @param request DTO con el token de recuperación y la nueva contraseña elegida.
     * @return [Result] indicando si el cambio fue exitoso.
     */
    suspend fun restablecerContrasenha(request: RestablecerRequestDTO): Result<Unit>

    /**
     * Llama a la API para invalidar el token actual y cerrar la sesión.
     *
     * @return [Result] indicando si la operación se realizó correctamente.
     */
    suspend fun cerrarSesion(): Result<Unit>
}
