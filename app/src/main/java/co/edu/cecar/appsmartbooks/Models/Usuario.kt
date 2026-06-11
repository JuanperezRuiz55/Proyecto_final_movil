package co.edu.cecar.appsmartbooks.Models

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonPrimitive

@Serializable
data class Usuario(
    val id: Int = 0,
    val identificacion: String = "",
    val nombres: String = "",
    val email: String = "",
    val rol: JsonElement,         // Puede ser String o Int
    val activo: Boolean = true
) {
    val rolNombre: String
        get() = try {
            val raw = rol.jsonPrimitive.content
            when (raw) {
                "1" -> "Admin"
                "2" -> "Vendedor"
                "0" -> "Sin Rol"
                else -> raw
            }
        } catch (e: Exception) {
            "Desconocido"
        }
}
