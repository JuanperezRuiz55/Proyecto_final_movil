package co.edu.cecar.appsmartbooks.Models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class InventarioItem(
    @SerialName("nombreLibro") val nombre: String? = "Libro sin nombre",
    @SerialName("nivelLibro") val nivel: String? = "N/A",
    @SerialName("tipoLibro") val tipo: String? = "General",
    @SerialName("edicionLibro") val edicion: String? = "S/E",
    @SerialName("stockDisponible") val unidades: Int? = 0,
    @SerialName("lote") val lote: Int? = 0,
    val stockMinimoAlerta: Int? = 5
)