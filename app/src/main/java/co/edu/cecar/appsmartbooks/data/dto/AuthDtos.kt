package co.edu.cecar.appsmartbooks.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class LoginUsuarioDto(
    val email: String,
    val password: String
)

@Serializable
data class LoginResponse(
    val token: String? = "",
    val expiracion: String? = "",
    val usuario: UsuarioResponseDto? = UsuarioResponseDto()
)

@Serializable
data class UsuarioResponseDto(
    val id: Int? = 0,
    val nombres: String? = "",
    val email: String? = "",
    val rol: String? = ""
)
