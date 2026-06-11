package co.edu.cecar.appsmartbooks.Pantallas.Libros

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.cecar.appsmartbooks.Models.Libro
import co.edu.cecar.appsmartbooks.data.repository.LibrosRepository
import co.edu.cecar.appsmartbooks.Repositories.InventariosRepository


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetalleLibro(
    libroId: String,
    onIrAEditar: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var libro by remember { mutableStateOf<Libro?>(null) }
    var estaCargando by remember { mutableStateOf(false) }
    val repository = remember { LibrosRepository() }
    val inventarioRepository = remember { InventariosRepository() }

    LaunchedEffect(libroId) {
        estaCargando = true
        val resultLibros = repository.listarLibros()
        val resultInventario = inventarioRepository.listarInventarios()
        
        resultLibros.onSuccess { lista ->
            val dto = lista.find { it.id.toString() == libroId }
            if (dto != null) {
                var realUnidades = if ((dto.unidades ?: 0) > 0) dto.unidades!! else (dto.stock ?: 0)
                
                // Intentar cruzar con el inventario real para obtener el stock actualizado
                resultInventario.onSuccess { inventario ->
                    val invMatch = inventario.find { it.nombre.equals(dto.nombre, ignoreCase = true) }
                    if (invMatch != null) {
                        realUnidades = invMatch.unidades ?: 0
                    }
                }

                libro = Libro(
                    id = dto.id.toString(),
                    nombre = dto.nombre ?: "",
                    nivel = dto.nivel ?: "",
                    tipo = dto.tipo ?: "",
                    edicion = dto.edicion ?: "",
                    lote = dto.lote?.toString() ?: "",
                    unidades = realUnidades,
                    valorCompra = dto.valorCompra ?: 0.0,
                    valorVenta = dto.valorVentaPublico ?: 0.0
                )
            }
        }
        .onFailure { error ->
            Toast.makeText(context, "Error: ${error.message}", Toast.LENGTH_LONG).show()
        }
        estaCargando = false
    }

    Box(modifier = Modifier.fillMaxSize()) {
        libro?.let { datos ->
            Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text(datos.nombre, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Clasificación Académica", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        Text("Nivel del Marco Común: ${datos.nivel}")
                        Text("Tipo de Material: ${datos.tipo}")
                        Text("Edición Impresa: ${datos.edicion}")

                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                        Text("Control de Inventario", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        Text("Ubicación por Lote: ${datos.lote}")
                        if (datos.unidades > 0) {
                            Text("Unidades Disponibles: ${datos.unidades} Ejemplares")
                        } else {
                            Surface(
                                color = MaterialTheme.colorScheme.errorContainer,
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.padding(top = 4.dp)
                            ) {
                                Row(
                                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Icon(
                                        Icons.Default.Block,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.error,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        "PRODUCTO AGOTADO",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = MaterialTheme.colorScheme.error
                                    )
                                }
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
