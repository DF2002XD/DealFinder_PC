package com.example.dealfinder_pc.data.retrofit.network

import com.example.dealfinder_pc.modelo.ActualizarPerfilRequestDTO
import com.example.dealfinder_pc.modelo.AuthRespuestaDTO
import com.example.dealfinder_pc.modelo.CambiarContrasenaRequestDTO
import com.example.dealfinder_pc.modelo.DeseoRequestDTO
import com.example.dealfinder_pc.modelo.DeseoRespuestaDTO
import com.example.dealfinder_pc.modelo.JuegoRespuestaDTO
import com.example.dealfinder_pc.modelo.LoginRequestDTO
import com.example.dealfinder_pc.modelo.RegistroRequestDTO
import com.example.dealfinder_pc.modelo.UsuarioRespuestaDTO
import com.example.dealfinder_pc.modelo.TiendaRespuestaDTO
import com.example.dealfinder_pc.modelo.RecuperarRequestDTO
import com.example.dealfinder_pc.modelo.RestablecerRequestDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Interfaz que define todos los Endpoints de la API backend de la aplicación.
 * Mapea las operaciones HTTP a métodos suspendidos usando Retrofit.
 */
interface DealFinderApiService {

    // --- AUTH ---
    /**
     * Inicia sesión con las credenciales del usuario.
     *
     * @param request Petición con correo/usuario y contraseña.
     * @return Respuesta con el token JWT e información básica del usuario.
     */
    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequestDTO): Response<AuthRespuestaDTO>

    /**
     * Registra un nuevo usuario en la plataforma.
     *
     * @param request Datos del nuevo usuario (correo, contraseña, nombre).
     * @return Respuesta con los datos creados y el token de acceso.
     */
    @POST("api/auth/register")
    suspend fun register(@Body request: RegistroRequestDTO): Response<AuthRespuestaDTO>

    /**
     * Solicita la recuperación de contraseña enviando un correo al usuario.
     *
     * @param request Correo electrónico de la cuenta a recuperar.
     */
    @POST("api/auth/recover")
    suspend fun recoverPassword(@Body request: RecuperarRequestDTO): Response<Unit>

    /**
     * Restablece la contraseña utilizando el código de recuperación.
     *
     * @param request Token de recuperación y la nueva contraseña elegida.
     */
    @POST("api/auth/reset")
    suspend fun resetPassword(@Body request: RestablecerRequestDTO): Response<Unit>
    
    /**
     * Cierra la sesión activa invalidando el token JWT.
     */
    @POST("api/auth/logout")
    suspend fun logout(): Response<Unit>

    // --- USUARIO ---
    /**
     * Obtiene el perfil del usuario autenticado.
     *
     * @return Datos detallados del perfil.
     */
    @GET("api/user/profile")
    suspend fun getUserProfile(): Response<UsuarioRespuestaDTO>

    /**
     * Actualiza las preferencias del usuario (moneda, alertas de ofertas, etc).
     *
     * @param request Preferencias modificadas.
     */
    @PUT("api/user/profile")
    suspend fun updatePreferences(@Body request: ActualizarPerfilRequestDTO): Response<Unit>

    /**
     * Actualiza la dirección de correo electrónico del usuario.
     *
     * @param request Objeto con el nuevo correo electrónico a establecer.
     */
    @PUT("api/user/profile")
    suspend fun updateEmail(@Body request: ActualizarPerfilRequestDTO): Response<Unit>

    /**
     * Cambia la contraseña actual por una nueva.
     *
     * @param request Contraseña actual y nueva contraseña.
     */
    @PUT("api/user/profile/contrasena")
    suspend fun updatePassword(@Body request: CambiarContrasenaRequestDTO): Response<Unit>

    // --- OFERTAS (BFF que saca los datos de CheapShark) ---
    /**
     * Obtiene la lista de ofertas disponibles aplicando filtros de búsqueda y paginación.
     *
     * @param query Texto para buscar en el título del juego.
     * @param page Número de la página actual.
     * @param size Cantidad de resultados por página.
     * @param maxPrice Precio máximo de las ofertas.
     * @param onSale Filtrar solo juegos en rebaja.
     * @param sortBy Ordenar resultados por un criterio determinado (precio, ahorro, etc).
     * @param storeIds IDs de las tiendas a incluir en la búsqueda (separados por comas).
     * @return Página de ofertas con los metadatos de paginación.
     */
    @GET("api/deals")
    suspend fun getOfertas(
        @Query("query") query: String? = null,
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 40,
        @Query("maxPrice") maxPrice: Double? = null,
        @Query("onSale") onSale: Boolean? = null,
        @Query("sortBy") sortBy: String? = null,
        @Query("storeIds") storeIds: String? = null // Comma separated list of store IDs
    ): Response<com.example.dealfinder_pc.modelo.PaginaOfertasRespuestaDTO>

    /**
     * Obtiene información detallada sobre un juego, incluyendo precios históricos y en todas las tiendas disponibles.
     *
     * @param gameId Identificador único del juego.
     * @return Detalles completos del juego.
     */
    @GET("api/deals/{id}")
    suspend fun getDetallesJuego(@Path("id") gameId: String): Response<JuegoRespuestaDTO>

    /**
     * Devuelve una lista de todas las tiendas compatibles registradas en la API.
     *
     * @return Lista de información de tiendas.
     */
    @GET("api/stores")
    suspend fun getTiendas(): Response<List<TiendaRespuestaDTO>>

    // --- LISTA DE DESEOS ---
    /**
     * Obtiene todos los juegos añadidos a la lista de deseos del usuario activo.
     *
     * @return Lista de deseos con sus mejores precios actuales.
     */
    @GET("api/wishlist")
    suspend fun getWishlist(): Response<List<DeseoRespuestaDTO>>

    /**
     * Alterna (añade o quita) el estado de un juego en la lista de deseos.
     *
     * @param request Datos del juego a agregar/quitar.
     */
    @POST("api/wishlist/toggle")
    suspend fun toggleWishlistItem(@Body request: DeseoRequestDTO): Response<Unit>

    /**
     * Marca un juego como comprado y lo procesa acordemente en el sistema.
     *
     * @param gameId Identificador del juego adquirido.
     */
    @POST("api/wishlist/{id}/purchase")
    suspend fun markAsPurchased(@Path("id") gameId: String): Response<Unit>
}
