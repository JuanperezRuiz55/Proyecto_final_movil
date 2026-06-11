package co.edu.cecar.appsmartbooks.Navegacion

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import co.edu.cecar.appsmartbooks.Pantallas.Clientes.PantallaDetalleCliente
import co.edu.cecar.appsmartbooks.Pantallas.Clientes.PantallaEdicionCliente
import co.edu.cecar.appsmartbooks.Pantallas.PantallaInicio
import co.edu.cecar.appsmartbooks.Pantallas.Clientes.PantallaListadoClientes
import co.edu.cecar.appsmartbooks.Pantallas.Login.PantallaLogin
import co.edu.cecar.appsmartbooks.Pantallas.Clientes.PantallaRegistroCliente
import co.edu.cecar.appsmartbooks.Pantallas.Inventario.PantallaInventarioGeneral
import co.edu.cecar.appsmartbooks.Pantallas.Libros.PantallaDetalleLibro
import co.edu.cecar.appsmartbooks.Pantallas.Libros.PantallaEdicionLibro
import co.edu.cecar.appsmartbooks.Pantallas.Libros.PantallaListadoLibros
import co.edu.cecar.appsmartbooks.Pantallas.Libros.PantallaRegistroLibro
import co.edu.cecar.appsmartbooks.Pantallas.Libros.PantallaStockLibros
import co.edu.cecar.appsmartbooks.Pantallas.Lotes.PantallaListadoLotes
import co.edu.cecar.appsmartbooks.Pantallas.Lotes.PantallaRegistroLote
import co.edu.cecar.appsmartbooks.Pantallas.Login.PantallaRestablecerContrasena
import co.edu.cecar.appsmartbooks.Pantallas.Login.PantallaSolicitudRecuperacion
import co.edu.cecar.appsmartbooks.Pantallas.Usuarios.PantallaDetalleUsuario
import co.edu.cecar.appsmartbooks.Pantallas.Usuarios.PantallaEdicionUsuario
import co.edu.cecar.appsmartbooks.Pantallas.Usuarios.PantallaListadoUsuarios
import co.edu.cecar.appsmartbooks.Pantallas.Usuarios.PantallaPerfilUsuario
import co.edu.cecar.appsmartbooks.Pantallas.Usuarios.PantallaRegistroUsuario
import co.edu.cecar.appsmartbooks.Pantallas.Ventas.PantallaDetalleVenta
import co.edu.cecar.appsmartbooks.Pantallas.Ventas.PantallaListadoVentas
import co.edu.cecar.appsmartbooks.Pantallas.Ventas.PantallaNuevaVenta
import co.edu.cecar.appsmartbooks.Rutas.ClientesRoute
import co.edu.cecar.appsmartbooks.Rutas.DetalleClienteRoute
import co.edu.cecar.appsmartbooks.Rutas.DetalleLibroRoute
import co.edu.cecar.appsmartbooks.Rutas.DetalleUsuarioRoute
import co.edu.cecar.appsmartbooks.Rutas.DetalleVentaRoute
import co.edu.cecar.appsmartbooks.Rutas.EdicionClienteRoute
import co.edu.cecar.appsmartbooks.Rutas.EdicionLibroRoute
import co.edu.cecar.appsmartbooks.Rutas.EdicionUsuarioRoute
import co.edu.cecar.appsmartbooks.Rutas.InicioRoute
import co.edu.cecar.appsmartbooks.Rutas.InventarioGeneralRoute
import co.edu.cecar.appsmartbooks.Rutas.LibrosRoute
import co.edu.cecar.appsmartbooks.Rutas.LoginRoute
import co.edu.cecar.appsmartbooks.Rutas.LotesRoute
import co.edu.cecar.appsmartbooks.Rutas.NuevaVentaRoute
import co.edu.cecar.appsmartbooks.Rutas.PerfilUsuarioRoute
import co.edu.cecar.appsmartbooks.Rutas.RegistroClienteRoute
import co.edu.cecar.appsmartbooks.Rutas.RegistroLibroRoute
import co.edu.cecar.appsmartbooks.Rutas.RegistroLoteRoute
import co.edu.cecar.appsmartbooks.Rutas.RegistroUsuarioRoute
import co.edu.cecar.appsmartbooks.Rutas.RestablecerContrasenaRoute
import co.edu.cecar.appsmartbooks.Rutas.SolicitudRecuperacionRoute
import co.edu.cecar.appsmartbooks.Rutas.StockLibrosRoute
import co.edu.cecar.appsmartbooks.Rutas.UsuariosRoute
import co.edu.cecar.appsmartbooks.Rutas.VentasRoute

