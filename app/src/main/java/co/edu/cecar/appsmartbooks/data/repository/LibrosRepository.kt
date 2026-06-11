package co.edu.cecar.appsmartbooks.data.repository

import co.edu.cecar.appsmartbooks.data.dto.LibroDto
import co.edu.cecar.appsmartbooks.network.HttpClientProvider
import co.edu.cecar.appsmartbooks.network.SessionManager
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders
import io.ktor.http.isSuccess

class LibrosRepository {
    private val client = HttpClientProvider.client
    private val BASE_URL = "https://api.smartbooks.cecar.cloud/api"

    suspend fun listarLibros(): Result<List<LibroDto>> = runCatching {
        val response = client.get("$BASE_URL/Libros") {
            SessionManager.token?.let {
                header(HttpHeaders.Authorization, "Bearer $it")
            }
        }
        if (response.status.isSuccess()) {
            response.body<List<LibroDto>>()
        } else {
            throw Exception("Error del servidor: ${response.status.value}")
        }
    }
}
