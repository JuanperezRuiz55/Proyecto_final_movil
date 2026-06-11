package co.edu.cecar.appsmartbooks.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DashboardDto(
    val totalClientes: Int? = 0,
    val totalLibros: Int? = 0,
    @SerialName("cantVentasMes") val ventasMes: Int? = 0,
    @SerialName("totalVentasMes") val ingresosMes: Double? = 0.0,
    val ventasHoy: List<VentaRecienteDto>? = emptyList()
)

@Serializable
data class VentaRecienteDto(
    val id: String? = "",
    val numeroComprobante: String? = "",
    val cliente: String? = "",
    val monto: Double? = 0.0,
    val total: Double? = 0.0,
    val fecha: String? = ""
)
