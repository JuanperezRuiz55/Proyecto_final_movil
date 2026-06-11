package co.edu.cecar.appsmartbooks.Pantallas.Lotes

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import co.edu.cecar.appsmartbooks.Models.Lote
import co.edu.cecar.appsmartbooks.Repositories.LotesRepository

@Composable
fun PantallaListadoLotes(
    onNuevoLote: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val listaLotes = remember { mutableStateListOf<Lote>() }
    var estaCargando by remember { mutableStateOf(true) }
    val repository = remember { LotesRepository() }

    LaunchedEffect(Unit) {
        estaCargando = true
        repository.listarLotes()
            .onSuccess { lotes ->
                listaLotes.clear()
                listaLotes.addAll(lotes)
            }
            .onFailure { error ->
                Toast.makeText(context, "Error: ${error.message}", Toast.LENGTH_LONG).show()
            }
        estaCargando = false
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (estaCargando) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item { Spacer(modifier = Modifier.height(8.dp)) }

                items(listaLotes) { lote ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(2.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        ListItem(
                            leadingContent = {
                                Icon(Icons.Default.Layers, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            },
                            headlineContent = { Text("Lote: ${lote.lote}", fontWeight = androidx.compose.ui.text.font.FontWeight.Bold) },
                            trailingContent = {
                                val esActual = lote.actual?.contains("S", ignoreCase = true) == true
                                SuggestionChip(
                                    onClick = {},
                                    label = { Text(if (esActual) "SÍ" else "No") },
                                    colors = SuggestionChipDefaults.suggestionChipColors(
                                        labelColor = if (esActual) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                                    )
                                )
                            },
                            colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                        )
                    }
                }
                item { Spacer(modifier = Modifier.height(80.dp)) }
            }
        }
        
        FloatingActionButton(
            onClick = onNuevoLote, 
            containerColor = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Registrar Lote", tint = MaterialTheme.colorScheme.onPrimary)
        }
    }
}
