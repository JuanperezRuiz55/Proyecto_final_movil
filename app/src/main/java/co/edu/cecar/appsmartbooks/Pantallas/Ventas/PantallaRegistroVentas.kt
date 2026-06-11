package co.edu.cecar.appsmartbooks.Pantallas.Ventas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.cecar.appsmartbooks.Models.VentaItem


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaNuevaVenta(
    onVentaExitosa: () -> Unit,
    onBack: () -> Unit
) {
    // Parámetros obligatorios de la venta
    var clienteSeleccionado by remember { mutableStateOf("Carlos Mendoza (11028001)") }
    val carritoDeCompra = remember { mutableStateListOf<VentaItem>() }

    val totalVenta = carritoDeCompra.sumOf { it.subtotal }

    // Simulación de adición rápida para verificar reactividad del formulario POS
    LaunchedEffect(Unit) {
        if (carritoDeCompra.isEmpty()) {
            carritoDeCompra.add(VentaItem("L01", "Touchstone 1 (Student Book)", "LOT-2026A", 1, 65000.0))
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {

            // 1. Mapeo o Selección del Cliente
            OutlinedTextField(
                value = clienteSeleccionado,
                onValueChange = { clienteSeleccionado = it },
                label = { Text("Cliente Asignado") },
                modifier = Modifier.fillMaxWidth(),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                singleLine = true
            )

            // Botón de simulación rápida de adición de libros al layout
            Button(
                onClick = {
                    carritoDeCompra.add(
                        VentaItem("L02", "Touchstone 2 (Workbook)", "LOT-2026B", 1, 58000.0)
                    )
                },
                shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Text("+ Añadir Texto al Carrito")
            }

            Text("Detalle de la Canasta", style = MaterialTheme.typography.titleSmall)

            // 2. Render de los ítems agregados dinámicamente
            LazyColumn(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(carritoDeCompra) { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(item.libroNombre)
                                Text("Lote: ${item.loteCodigo} • Cant: ${item.cantidad}x \$${item.precioUnitario}", style = MaterialTheme.typography.bodySmall)
                            }
                            IconButton(onClick = { carritoDeCompra.remove(item) }) {
                                Icon(Icons.Default.Delete, null, tint = MaterialTheme.colorScheme.error)
                            }
                        }
                    }
                }
            }

            // 3. Resumen y Cierre de Caja
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Total a Cobrar:", fontWeight = FontWeight.Bold)
                    Text("\$$totalVenta", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                }
            }

            Button(
                onClick = {
                    // ========================================================
                    // ESPACIO PARA API: POST /api/Ventas
                    // Enviar payload compuesto con los ítems y cliente mapeado
                    // ========================================================
                    onVentaExitosa()
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = carritoDeCompra.isNotEmpty() && clienteSeleccionado.isNotBlank()
            ) {
                Icon(Icons.Default.ShoppingCart, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Procesar Factura y Descontar Stock")
            }
        }
    }
}