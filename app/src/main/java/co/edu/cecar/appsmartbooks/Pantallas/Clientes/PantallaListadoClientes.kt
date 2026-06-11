package co.edu.cecar.appsmartbooks.Pantallas.Clientes

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.cecar.appsmartbooks.Models.Cliente

import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import co.edu.cecar.appsmartbooks.Repositories.ClientesRepository

@Composable
fun PantallaListadoClientes(
    onNuevoCliente: () -> Unit,
    onVerDetalleCliente: (String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var queryBusqueda by remember { mutableStateOf("") }
    var estaCargando by remember { mutableStateOf(false) }
    val listaClientes = remember { mutableStateListOf<Cliente>() }
    val repository = remember { ClientesRepository() }

    LaunchedEffect(queryBusqueda) {
        estaCargando = true
        repository.listarClientes(queryBusqueda)
            .onSuccess { clientes ->
                listaClientes.clear()
                listaClientes.addAll(clientes)
            }
            .onFailure { error ->
                Toast.makeText(context, "Error: ${error.message}", Toast.LENGTH_LONG).show()
            }
        estaCargando = false
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Buscador por Identificación o Nombre
            OutlinedTextField(
                value = queryBusqueda,
                onValueChange = { queryBusqueda = it },
                placeholder = { Text("Buscar por nombre o documento...") },
                leadingIcon = { Icon(Icons.Default.Search, null, tint = MaterialTheme.colorScheme.primary) },
                trailingIcon = {
                    if (queryBusqueda.isNotEmpty()) {
                        IconButton(onClick = { queryBusqueda = "" }) { Icon(Icons.Default.Clear, null) }
                    }
                },
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                singleLine = true,
                shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                )
            )

            if (estaCargando) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(listaClientes) { cliente ->
                        Card(
                            modifier = Modifier.fillMaxWidth().clickable { onVerDetalleCliente(cliente.identificacion) },
                            shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            ListItem(
                                leadingContent = { 
                                    Surface(
                                        shape = androidx.compose.foundation.shape.CircleShape,
                                        color = MaterialTheme.colorScheme.primaryContainer,
                                        modifier = Modifier.size(44.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(Icons.Default.Person, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(24.dp))
                                        }
                                    }
                                },
                                headlineContent = { Text(cliente.nombres, fontWeight = FontWeight.Bold) },
                                supportingContent = { Text("Doc: ${cliente.identificacion} • Tel: ${cliente.celular ?: "N/A"}", style = MaterialTheme.typography.bodySmall) },
                                trailingContent = { Icon(Icons.Default.ChevronRight, null, tint = MaterialTheme.colorScheme.outline) },
                                colors = ListItemDefaults.colors(containerColor = androidx.compose.ui.graphics.Color.Transparent)
                            )
                        }
                    }
                    item { Spacer(modifier = Modifier.height(80.dp)) } // Padding extra para la FAB
                }
            }
        }
        
        FloatingActionButton(
            onClick = onNuevoCliente, 
            containerColor = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
        ) {
            Icon(Icons.Default.Add, null, tint = MaterialTheme.colorScheme.onPrimary)
        }
    }
}
