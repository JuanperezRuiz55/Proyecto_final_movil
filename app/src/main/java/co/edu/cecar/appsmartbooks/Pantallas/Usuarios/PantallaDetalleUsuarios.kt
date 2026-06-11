package co.edu.cecar.appsmartbooks.Pantallas.Usuarios

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.cecar.appsmartbooks.Models.Usuario
import kotlinx.serialization.json.JsonPrimitive

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetalleUsuario(
    usuarioId: String,
    onIrAEditar: () -> Unit,
    onBack: () -> Unit
) {
    var usuario by remember { mutableStateOf<Usuario?>(null) }

    LaunchedEffect(usuarioId) {
        // ========================================================
        // ESPACIO PARA API: GET /api/Usuarios/{id}
        // ========================================================
        usuario = Usuario(usuarioId.toInt(), "892201263", "Andrés Felipe Castro", "af.castro@cecar.edu.co", JsonPrimitive("Administrador"), true)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        usuario?.let { datos ->
            Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text(datos.nombres, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Identificación: ${datos.identificacion}")
                        Text("Correo: ${datos.email}")
                        Text("Rol de Acceso: ${datos.rolNombre}")
                        Text(
                            text = "Estado en Plataforma: ${if (datos.activo) "Habilitado" else "Bloqueado"}",
                            fontWeight = FontWeight.Bold,
                            color = if (datos.activo) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = onIrAEditar,
            containerColor = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
        ) {
            Icon(Icons.Default.Edit, null, tint = MaterialTheme.colorScheme.onPrimary)
        }
    }
}
