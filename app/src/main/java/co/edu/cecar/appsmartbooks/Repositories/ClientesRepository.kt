package co.edu.cecar.appsmartbooks.Repositories

import co.edu.cecar.appsmartbooks.Models.Cliente
import co.edu.cecar.appsmartbooks.network.HttpClientProvider
import co.edu.cecar.appsmartbooks.network.SessionManager
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.isSuccess

class ClientesRepository {
    private val client = HttpClientProvider.client
    private val BASE_URL = "https://api.smartbooks.cecar.cloud/api"

    suspend fun listarClientes(query: String = ""): Result<List<Cliente>> = runCatching {
        val url = if (query.isEmpty()) "$BASE_URL/Clientes" else "$BASE_URL/Clientes?nombres=$query"
        client.get(url) {
            SessionManager.token?.let {
                header("Authorization", "Bearer $it")
            }
        }.also {
            check(it.status.isSuccess()) { "Error al obtener clientes: ${it.status.value}" }
        }.body<List<Cliente>>()
    }

    suspend fun obtenerDetalleCliente(identificacion: String): Result<Cliente> = runCatching {
        client.get("$BASE_URL/Clientes/$identificacion") {
            SessionManager.token?.let {
                header("Authorization", "Bearer $it")
            }
        }.also {
            check(it.status.isSuccess()) { "Error al obtener detalle del cliente: ${it.status.value}" }
        }.body<Cliente>()
    }

    suspend fun actualizarCliente(identificacion: String, cliente: Cliente): Result<Unit> = runCatching {
        client.put("$BASE_URL/Clientes/$identificacion") {
            contentType(ContentType.Application.Json)
            SessionManager.token?.let {
                header("Authorization", "Bearer $it")
            }
            setBody(cliente)
        }.also {
            check(it.status.isSuccess()) { "Error al actualizar cliente: ${it.status.value}" }
        }
    }
}
