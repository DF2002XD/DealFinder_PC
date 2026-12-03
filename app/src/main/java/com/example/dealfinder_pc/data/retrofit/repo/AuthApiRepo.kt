package com.example.dealfinder_pc.data.retrofit.repo

import com.example.dealfinder_pc.data.retrofit.network.NetworkModule
import com.example.dealfinder_pc.modelo.AuthRespuestaDTO
import com.example.dealfinder_pc.modelo.LoginRequestDTO
import com.example.dealfinder_pc.modelo.RecuperarRequestDTO
import com.example.dealfinder_pc.modelo.RegistroRequestDTO
import com.example.dealfinder_pc.modelo.RestablecerRequestDTO

/**
 * Implementación de las llamadas a la API de autenticación utilizando Retrofit.
 */
class AuthApiRepo : IAuthApiRepo {
    private val api = NetworkModule.apiService

    /**
     * Realiza la llamada de red POST para iniciar sesión.
     *
     * @param request Credenciales del usuario.
     * @return Result encapsulando un [AuthRespuestaDTO] con la info del usuario y su token.
     */
    override suspend fun iniciarSesion(request: LoginRequestDTO): Result<AuthRespuestaDTO> {
        return try {
            val response = api.login(request)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Error HTTP: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Realiza la llamada de red POST para registrar un nuevo usuario.
     *
     * @param request Datos del nuevo usuario.
     * @return Result encapsulando un [AuthRespuestaDTO] tras crear la cuenta.
     */
    override suspend fun registrarUsuario(request: RegistroRequestDTO): Result<AuthRespuestaDTO> {
        return try {
            val response = api.register(request)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                val errorBody = response.errorBody()?.string()
                println("Error en registrarUsuario: Código ${response.code()}, Cuerpo: $errorBody")
                Result.failure(Exception("Error HTTP: ${response.code()}"))
            }
        } catch (e: Exception) {
            println("Excepción en registrarUsuario: ${e.message}")
            e.printStackTrace()
            Result.failure(e)
        }
    }

    /**
     * Realiza la llamada POST para mandar un correo de recuperación al email especificado.
     *
     * @param email Correo al cual enviar el token de recuperación.
     * @return Result que evalúa la respuesta del servidor (éxito o error).
     */
    override suspend fun recuperarContrasenha(email: String): Result<Unit> {
        return try {
            val response = api.recoverPassword(RecuperarRequestDTO(correo = email))
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error al recuperar contraseña"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Realiza la llamada POST enviando el token recibido al correo y la nueva contraseña.
     *
     * @param request DTO con la nueva contraseña y el token de verificación.
     * @return Result de la operación, capturando fallos por tokens caducados (400/401/404).
     */
    override suspend fun restablecerContrasenha(request: RestablecerRequestDTO): Result<Unit> {
        return try {
            val response = api.resetPassword(request)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                if (response.code() == 400 || response.code() == 401 || response.code() == 404) {
                    Result.failure(Exception("Código de recuperación inválido o caducado"))
                } else {
                    Result.failure(Exception("Error al conectar con el servidor (${response.code()})"))
                }
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Notifica al servidor el cierre de sesión mediante una solicitud POST.
     *
     * @return Result que indica el éxito o fallo de la llamada HTTP.
     */
    override suspend fun cerrarSesion(): Result<Unit> {
        return try {
            val response = api.logout()
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error HTTP: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
