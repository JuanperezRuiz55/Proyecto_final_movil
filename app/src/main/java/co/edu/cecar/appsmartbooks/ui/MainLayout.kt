package co.edu.cecar.appsmartbooks.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.cecar.appsmartbooks.R
import co.edu.cecar.appsmartbooks.network.SessionManager
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainLayout(
    onNavigateToDashboard: () -> Unit,
    onNavigateToClientes: () -> Unit,
    onNavigateToLibros: () -> Unit,
    onNavigateToLotes: () -> Unit,
    onNavigateToInventario: () -> Unit,
    onNavigateToVentas: () -> Unit,
    onNavigateToUsuarios: () -> Unit,
    onCerrarSesion: () -> Unit,
    currentRoute: String,
    content: @Composable (PaddingValues) -> Unit
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val isAuthRoute = currentRoute == "LoginRoute" || currentRoute == "SolicitudRecuperacionRoute" || currentRoute == "RestablecerContrasenaRoute"
    
    val userRole = SessionManager.userRole

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = !isAuthRoute,
        drawerContent = {
            ModalDrawerSheet {
                // Header del Drawer con Gradiente y Diseño Pulido
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            androidx.compose.ui.graphics.Brush.verticalGradient(
                                colors = listOf(
                                    MaterialTheme.colorScheme.primary,
                                    MaterialTheme.colorScheme.secondary
                                )
                            )
                        )
                        .padding(horizontal = 24.dp, vertical = 32.dp)
                ) {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Surface(
                                shape = androidx.compose.foundation.shape.CircleShape,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.2f),
                                modifier = Modifier.size(60.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        Icons.Default.AccountCircle,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onPrimary,
                                        modifier = Modifier.size(40.dp)
                                    )
                                }
                            }
                            androidx.compose.foundation.Image(
                                painter = painterResource(id = R.drawable.logo_cdi_menu),
                                contentDescription = "Logo CDI",
                                modifier = Modifier.height(45.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(20.dp))
                        Text(
                            text = "SmartBooks CDI",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                        Surface(
                            shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.15f),
                            modifier = Modifier.padding(top = 4.dp)
                        ) {
                            val roleDisplayText = when {
                                userRole?.contains("Admin", ignoreCase = true) == true -> "ADMINISTRADOR"
                                userRole?.contains("Vendedor", ignoreCase = true) == true -> "VENDEDOR"
                                else -> userRole?.uppercase() ?: "USUARIO"
                            }
                            Text(
                                text = roleDisplayText,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                Text("GESTIÓN OPERATIVA", modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                NavigationDrawerItem(label = { Text("Dashboard") }, selected = currentRoute == "InicioRoute", onClick = { scope.launch { drawerState.close() }; onNavigateToDashboard() }, icon = { Icon(Icons.Default.Dashboard, null) })
                NavigationDrawerItem(label = { Text("Clientes") }, selected = currentRoute == "ClientesRoute", onClick = { scope.launch { drawerState.close() }; onNavigateToClientes() }, icon = { Icon(Icons.Default.People, null) })
                NavigationDrawerItem(label = { Text("Libros") }, selected = currentRoute == "LibrosRoute", onClick = { scope.launch { drawerState.close() }; onNavigateToLibros() }, icon = { Icon(Icons.Default.MenuBook, null) })
                
                if (userRole?.contains("Admin", ignoreCase = true) == true) {
                    NavigationDrawerItem(label = { Text("Control de Lotes") }, selected = currentRoute == "LotesRoute", onClick = { scope.launch { drawerState.close() }; onNavigateToLotes() }, icon = { Icon(Icons.Default.Layers, null) })
                }
                
                NavigationDrawerItem(label = { Text("Inventario General") }, selected = currentRoute == "InventarioGeneralRoute", onClick = { scope.launch { drawerState.close() }; onNavigateToInventario() }, icon = { Icon(Icons.Default.Assessment, null) })
                
                HorizontalDivider()
                Text("TRANSACCIONES", modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                NavigationDrawerItem(label = { Text("Ventas / Facturación") }, selected = currentRoute == "VentasRoute", onClick = { scope.launch { drawerState.close() }; onNavigateToVentas() }, icon = { Icon(Icons.Default.Sell, null) })
                
                HorizontalDivider()
                if (userRole?.contains("Admin", ignoreCase = true) == true) {
                    NavigationDrawerItem(label = { Text("Gestión de Usuarios") }, selected = currentRoute == "UsuariosRoute", onClick = { scope.launch { drawerState.close() }; onNavigateToUsuarios() }, icon = { Icon(Icons.Default.AdminPanelSettings, null) })
                }
                NavigationDrawerItem(label = { Text("Cerrar Sesión") }, selected = false, onClick = { scope.launch { drawerState.close() }; onCerrarSesion() }, icon = { Icon(Icons.Default.Logout, null) })
            }
        }
    ) {
        Scaffold(
            topBar = {
                if (currentRoute != "LoginRoute" && currentRoute != "SolicitudRecuperacionRoute" && currentRoute != "RestablecerContrasenaRoute") {
                    TopAppBar(
                        title = {
                            Column {
                                Text("SmartBook CDI", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Text("CECAR - Centro de Idiomas", style = MaterialTheme.typography.labelSmall)
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary, titleContentColor = MaterialTheme.colorScheme.onPrimary),
                        navigationIcon = {
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(Icons.Default.Menu, null, tint = MaterialTheme.colorScheme.onPrimary)
                            }
                        }
                    )
                }
            },
            bottomBar = {
                if (currentRoute != "LoginRoute" && currentRoute != "SolicitudRecuperacionRoute" && currentRoute != "RestablecerContrasenaRoute") {
                    NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                        NavigationBarItem(icon = { Icon(Icons.Default.Dashboard, null) }, label = { Text("Resumen") }, selected = currentRoute == "InicioRoute", onClick = onNavigateToDashboard)
                        NavigationBarItem(icon = { Icon(Icons.Default.ReceiptLong, null) }, label = { Text("Facturas") }, selected = currentRoute == "VentasRoute", onClick = onNavigateToVentas)
                        NavigationBarItem(icon = { Icon(Icons.Default.AutoStories, null) }, label = { Text("Catálogo") }, selected = currentRoute == "LibrosRoute", onClick = onNavigateToLibros)
                    }
                }
            }
        ) { paddingValues ->
            content(paddingValues)
        }
    }
}
