package co.edu.cecar.appsmartbooks.Pantallas.Libros

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.cecar.appsmartbooks.Models.Libro

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaEdicionLibro(
    libroId: String,
    onActualizarExitoso: () -> Unit,
    onBack: () -> Unit
) {
    val libroOriginal = remember(libroId) {
        Libro(
            libroId,
            "Touchstone 1",
            "A1",
            "Student Book",
            "2da Edición",
            "LOT-2026A",
            50,
            45000.0,
            65000.0
        )
    }

    var nombre by remember { mutableStateOf(libroOriginal.nombre) }
    var unidades by remember { mutableStateOf(libroOriginal.unidades.toString()) }
    var precioVenta by remember { mutableStateOf(libroOriginal.valorVenta.toString()) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Información General", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Título del Libro") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = libroOriginal.lote, onValueChange = {}, label = { Text("Lote (No editable)") }, enabled = false, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = unidades, onValueChange = { unidades = it }, label = { Text("Unidades en Stock") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = precioVenta, onValueChange = { precioVenta = it }, label = { Text("Precio al Público") }, modifier = Modifier.fillMaxWidth())
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    onActualizarExitoso()
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Save, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Actualizar Ficha", fontWeight = FontWeight.Bold)
            }
        }
    }
}