import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import co.edu.cecar.appsmartbooks.ui.MainLayout

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(LoginRoute)
    val currentRoute = backStack.lastOrNull()?.javaClass?.simpleName ?: ""

    MainLayout(
        onNavigateToDashboard = { backStack.add(InicioRoute) },
        onNavigateToClientes = { backStack.add(ClientesRoute) },
        onNavigateToLibros = { backStack.add(LibrosRoute) },
        onNavigateToLotes = { backStack.add(LotesRoute) },
        onNavigateToInventario = { backStack.add(InventarioGeneralRoute) },
        onNavigateToVentas = { backStack.add(VentasRoute) },
        onNavigateToUsuarios = { backStack.add(UsuariosRoute) },
        onCerrarSesion = {
            backStack.clear()
            backStack.add(LoginRoute)
        },
        currentRoute = currentRoute
    ) { paddingValues ->
        NavDisplay(
            modifier = Modifier.padding(paddingValues),
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            entryProvider = entryProvider {

                entry<LoginRoute> {
                    PantallaLogin(
                        onLoginExitoso = { rolDetectado ->
                            backStack.clear()
                            backStack.add(InicioRoute)
                        },
                        onIrARecuperar = {
                            backStack.add(SolicitudRecuperacionRoute)
                        }
                    )
                }

                entry<SolicitudRecuperacionRoute> {
                    PantallaSolicitudRecuperacion(
                        onCodigoEnviado = {
                            backStack.add(RestablecerContrasenaRoute)
                        },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<RestablecerContrasenaRoute> {
                    PantallaRestablecerContrasena(
                        onContrasenaCambiada = {
                            backStack.clear()
                            backStack.add(LoginRoute)
                        },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<InicioRoute> {
                    PantallaInicio(
                        onIrAClientes = { backStack.add(ClientesRoute) },
                        onIrALibros = { backStack.add(LibrosRoute) },
                        onIrALotes = { backStack.add(LotesRoute) },
                        onIrAInventario = { backStack.add(InventarioGeneralRoute) },
                        onIrAVentas = { backStack.add(VentasRoute) },
                        onIrAUsuarios = { backStack.add(UsuariosRoute) },
                        onCerrarSesion = {
                            backStack.clear()
                            backStack.add(LoginRoute)
                        },
                        usuarioAutenticado = "Ing. en proceso"
                    )
                }

                entry<ClientesRoute> {
                    PantallaListadoClientes(
                        onNuevoCliente = { backStack.add(RegistroClienteRoute) },
                        onVerDetalleCliente = { id -> backStack.add(DetalleClienteRoute(id)) },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<DetalleClienteRoute> { entry ->
                    val data = entry as? DetalleClienteRoute
                    val idCliente = data?.identificacion ?: ""
                    PantallaDetalleCliente(
                        identificacion = idCliente,
                        onIrAEditar = { backStack.add(EdicionClienteRoute(idCliente)) },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<RegistroClienteRoute> {
                    PantallaRegistroCliente(
                        onGuardarCliente = { backStack.removeLastOrNull() },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<EdicionClienteRoute> { entry ->
                    val data = entry as? EdicionClienteRoute
                    val idCliente = data?.identificacion ?: ""
                    PantallaEdicionCliente(
                        identificacion = idCliente,
                        onActualizarCliente = { backStack.removeLastOrNull() },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<LibrosRoute> {
                    PantallaListadoLibros(
                        onNuevoLibro = { backStack.add(RegistroLibroRoute) },
                        onVerDetalle = { id -> backStack.add(DetalleLibroRoute(id)) },
                        onVerStockGeneral = { backStack.add(StockLibrosRoute) },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<DetalleLibroRoute> { entry ->
                    val data = entry as? DetalleLibroRoute
                    val idLibro = data?.libroId ?: ""
                    PantallaDetalleLibro(
                        libroId = idLibro,
                        onIrAEditar = { backStack.add(EdicionLibroRoute(idLibro)) },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<RegistroLibroRoute> {
                    PantallaRegistroLibro(
                        onGuardarExitoso = { backStack.removeLastOrNull() },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<EdicionLibroRoute> { entry ->
                    val data = entry as? EdicionLibroRoute
                    val idLibro = data?.libroId ?: ""
                    PantallaEdicionLibro(
                        libroId = idLibro,
                        onActualizarExitoso = { backStack.removeLastOrNull() },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<StockLibrosRoute> {
                    PantallaStockLibros(
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<LotesRoute> {
                    PantallaListadoLotes(
                        onNuevoLote = { backStack.add(RegistroLoteRoute) },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<RegistroLoteRoute> {
                    PantallaRegistroLote(
                        onGuardarExitoso = { backStack.removeLastOrNull() },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<InventarioGeneralRoute> {
                    PantallaInventarioGeneral(
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<VentasRoute> {
                    PantallaListadoVentas(
                        onNuevaVenta = { backStack.add(NuevaVentaRoute) },
                        onVerDetalle = { id -> backStack.add(DetalleVentaRoute(id)) },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<DetalleVentaRoute> { entry ->
                    val data = entry as? DetalleVentaRoute
                    val idVenta = data?.ventaId ?: ""
                    PantallaDetalleVenta(
                        ventaId = idVenta,
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<NuevaVentaRoute> {
                    PantallaNuevaVenta(
                        onVentaExitosa = { backStack.removeLastOrNull() },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<UsuariosRoute> {
                    PantallaListadoUsuarios(
                        onNuevoUsuario = { backStack.add(RegistroUsuarioRoute) },
                        onVerDetalle = { id -> backStack.add(DetalleUsuarioRoute(id)) },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<DetalleUsuarioRoute> { entry ->
                    val data = entry as? DetalleUsuarioRoute
                    val idUser = data?.usuarioId ?: ""
                    PantallaDetalleUsuario(
                        usuarioId = idUser,
                        onIrAEditar = { backStack.add(EdicionUsuarioRoute(idUser)) },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<RegistroUsuarioRoute> {
                    PantallaRegistroUsuario(
                        onGuardarExitoso = { backStack.removeLastOrNull() },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<EdicionUsuarioRoute> { entry ->
                    val data = entry as? EdicionUsuarioRoute
                    val idUser = data?.usuarioId ?: ""
                    PantallaEdicionUsuario(
                        usuarioId = idUser,
                        onActualizarExitoso = { backStack.removeLastOrNull() },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }

                entry<PerfilUsuarioRoute> {
                    PantallaPerfilUsuario(
                        onCerrarSesion = {
                            backStack.clear()
                            backStack.add(LoginRoute)
                        },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }
            }
        )
    }
}
