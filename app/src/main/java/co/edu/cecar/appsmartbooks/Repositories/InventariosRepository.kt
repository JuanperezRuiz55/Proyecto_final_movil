package co.edu.cecar.appsmartbooks.Repositories

import co.edu.cecar.appsmartbooks.Models.Lote
import co.edu.cecar.appsmartbooks.Models.InventarioItem
import co.edu.cecar.appsmartbooks.network.HttpClientProvider
import co.edu.cecar.appsmartbooks.network.SessionManager
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.isSuccess
import io.ktor.client.statement.bodyAsText
import kotlinx.serialization.json.Json

class LotesRepository {
    private val client = HttpClientProvider.client
    private val BASE_URL = "https://api.smartbooks.cecar.cloud/api"

    suspend fun listarLotes(): Result<List<Lote>> = runCatching {
        client.get("$BASE_URL/Lotes") {
            SessionManager.token?.let { header("Authorization", "Bearer $it") }
        }.also {
            check(it.status.isSuccess()) { "Error al obtener lotes: ${it.status.value}" }
        }.body<List<Lote>>()
    }

    suspend fun crearLote(loteNumero: Int): Result<Unit> = runCatching {
        client.post("$BASE_URL/Lotes") {
            contentType(ContentType.Application.Json)
            SessionManager.token?.let { header("Authorization", "Bearer $it") }
            // Según Swagger el body es { "lote": 0 }
            setBody(mapOf("lote" to loteNumero))
        }.also {
            check(it.status.isSuccess()) { "Error al crear lote: ${it.status.value}" }
        }
    }
}

class InventariosRepository {
    private val client = HttpClientProvider.client
    private val BASE_URL = "https://api.smartbooks.cecar.cloud/api"

    suspend fun listarInventarios(): Result<List<InventarioItem>> = runCatching {
        try {
            val response = client.get("$BASE_URL/Inventarios") {
                SessionManager.token?.let { header("Authorization", "Bearer $it") }
            }
            val responseText = response.bodyAsText()
            android.util.Log.e("DEBUG_API", "Respuesta Inventarios: $responseText")
            
            if (response.status.isSuccess()) {
                Json { ignoreUnknownKeys = true }.decodeFromString<List<InventarioItem>>(responseText)
            } else {
                throw Exception("Error ${response.status.value}")
            }
        } catch (e: Exception) {
            android.util.Log.e("DEBUG_API", "Excepción Inventarios: ${e.message}")
            throw e
        }
    }
}
