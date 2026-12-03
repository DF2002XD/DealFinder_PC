package com.example.dealfinder_pc.viewmodel.uistate

/**
 * Representa la información de una moneda en el estado de la interfaz de usuario.
 *
 * @property nombre Nombre de la moneda (ej. "Dólar estadounidense").
 * @property codigo Código ISO de la moneda (ej. "USD").
 */
data class MonedaUIState(
    val nombre: String,
    val codigo: String
)