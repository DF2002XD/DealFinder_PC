@file:Suppress("unused", "ConstPropertyName", "PackageName")
package com.example.dealfinder_pc.vista.navegacion

/**
 * Objeto que define las rutas de navegación utilizadas en la aplicación.
 * Proporciona constantes para las rutas estáticas y funciones auxiliares para construir rutas que requieren parámetros.
 */
object Rutas {
    // Rutas sin menú inferior (Onboarding / Autenticación)
    const val Login = "login"
    const val Registro = "registro"
    const val RecuperarContrasenha = "recuperar_contrasenha"

    // Rutas con menú inferior (Main App)
    const val Ofertas = "ofertas"
    const val Deseos = "deseos"
    const val Presupuesto = "presupuesto"
    const val Perfil = "perfil"

    // Rutas de Detalles / Formularios internos
    const val DetallesOferta = "detalles_oferta/{idOferta}"
    const val RestablecerContrasenha = "restablecer_contrasena/{correo}"
    const val Filtros = "filtros" // AÑADIDO
    const val Cuenta = "cuenta"
    const val TiendasFiltro = "tiendas_filtro"
    const val Moneda = "moneda"

    // Funciones auxiliares para rutas con parámetros
    /**
     * Construye la ruta para navegar a los detalles de una oferta específica.
     * @param id Identificador único de la oferta (juego).
     * @return Cadena con la ruta formateada "detalles_oferta/{id}".
     */
    fun detallesOferta(id: String) = "detalles_oferta/$id"

    /**
     * Construye la ruta para navegar a la pantalla de restablecimiento de contraseña.
     * El correo es codificado para enviarse de forma segura en la URL de navegación.
     * @param correo El correo electrónico al que se enviará el restablecimiento.
     * @return Cadena con la ruta formateada "restablecer_contrasena/{encodedEmail}".
     */
    fun restablecerContrasenha(correo: String): String {
        val encodedEmail = android.net.Uri.encode(correo)
        return "restablecer_contrasena/$encodedEmail"
    }
}