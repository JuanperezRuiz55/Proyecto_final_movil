package co.edu.cecar.appsmartbooks.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class LibroDto(
    val id: Int? = 0,
    val nombre: String? = "",
    val nivel: String? = "",
    val tipo: String? = "",
    val edicion: String? = "",
    val lote: Int? = null,
    val unidades: Int? = 0,
    val stock: Int? = 0, // Campo adicional que suele venir en el GET
    val valorCompra: Double? = 0.0,
    val valorVentaPublico: Double? = 0.0
)
