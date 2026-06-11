package co.edu.cecar.appsmartbooks.Models

data class DashboardMetrics(
    val totalClientes: String,
    val librosRegistrados: String,
    val ventasMes: String,
    val ingresosMes: String
)

data class VentaReciente(
    val id: String,
    val cliente: String,
    val monto: String,
    val hora: String
)