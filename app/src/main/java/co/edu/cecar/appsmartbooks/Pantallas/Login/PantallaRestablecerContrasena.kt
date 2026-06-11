package co.edu.cecar.appsmartbooks.Pantallas.Login

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRestablecerContrasena(
    onContrasenaCambiada: () -> Unit,
    onBack: () -> Unit
) {
    var codigoVerificacion by remember { mutableStateOf("") }
    var nuevaContrasena by remember { mutableStateOf("") }
    var confirmarContrasena by remember { mutableStateOf("") }

    // Regra del negocio: Validar que ambos campos contengan exactamente el mismo valor
    val contrasenasCoinciden = nuevaContrasena == confirmarContrasena && nuevaContrasena.isNotBlank()
    val formularioValido = codigoVerificacion.isNotBlank() && contrasenasCoinciden

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nuevo Password", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFC0392B)
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Actualizar Credenciales", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Introduzca el código recibido y asigne su nueva clave de acceso.", style = MaterialTheme.typography.bodyMedium)

            // Campo para el Token o Código de verificación
            OutlinedTextField(
                value = codigoVerificacion,
                onValueChange = { codigoVerificacion = it },
                label = { Text("Código de Verificación") },
                leadingIcon = { Icon(Icons.Default.Key, null) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            // Campo: Nueva Contraseña
            OutlinedTextField(
                value = nuevaContrasena,
                onValueChange = { nuevaContrasena = it },
                label = { Text("Nueva Contraseña") },
                leadingIcon = { Icon(Icons.Default.Lock, null) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                visualTransformation = PasswordVisualTransformation()
            )

            // Campo: Confirmación Adicional Obligatoria
            OutlinedTextField(
                value = confirmarContrasena,
                onValueChange = { confirmarContrasena = it },
                label = { Text("Confirmar Nueva Contraseña") },
                leadingIcon = { Icon(Icons.Default.Lock, null) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                isError = nuevaContrasena != confirmarContrasena && confirmarContrasena.isNotBlank()
            )

            // Feedback visual de alerta en caso de no coincidir
            if (nuevaContrasena != confirmarContrasena && confirmarContrasena.isNotBlank()) {
                Text(
                    text = "Las contraseñas no coinciden",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    // ========================================================
                    // ESPACIO PARA API: POST /api/Seguridad/restablecer-contrasena
                    // ========================================================
                    // TODO: Enviar (codigoVerificacion, nuevaContrasena) al servidor.
                    // ========================================================

                    onContrasenaCambiada()
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = formularioValido, // Protegido por la regla de validación de igualdad
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFC0392B),
                    disabledContainerColor = Color(0xFFC0392B).copy(alpha = 0.5f)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Confirmar y Restablecer")
            }
        }
    }
}