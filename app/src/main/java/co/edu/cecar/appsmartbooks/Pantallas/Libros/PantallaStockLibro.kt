package co.edu.cecar.appsmartbooks.Pantallas.Libros

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.cecar.appsmartbooks.Models.Libro


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaStockLibros(onBack: () -> Unit) {
    val stockCritico = remember { mutableStateListOf<Libro>() }

    LaunchedEffect(Unit) {
        stockCritico.addAll(
            listOf(
                Libro("L05", "Cambridge English Complete", "B2", "Workbook", "1ra Edición", "LOT-XYZ", 2, 80000.0, 115000.0)
            )
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            if (stockCritico.isEmpty()) {
                item {
                    Text("Todos los libros cuentan con unidades suficientes en inventario.", style = MaterialTheme.typography.bodyLarge)
                }
            } else {
                items(stockCritico) { libro ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        ListItem(
                            leadingContent = { Icon(Icons.Default.Warning, null, tint = MaterialTheme.colorScheme.error) },
                            headlineContent = { Text(libro.nombre, fontWeight = FontWeight.Bold) },
                            supportingContent = { Text("Lote: ${libro.lote} • Solo quedan ${libro.unidades} unidades") },
                            colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.errorContainer)
                        )
                    }
                }
            }
        }
    }
}