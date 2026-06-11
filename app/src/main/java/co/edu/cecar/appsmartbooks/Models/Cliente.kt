package co.edu.cecar.appsmartbooks.Models

import kotlinx.serialization.Serializable

@Serializable
data class Cliente(
    val identificacion: String = "",
    val nombres: String = "",
    val apellidos: String? = "",
    val celular: String? = "", // Cambiado de 'telefono' para coincidir con el DTO de Swagger
    val email: String = "",
    val fechaNacimiento: String? = "" // Según Swagger
)