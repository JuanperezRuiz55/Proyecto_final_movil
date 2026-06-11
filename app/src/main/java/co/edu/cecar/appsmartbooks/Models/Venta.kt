package co.edu.cecar.appsmartbooks.Models

import kotlinx.serialization.Serializable

@Serializable
data class VentaResumen(
    val id: String = "",
    val fecha: String = "",
    val clienteNombre: String = "",
    val total: Double = 0.0
)

@Serializable
data class VentaDetalle(
    val id: String = "",
    val fecha: String = "",
    val clienteNombre: String = "",
    val clienteIdentificacion: String = "",
    val items: List<VentaItem> = emptyList(),
    val total: Double = 0.0,
    val numeroComprobante: String = ""
)

@Serializable
data class VentaItem(
    val libroId: String = "",
    val libroNombre: String = "",
    val loteCodigo: String = "",
    val cantidad: Int = 0,
    val precioUnitario: Double = 0.0,
    val subtotal: Double = 0.0
)