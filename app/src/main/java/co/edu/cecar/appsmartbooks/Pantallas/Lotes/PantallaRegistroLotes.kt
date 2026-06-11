package co.edu.cecar.appsmartbooks.Pantallas.Lotes

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import co.edu.cecar.appsmartbooks.Models.Lote
import co.edu.cecar.appsmartbooks.Repositories.LotesRepository
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRegistroLote(
    onGuardarExitoso: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val repository = remember { LotesRepository() }

    var loteNumero by remember { mutableStateOf("") }
    var estaGuardando by remember { mutableStateOf(false) }

    val formularioValido = loteNumero.isNotBlank() && loteNumero.toIntOrNull() != null

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Registro de Lote Operativo",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = "Ingrese el número de lote para trazabilidad de inventario.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Campo: Número del Lote (Solo números según Swagger)
            OutlinedTextField(
                value = loteNumero,
                onValueChange = { loteNumero = it },
                label = { Text("Número de Lote") },
                placeholder = { Text("Ej: 20261") },
                modifier = Modifier.fillMaxWidth(),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Spacer(modifier = Modifier.weight(1f))

            // Botón de Envío
            Button(
                onClick = {
                    estaGuardando = true
                    val num = loteNumero.toInt()

                    scope.launch {
                        repository.crearLote(num)
                            .onSuccess {
                                Toast.makeText(context, "Lote registrado con éxito", Toast.LENGTH_SHORT).show()
                                onGuardarExitoso()
                            }
                            .onFailure { error ->
                                Toast.makeText(context, "Error: ${error.message}", Toast.LENGTH_LONG).show()
                            }
                        estaGuardando = false
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                enabled = formularioValido && !estaGuardando
            ) {
                if (estaGuardando) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp), color = MaterialTheme.colorScheme.onPrimary)
                } else {
                    Icon(Icons.Default.Save, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Registrar Lote")
                }
            }
        }
    }
}
