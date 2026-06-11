package co.edu.cecar.appsmartbooks.Models

import kotlinx.serialization.Serializable

@Serializable
data class Lote(
    val id: String? = "",
    val lote: String? = "", // Cambiado a String para mayor flexibilidad
    val actual: String? = "No"
)