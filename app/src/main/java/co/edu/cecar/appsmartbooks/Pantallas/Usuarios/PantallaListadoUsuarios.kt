package co.edu.cecar.appsmartbooks.Pantallas.Usuarios

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.cecar.appsmartbooks.Models.Usuario
import co.edu.cecar.appsmartbooks.data.repository.UsuariosRepository

@Composable
fun PantallaListadoUsuarios(
    onNuevoUsuario: () -> Unit,
    onVerDetalle: (String) -> Unit,
    onBack: () -> Unit
) {
    val listaUsuarios = remember { mutableStateListOf<Usuario>() }
    val repository = remember { UsuariosRepository() }

    LaunchedEffect(Unit) {
        repository.listarUsuarios()
            .onSuccess { usuarios ->
                listaUsuarios.clear()
                listaUsuarios.addAll(usuarios)
            }
            .onFailure { error ->
                android.util.Log.e("DEBUG_API", "Error al listar usuarios: ${error.message}")
            }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(listaUsuarios) { usuario ->
                Card(
                    modifier = Modifier.fillMaxWidth().clickable { onVerDetalle(usuario.id.toString()) },
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(2.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    ListItem(
                        headlineContent = { Text(usuario.nombres, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface) },
                        supportingContent = {
                            Column {
                                Text("ID: ${usuario.identificacion}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text("Email: ${usuario.email}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text("Rol: ${usuario.rolNombre}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                            }
                        },

                        trailingContent = {
                            Surface(
                                color = if (usuario.activo) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.errorContainer,
                                shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    if (usuario.activo) "Activo" else "Inactivo",
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (usuario.activo) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onErrorContainer
                                )
                            }
                        },
                        colors = ListItemDefaults.colors(containerColor = androidx.compose.ui.graphics.Color.Transparent)
                    )
                }
            }
            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
        
        FloatingActionButton(
            onClick = onNuevoUsuario, 
            containerColor = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
        ) {
            Icon(Icons.Default.Add, null, tint = MaterialTheme.colorScheme.onPrimary)
        }
    }
}
