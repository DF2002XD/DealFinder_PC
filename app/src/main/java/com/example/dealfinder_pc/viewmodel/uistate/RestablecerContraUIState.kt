package com.example.dealfinder_pc.viewmodel.uistate

/**
 * Representa el estado de la interfaz de usuario (UI State) para la pantalla de Restablecer Contraseña.
 *
 * @property codigo Código de verificación introducido por el usuario.
 * @property nuevaContrasena Nueva contraseña elegida por el usuario.
 * @property repetirContrasena Confirmación de la nueva contraseña.
 * @property errorMessage Mensaje de error a mostrar si el proceso falla.
 * @property isLoading Indica si se está enviando la solicitud para restablecer la contraseña al servidor.
 * @property isSuccess Indica si el restablecimiento de la contraseña fue exitoso.
 */
data class RestablecerContraUIState(
    val codigo: String = "",
    val nuevaContrasena: String = "",
    val repetirContrasena: String = "",
    val errorMessage: String? = null,
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false
)
