package co.edu.cecar.appsmartbooks.Models

import kotlinx.serialization.Serializable

@Serializable
data class Libro(
    val id: String = "",
    val nombre: String,
    val nivel: String,       // Ej: A1, A2, B1, B2
    val tipo: String,        // Ej: Student Book, Workbook
    val edicion: String,     // Ej: Primera, Segunda
    val lote: String,        // Regla: Clave única combinada con el libro
    val unidades: Int,
    val valorCompra: Double,
    val valorVenta: Double
)