package com.example.dealfinder_pc.data.repository

import com.example.dealfinder_pc.data.Usuario
import com.example.dealfinder_pc.data.retrofit.repo.IUsuarioApiRepo
import com.example.dealfinder_pc.data.retrofit.repo.UsuarioApiRepo
import com.example.dealfinder_pc.modelo.ActualizarPerfilRequestDTO

/**
 * Implementación del repositorio de usuario.
 * Recupera el perfil desde la API y lo convierte al modelo de dominio.
 *
 * @param apiRepo Repositorio de la API de usuario.
 */
class UsuarioRepository(
    private val apiRepo: IUsuarioApiRepo = UsuarioApiRepo()
) : IUsuarioRepository {

    /**
     * Solicita la información del usuario autenticado a la API y la convierte al modelo de dominio [Usuario].
     *
     * @return Result con el perfil del [Usuario] o error si no se encuentra/está caducada la sesión.
     */
    override suspend fun obtenerPerfil(): Result<Usuario> {
        val result = apiRepo.obtenerPerfil()
        return if (result.isSuccess) {
            val dto = result.getOrNull()
            if (dto != null) {
                Result.success(
                    Usuario(
                        id = dto.id.toString(),
                        nombreUsuario = dto.nombreUsuario,
                        correo = dto.correo,
                        token = "", // Not provided by profile API anymore
                        presupuestoMensual = null,
                        monedaPreferida = dto.moneda,
                        tiendasPreferidas = dto.tiendasPreferidas ?: emptyList(),
                        alertasActivadas = dto.avisosOfertas
                    )
                )
            } else {
                Result.failure(Exception("Perfil no encontrado"))
            }
        } else {
            Result.failure(result.exceptionOrNull() ?: Exception("Error al cargar perfil"))
        }
    }

    /**
     * Actualiza configuraciones generales del perfil del usuario (como moneda o tiendas preferidas).
     *
     * @param request Datos combinados de las preferencias a modificar.
     * @return Result que indica éxito o fallo de la actualización.
     */
    override suspend fun actualizarPreferencias(request: ActualizarPerfilRequestDTO): Result<Unit> {
        return apiRepo.actualizarPreferencias(request)
    }

    /**
     * Reemplaza el correo electrónico ligado a la cuenta del usuario.
     *
     * @param nuevoCorreo Nueva dirección de email a establecer.
     * @return Result exitoso si la API validó y aplicó el cambio correctamente.
     */
    override suspend fun cambiarCorreo(nuevoCorreo: String): Result<Unit> {
        return apiRepo.cambiarCorreo(nuevoCorreo)
    }

    /**
     * Cambia la contraseña actual de la cuenta, previa verificación de la contraseña anterior.
     *
     * @param actual Contraseña actual para autenticar el cambio.
     * @param nueva Nueva contraseña que se asignará a la cuenta.
     * @return Result de la operación, devuelve error si la contraseña actual no es válida.
     */
    override suspend fun cambiarContrasenha(actual: String, nueva: String): Result<Unit> {
        return apiRepo.cambiarContrasenha(actual, nueva)
    }
}
