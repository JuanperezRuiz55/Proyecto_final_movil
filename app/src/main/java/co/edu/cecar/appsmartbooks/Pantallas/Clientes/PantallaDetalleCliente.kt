package co.edu.cecar.appsmartbooks.Pantallas.Clientes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.cecar.appsmartbooks.Models.Cliente

import android.widget.Toast
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import co.edu.cecar.appsmartbooks.Repositories.ClientesRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetalleCliente(
    identificacion: String,
    onIrAEditar: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var cliente by remember { mutableStateOf<Cliente?>(null) }
    var estaCargando by remember { mutableStateOf(false) }
    val repository = remember { ClientesRepository() }

    LaunchedEffect(identificacion) {
        estaCargando = true
        repository.obtenerDetalleCliente(identificacion)
            .onSuccess { detalle ->
                cliente = detalle
            }
            .onFailure { error ->
                Toast.makeText(context, "Error: ${error.message}", Toast.LENGTH_LONG).show()
            }
        estaCargando = false
    }

    Box(modifier = Modifier.fillMaxSize()) {
        cliente?.let { datos ->
            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(datos.nombres, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row {
                            Icon(Icons.Default.Badge, null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text("Identificación", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                Text(datos.identificacion, style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                        HorizontalDivider()
                        Row {
                            Icon(Icons.Default.Phone, null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text("Celular de Contacto", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                Text(datos.celular ?: "No registrado", style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                        HorizontalDivider()
                        Row {
                            Icon(Icons.Default.Email, null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text("Correo Electrónico", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                Text(datos.email, style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                    }
                }
            }
        }

        if (estaCargando) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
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