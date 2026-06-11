package co.edu.cecar.appsmartbooks.Pantallas.Ventas

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import android.widget.Toast
import co.edu.cecar.appsmartbooks.Models.VentaResumen
import co.edu.cecar.appsmartbooks.Repositories.VentasRepository

@Composable
fun PantallaListadoVentas(
    onNuevaVenta: () -> Unit,
    onVerDetalle: (String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var queryBusqueda by remember { mutableStateOf("") }
    val historialVentas = remember { mutableStateListOf<VentaResumen>() }
    var isLoading by remember { mutableStateOf(false) }
    val repository = remember { VentasRepository() }

    LaunchedEffect(Unit) {
        isLoading = true
        repository.listarVentas()
            .onSuccess { ventas ->
                historialVentas.clear()
                historialVentas.addAll(ventas)
            }
            .onFailure { error ->
                Toast.makeText(context, "Error: ${error.message}", Toast.LENGTH_LONG).show()
            }
        isLoading = false
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            OutlinedTextField(
                value = queryBusqueda,
                onValueChange = { queryBusqueda = it },
                placeholder = { Text("Buscar por cliente o N° Factura...") },
                leadingIcon = { Icon(Icons.Default.Search, null, tint = MaterialTheme.colorScheme.primary) },
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                singleLine = true,
                shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                )
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                val ventasFiltradas = historialVentas.filter { 
                    it.clienteNombre.contains(queryBusqueda, ignoreCase = true) || it.id.contains(queryBusqueda)
                }
                items(ventasFiltradas) { venta ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { onVerDetalle(venta.id) },
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        ListItem(
                            headlineContent = { Text(venta.clienteNombre, fontWeight = FontWeight.Bold) },
                            supportingContent = { 
                                Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                                    Icon(Icons.Default.Receipt, null, modifier = Modifier.size(14.dp), tint = MaterialTheme.colorScheme.outline)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Factura: ${venta.id} • ${venta.fecha}", style = MaterialTheme.typography.bodySmall)
                                }
                            },
                            trailingContent = {
                                Text(
                                    "\$${venta.total}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            },
                            colors = ListItemDefaults.colors(containerColor = androidx.compose.ui.graphics.Color.Transparent)
                        )
                    }
                }
                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }

        if (isLoading) {
            androidx.compose.ui.window.Dialog(onDismissRequest = {}) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}