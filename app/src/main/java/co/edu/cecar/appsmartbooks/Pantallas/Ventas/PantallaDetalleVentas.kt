package co.edu.cecar.appsmartbooks.Pantallas.Ventas

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.cecar.appsmartbooks.Models.VentaDetalle
import co.edu.cecar.appsmartbooks.Models.VentaItem
import co.edu.cecar.appsmartbooks.Repositories.VentasRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetalleVenta(
    ventaId: String,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var factura by remember { mutableStateOf<VentaDetalle?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    val repository = remember { VentasRepository() }

    LaunchedEffect(ventaId) {
        isLoading = true
        repository.obtenerDetalleVenta(ventaId)
            .onSuccess { detalle ->
                factura = detalle
            }
            .onFailure { error ->
                Toast.makeText(context, "Error: ${error.message}", Toast.LENGTH_LONG).show()
            }
        isLoading = false
    }

    Box(modifier = Modifier.fillMaxSize()) {
        factura?.let { datos ->
            Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {

                // Cabecera del Recibo
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(2.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Receipt, null, modifier = Modifier.size(48.dp), tint = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text("Comprobante: ${datos.numeroComprobante}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text("Fecha: ${datos.fecha}")
                            Text("ID Operación: ${datos.id}", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }

                // Datos del Cliente Comprador
                Text("Cliente", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                Text("${datos.clienteNombre} (CC: ${datos.clienteIdentificacion})", style = MaterialTheme.typography.bodyLarge)

                HorizontalDivider()

                Spacer(modifier = Modifier.weight(1f))

                // Bloque de Liquidación Total
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "TOTAL LIQUIDADO",
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "\$${datos.total}",
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        if (isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
    }
}
