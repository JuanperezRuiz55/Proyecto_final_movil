package co.edu.cecar.appsmartbooks.Pantallas.Clientes

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.cecar.appsmartbooks.Models.Cliente
import co.edu.cecar.appsmartbooks.Repositories.ClientesRepository
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaEdicionCliente(
    identificacion: String,
    onActualizarCliente: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val repository = remember { ClientesRepository() }

    var nombres by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var celular by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var estaCargando by remember { mutableStateOf(false) }

    // Carga inicial del cliente real desde la API
    LaunchedEffect(identificacion) {
        estaCargando = true
        repository.obtenerDetalleCliente(identificacion)
            .onSuccess { cliente ->
                nombres = cliente.nombres
                apellidos = cliente.apellidos ?: ""
                celular = cliente.celular ?: ""
                email = cliente.email
            }
            .onFailure { error ->
                Toast.makeText(context, "Error al cargar: ${error.message}", Toast.LENGTH_LONG).show()
            }
        estaCargando = false
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Datos de Identidad", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    OutlinedTextField(
                        value = identificacion,
                        onValueChange = {},
                        label = { Text("Identificación (No modificable)") },
                        enabled = false,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = nombres,
                        onValueChange = { nombres = it },
                        label = { Text("Nombres") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = apellidos,
                        onValueChange = { apellidos = it },
                        label = { Text("Apellidos") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Contacto", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    OutlinedTextField(
                        value = celular,
                        onValueChange = { celular = it },
                        label = { Text("Celular") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Correo Electrónico") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    estaCargando = true
                    val clienteModificado = Cliente(
                        identificacion = identificacion,
                        nombres = nombres.trim(),
                        apellidos = apellidos.trim(),
                        celular = celular.trim(),
                        email = email.trim()
                    )

                    scope.launch {
                        repository.actualizarCliente(identificacion, clienteModificado)
                            .onSuccess {
                                Toast.makeText(context, "Cliente actualizado", Toast.LENGTH_SHORT).show()
                                onActualizarCliente()
                            }
                            .onFailure { error ->
                                Toast.makeText(context, "Error: ${error.message}", Toast.LENGTH_LONG).show()
                            }
                        estaCargando = false
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !estaCargando,
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Save, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Guardar Cambios", fontWeight = FontWeight.Bold)
            }
        }

        if (estaCargando) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
    }
}
