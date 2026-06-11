package co.edu.cecar.appsmartbooks.Pantallas.Libros

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.cecar.appsmartbooks.Models.Libro

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRegistroLibro(
    onGuardarExitoso: () -> Unit,
    onBack: () -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var nivel by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf("") }
    var edicion by remember { mutableStateOf("") }
    var lote by remember { mutableStateOf("") }
    var unidades by remember { mutableStateOf("") }
    var costo by remember { mutableStateOf("") }
    var precioVenta by remember { mutableStateOf("") }

    // Alertas de la regla de negocio
    var errorLoteDuplicado by remember { mutableStateOf(false) }

    val camposCompletos = nombre.isNotBlank() && lote.isNotBlank() && unidades.isNotBlank()

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Detalles del Texto", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Título del Libro") }, modifier = Modifier.fillMaxWidth())
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(value = nivel, onValueChange = { nivel = it }, label = { Text("Nivel (A1/B1)") }, modifier = Modifier.weight(1f))
                        OutlinedTextField(value = tipo, onValueChange = { tipo = it }, label = { Text("Tipo (SB/WB)") }, modifier = Modifier.weight(1f))
                    }
                    OutlinedTextField(value = edicion, onValueChange = { edicion = it }, label = { Text("Edición") }, modifier = Modifier.fillMaxWidth())

                    // Input de Lote con validación reactiva
                    OutlinedTextField(
                        value = lote,
                        onValueChange = {
                            lote = it
                            errorLoteDuplicado = false // Resetear alerta al escribir
                        },
                        label = { Text("Código de Lote Asignado") },
                        isError = errorLoteDuplicado,
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (errorLoteDuplicado) {
                        Text("Regla de CDI: Este libro ya se encuentra indexado en este lote.", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(value = unidades, onValueChange = { unidades = it }, label = { Text("Unidades") }, modifier = Modifier.weight(1f))
                        OutlinedTextField(value = costo, onValueChange = { costo = it }, label = { Text("Costo Compra") }, modifier = Modifier.weight(1f))
                    }
                    OutlinedTextField(value = precioVenta, onValueChange = { precioVenta = it }, label = { Text("Precio Venta Público") }, modifier = Modifier.fillMaxWidth())
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    if (lote.trim() == "LOT-EXISTENTE") {
                        errorLoteDuplicado = true
                    } else {
                        onGuardarExitoso()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = camposCompletos,
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Save, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Catalogar e Indexar Inventario", fontWeight = FontWeight.Bold)
            }
        }
    }
}