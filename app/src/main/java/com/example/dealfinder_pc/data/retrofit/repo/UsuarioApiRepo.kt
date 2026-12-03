package com.example.dealfinder_pc.data.retrofit.repo

import com.example.dealfinder_pc.data.retrofit.network.NetworkModule
import com.example.dealfinder_pc.modelo.ActualizarPerfilRequestDTO
import com.example.dealfinder_pc.modelo.CambiarContrasenaRequestDTO
import com.example.dealfinder_pc.modelo.UsuarioRespuestaDTO

/**
 * Implementación de las llamadas a la API de usuario utilizando Retrofit.
 */
class UsuarioApiRepo : IUsuarioApiRepo {
    private val api = NetworkModule.apiService

    /**
     * Llama al endpoint de la API para obtener el perfil público del usuario autenticado.
     *
     * @return Result que encapsula un [UsuarioRespuestaDTO] con la información si la llamada tuvo éxito.
     */
    override suspend fun obtenerPerfil(): Result<UsuarioRespuestaDTO> {
        return try {
            val response = api.getUserProfile()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                println("Error en obtenerPerfil: Código ${response.code()}, Cuerpo: ${response.errorBody()?.string()}")
                Result.failure(Exception("Error HTTP: ${response.code()}"))
            }
        } catch (e: Exception) {
            println("Excepción en obtenerPerfil: ${e.message}")
            Result.failure(e)
        }
    }

    /**
     * Llama al endpoint de la API para actualizar masivamente las preferencias generales de perfil.
     *
     * @param request Las nuevas preferencias que se quieren aplicar.
     * @return Result marcando el fin exitoso de la operación o informando del código de error.
     */
    override suspend fun actualizarPreferencias(request: ActualizarPerfilRequestDTO): Result<Unit> {
        return try {
            val response = api.updatePreferences(request)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                println("Error en actualizarPreferencias: Código ${response.code()}, Cuerpo: ${response.errorBody()?.string()}")
                Result.failure(Exception("Error HTTP: ${response.code()}"))
            }
        } catch (e: Exception) {
            println("Excepción en actualizarPreferencias: ${e.message}")
            Result.failure(e)
        }
    }

    /**
     * Llama al endpoint especializado de la API para cambiar solo la dirección de correo.
     *
     * @param nuevoCorreo Dirección nueva.
     * @return Result devolviendo error si el correo estuviera repetido o en uso.
     */
    override suspend fun cambiarCorreo(nuevoCorreo: String): Result<Unit> {
        return try {
            val request = ActualizarPerfilRequestDTO(correo = nuevoCorreo, moneda = null, avisosOfertas = null, tiendasPreferidas = null)
            val response = api.updateEmail(request)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error al cambiar correo. Es posible que el correo ya esté en uso."))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Llama al endpoint de la API diseñado para modificar la contraseña del usuario.
     *
     * @param actual Contraseña actual para autenticación de seguridad.
     * @param nueva Contraseña definitiva.
     * @return Result informando del éxito o un error si la contraseña actual no es correcta.
     */
    override suspend fun cambiarContrasenha(actual: String, nueva: String): Result<Unit> {
        return try {
            val request = CambiarContrasenaRequestDTO(actual, nueva)
            val response = api.updatePassword(request)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error al cambiar contraseña. Comprueba que tu contraseña actual es correcta."))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
