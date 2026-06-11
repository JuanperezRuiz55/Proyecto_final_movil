package co.edu.cecar.appsmartbooks.Rutas

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
object LoginRoute : NavKey

@Serializable
object SolicitudRecuperacionRoute : NavKey

@Serializable
object RestablecerContrasenaRoute : NavKey
@Serializable
object InicioRoute : NavKey

@Serializable
object ClientesRoute : NavKey

@Serializable
data class DetalleClienteRoute(val identificacion: String) : NavKey

@Serializable
object RegistroClienteRoute : NavKey

@Serializable
data class EdicionClienteRoute(val identificacion: String) : NavKey

@Serializable
object LibrosRoute : NavKey

@Serializable
data class DetalleLibroRoute(val libroId: String) : NavKey

@Serializable
object RegistroLibroRoute : NavKey

@Serializable
data class EdicionLibroRoute(val libroId: String) : NavKey

@Serializable
object StockLibrosRoute : NavKey

@Serializable
object LotesRoute : NavKey

@Serializable
object RegistroLoteRoute : NavKey

@Serializable
object InventarioGeneralRoute : NavKey

@Serializable
object VentasRoute : NavKey

@Serializable
data class DetalleVentaRoute(val ventaId: String) : NavKey

@Serializable
object NuevaVentaRoute : NavKey

@Serializable
object UsuariosRoute : NavKey

@Serializable
data class DetalleUsuarioRoute(val usuarioId: String) : NavKey

@Serializable
object RegistroUsuarioRoute : NavKey

@Serializable
data class EdicionUsuarioRoute(val usuarioId: String) : NavKey

@Serializable
object PerfilUsuarioRoute : NavKey