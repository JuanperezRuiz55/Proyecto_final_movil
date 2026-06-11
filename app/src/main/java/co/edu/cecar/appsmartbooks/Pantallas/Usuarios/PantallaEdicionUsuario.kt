package co.edu.cecar.appsmartbooks.Pantallas.Usuarios

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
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
fun PantallaEdicionUsuario(
    usuarioId: String,
    onActualizarExitoso: () -> Unit,
    onBack: () -> Unit
) {
    val original = remember(usuarioId) {
        Usuario(usuarioId.toInt(), "892201263", "Andrés Felipe Castro", "af.castro@cecar.edu.co", JsonPrimitive("Administrador"), true)
    }

    var nombre by remember { mutableStateOf(original.nombres) }
    var rol by remember { mutableStateOf(original.rol) }
    var activo by remember { mutableStateOf(original.activo) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre Completo") }, modifier = Modifier.fillMaxWidth())

            // Toggle Switch para cambiar el estado Activo/Inactivo
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("Estado de la Cuenta", fontWeight = FontWeight.Medium)
                    Text(if (activo) "Permitir accesos al sistema" else "Bloquear credenciales", style = MaterialTheme.typography.bodySmall)
                }
                Switch(checked = activo, onCheckedChange = { activo = it })
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    // ========================================================
                    // ESPACIO PARA API: PUT /api/Usuarios/{id}
                    // ========================================================
                    onActualizarExitoso()
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC0392B))
            ) {
                Icon(Icons.Default.Save, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Confirmar Modificaciones")
            }
        }
    }
}
