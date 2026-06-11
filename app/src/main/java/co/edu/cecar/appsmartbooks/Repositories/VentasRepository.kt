package co.edu.cecar.appsmartbooks.Repositories

import co.edu.cecar.appsmartbooks.Models.VentaResumen
import co.edu.cecar.appsmartbooks.Models.VentaDetalle
import co.edu.cecar.appsmartbooks.network.HttpClientProvider
import co.edu.cecar.appsmartbooks.network.SessionManager
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.http.isSuccess

class VentasRepository {
    private val client = HttpClientProvider.client
    private val BASE_URL = "https://api.smartbooks.cecar.cloud/api"

    suspend fun listarVentas(): Result<List<VentaResumen>> = runCatching {
        client.get("$BASE_URL/Ventas") {
            // Agregamos el token si existe, siguiendo la especificación técnica
            SessionManager.token?.let {
                header("Authorization", "Bearer $it")
            }
        }.also {
            check(it.status.isSuccess()) { "Error al obtener ventas: ${it.status.value}" }
        }.body<List<VentaResumen>>()
    }

    suspend fun obtenerDetalleVenta(id: String): Result<VentaDetalle> = runCatching {
        client.get("$BASE_URL/Ventas/$id") {
            SessionManager.token?.let {
                header("Authorization", "Bearer $it")
            }
        }.also {
            check(it.status.isSuccess()) { "Error al obtener detalle: ${it.status.value}" }
        }.body<VentaDetalle>()
    }
}
