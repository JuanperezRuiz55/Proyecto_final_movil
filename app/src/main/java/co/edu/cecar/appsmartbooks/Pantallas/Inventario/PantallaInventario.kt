package co.edu.cecar.appsmartbooks.Pantallas.Inventario

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.cecar.appsmartbooks.Models.InventarioItem
import co.edu.cecar.appsmartbooks.Repositories.InventariosRepository

@Composable
fun PantallaInventarioGeneral(
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val itemsInventario = remember { mutableStateListOf<InventarioItem>() }
    var estaCargando by remember { mutableStateOf(true) }
    val repository = remember { InventariosRepository() }

    // Estados calculados para los KPIs superiores
    val stockTotal = itemsInventario.sumOf { it.unidades ?: 0 }
    val titulosBajosStock = itemsInventario.count { (it.unidades ?: 0) <= (it.stockMinimoAlerta ?: 5) }

    LaunchedEffect(Unit) {
        estaCargando = true
        repository.listarInventarios()
            .onSuccess { items ->
                itemsInventario.clear()
                itemsInventario.addAll(items)
            }
            .onFailure { error ->
                Toast.makeText(context, "Error: ${error.message}", Toast.LENGTH_LONG).show()
            }
        estaCargando = false
    }

    if (estaCargando) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            // --- SECCIÓN DE CONTADORES / INDICADORES (KPIs) ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Tarjeta: Stock Total Físico
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Stock Total", style = MaterialTheme.typography.labelMedium)
                        Text("${stockTotal} unds", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    }
                }

                // Tarjeta: Alertas Críticas de Textos Bajos en Stock
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(
                        containerColor = if (titulosBajosStock > 0) MaterialTheme.colorScheme.errorContainer
                        else MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Bajo Stock", style = MaterialTheme.typography.labelMedium)
                        Text("$titulosBajosStock", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Text(
                text = "Consolidado de Inventario",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // --- LISTADO DE DISPONIBILIDAD ---
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(itemsInventario) { item ->
                    val esBajoStock = (item.unidades ?: 0) <= (item.stockMinimoAlerta ?: 5)

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = if (esBajoStock) MaterialTheme.colorScheme.errorContainer
                            else MaterialTheme.colorScheme.surface
                        ),
                        border = if (!esBajoStock) CardDefaults.outlinedCardBorder() else null
                    ) {
                        ListItem(
                            headlineContent = { Text(item.nombre ?: "Libro desconocido", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface) },
                            supportingContent = {
                                Column {
                                    Text("Categoría: ${item.tipo} • Nivel: ${item.nivel}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text("Lote: ${item.lote} • Edición: ${item.edicion}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            },
                            trailingContent = {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    if (esBajoStock) {
                                        Icon(
                                            Icons.Default.Warning,
                                            contentDescription = "Alerta Stock Mínimo",
                                            tint = MaterialTheme.colorScheme.error
                                        )
                                    }
                                    Text(
                                        text = "${item.unidades} unds",
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = if (esBajoStock) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            },
                            colors = ListItemDefaults.colors(
                                containerColor = if (esBajoStock) MaterialTheme.colorScheme.errorContainer
                                else MaterialTheme.colorScheme.surface
                            )
                        )
                    }
                }
                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}
