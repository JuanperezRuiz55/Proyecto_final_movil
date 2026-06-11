package co.edu.cecar.appsmartbooks.data.repository

import co.edu.cecar.appsmartbooks.data.dto.DashboardDto
import co.edu.cecar.appsmartbooks.network.HttpClientProvider
import co.edu.cecar.appsmartbooks.network.SessionManager
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders
import io.ktor.http.isSuccess

class DashboardRepository {
    private val client = HttpClientProvider.client
    private val BASE_URL = "https://api.smartbooks.cecar.cloud/api"

    suspend fun obtenerResumen(): Result<DashboardDto> = runCatching {
        val response = client.get("$BASE_URL/Dashboard") {
            SessionManager.token?.let {
                header(HttpHeaders.Authorization, "Bearer $it")
            }
        }
        
        if (response.status.isSuccess()) {
            response.body<DashboardDto>()
        } else {
            throw Exception("Error ${response.status.value}")
        }
    }
}
