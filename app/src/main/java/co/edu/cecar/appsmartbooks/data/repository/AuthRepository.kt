package co.edu.cecar.appsmartbooks.data.repository

import co.edu.cecar.appsmartbooks.data.dto.LoginResponse
import co.edu.cecar.appsmartbooks.data.dto.LoginUsuarioDto
import co.edu.cecar.appsmartbooks.network.HttpClientProvider
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.isSuccess

class AuthRepository {
    private val client = HttpClientProvider.client
    private val BASE_URL = "https://api.smartbooks.cecar.cloud/api"

    suspend fun login(loginDto: LoginUsuarioDto): Result<LoginResponse> = runCatching {
        val response = client.post("$BASE_URL/Seguridad/iniciar-sesion") {
            contentType(ContentType.Application.Json)
            setBody(loginDto)
        }
        
        if (response.status.isSuccess()) {
            response.body<LoginResponse>()
        } else {
            val errorBody = response.body<String>()
            throw Exception("Error ${response.status.value}: $errorBody")
        }
    }
}
