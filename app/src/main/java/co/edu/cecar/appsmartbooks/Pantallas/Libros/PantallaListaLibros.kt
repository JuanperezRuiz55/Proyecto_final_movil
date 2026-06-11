package co.edu.cecar.appsmartbooks.Pantallas.Libros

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
import co.edu.cecar.appsmartbooks.Models.Libro
import co.edu.cecar.appsmartbooks.data.repository.LibrosRepository

@Composable
fun PantallaListadoLibros(
    onNuevoLibro: () -> Unit,
    onVerDetalle: (String) -> Unit,
    onVerStockGeneral: () -> Unit,
    onBack: () -> Unit
) {
    var queryBusqueda by remember { mutableStateOf("") }
    val listaLibros = remember { mutableStateListOf<Libro>() }
    var estaCargando by remember { mutableStateOf(false) }
    var mensajeError by remember { mutableStateOf<String?>(null) }
    
    val librosRepository = remember { LibrosRepository() }

    LaunchedEffect(Unit) {
        estaCargando = true
        val result = librosRepository.listarLibros()
        estaCargando = false
        
        result.onSuccess { dtos ->
            listaLibros.clear()
            listaLibros.addAll(dtos.map { dto ->
                Libro(
                    id = dto.id?.toString() ?: "0",
                    nombre = dto.nombre ?: "Libro sin nombre",
                    nivel = dto.nivel ?: "",
                    tipo = dto.tipo ?: "Libro",
                    edicion = dto.edicion ?: "",
                    lote = dto.lote?.toString() ?: "S/L",
                    unidades = if ((dto.unidades ?: 0) > 0) dto.unidades!! else (dto.stock ?: 0),
                    valorCompra = dto.valorCompra ?: 0.0,
                    valorVenta = dto.valorVentaPublico ?: 0.0
                )
            })
        }.onFailure { error ->
            mensajeError = "Error: ${error.message}"
        }
    }

    val librosFiltrados = if (queryBusqueda.isEmpty()) {
        listaLibros
    } else {
        listaLibros.filter { it.nombre.contains(queryBusqueda, ignoreCase = true) }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            OutlinedTextField(
                value = queryBusqueda,
                onValueChange = { queryBusqueda = it },
                placeholder = { Text("Buscar libro por título...") },
                leadingIcon = { Icon(Icons.Default.Search, null, tint = MaterialTheme.colorScheme.primary) },
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                singleLine = true,
                shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                )
            )

            if (mensajeError != null) {
                Surface(
                    color = MaterialTheme.colorScheme.errorContainer,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = mensajeError!!,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(librosFiltrados) { libro ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { onVerDetalle(libro.id) },
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        ListItem(
                            headlineContent = { Text(libro.nombre, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface) },
                            supportingContent = {
                                Column {
                                    Text("Categoría: ${libro.tipo} • Nivel: ${libro.nivel}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text("Lote: ${libro.lote} • Edición: ${libro.edicion}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            },
                            colors = ListItemDefaults.colors(containerColor = androidx.compose.ui.graphics.Color.Transparent)
                        )
                    }
                }
                item { Spacer(modifier = Modifier.height(80.dp)) } // Espacio para FAB
            }
        }

        FloatingActionButton(
            onClick = onNuevoLibro, 
            containerColor = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
        ) {
            Icon(Icons.Default.Add, null, tint = MaterialTheme.colorScheme.onPrimary)
        }
        
        // Botón de Stock General mantenido como icon button en la esquina superior derecha o flotante
        IconButton(
            onClick = onVerStockGeneral,
            modifier = Modifier.align(Alignment.TopEnd).padding(16.dp)
        ) {
            Icon(Icons.Default.Inventory, contentDescription = "Ver Stock", tint = MaterialTheme.colorScheme.primary)
        }

        if (estaCargando) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
    }
}
