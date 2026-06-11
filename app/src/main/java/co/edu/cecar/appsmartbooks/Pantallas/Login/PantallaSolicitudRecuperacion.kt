package co.edu.cecar.appsmartbooks.Pantallas.Login

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaSolicitudRecuperacion(
    onCodigoEnviado: () -> Unit,
    onBack: () -> Unit
) {
    var correo by remember { mutableStateOf("") }
    var estaCargando by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Recuperar Clave", color = Color.White) },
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
            Text("Restablecer Contraseña", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(
                "Ingrese el correo electrónico institucional asociado a su cuenta de SmartBook. Le enviaremos un código de verificación.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            OutlinedTextField(
                value = correo,
                onValueChange = { correo = it },
                label = { Text("Correo electrónico") },
                leadingIcon = { Icon(Icons.Default.Email, null) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    estaCargando = true

                    // ========================================================
                    // ESPACIO PARA API: POST /api/Seguridad/solicitar-recuperacion
                    // ========================================================
                    // TODO: Enviar el correo electrónico para gatillar el mensaje OTP
                    // ========================================================

                    estaCargando = false
                    onCodigoEnviado() // Navega al paso del código
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = correo.contains("@") && !estaCargando,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFC0392B),
                    disabledContainerColor = Color(0xFFC0392B).copy(alpha = 0.5f)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                if (estaCargando) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White)
                } else {
                    Text("Enviar Código de Verificación")
                }
            }
        }
    }
}