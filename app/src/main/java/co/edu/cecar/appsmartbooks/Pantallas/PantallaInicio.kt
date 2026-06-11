package co.edu.cecar.appsmartbooks.Pantallas

import android.util.Log
import androidx.compose.foundation.background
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
import co.edu.cecar.appsmartbooks.Models.DashboardMetrics
import co.edu.cecar.appsmartbooks.Models.VentaReciente
import co.edu.cecar.appsmartbooks.data.repository.DashboardRepository
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale

@Composable
fun PantallaInicio(
    onIrAClientes: () -> Unit,
    onIrALibros: () -> Unit,
    onIrALotes: () -> Unit,
    onIrAInventario: () -> Unit,
    onIrAVentas: () -> Unit,
    onIrAUsuarios: () -> Unit,
    onCerrarSesion: () -> Unit,
    usuarioAutenticado: String = "Ing. en proceso"
) {
    var metricas by remember { mutableStateOf(DashboardMetrics("0", "0", "0", "$0.00")) }
    val ventasDelDia = remember { mutableStateListOf<VentaReciente>() }
    var estaCargando by remember { mutableStateOf(true) }
    
    val dashboardRepository = remember { DashboardRepository() }
    val currencyFormatter = remember { 
        NumberFormat.getCurrencyInstance(Locale("es", "CO")).apply {
            maximumFractionDigits = 0
        }
    }

    LaunchedEffect(Unit) {
        estaCargando = true
        val result = dashboardRepository.obtenerResumen()
        
        result.onSuccess { dto ->
            metricas = DashboardMetrics(
                totalClientes = (dto.totalClientes ?: 0).toString(),
                librosRegistrados = (dto.totalLibros ?: 0).toString(),
                ventasMes = (dto.ventasMes ?: 0).toString(),
                ingresosMes = currencyFormatter.format(dto.ingresosMes ?: 0.0)
            )
            ventasDelDia.clear()
            dto.ventasHoy?.let { list ->
                ventasDelDia.addAll(list.map { v ->
                    val horaFormateada = try {
                        val partesT = v.fecha?.split("T") ?: listOf("", "")
                        val horaCompleta = partesT.getOrNull(1)?.substringBefore(".") ?: ""
                        val horaPartes = horaCompleta.split(":")
                        val h = horaPartes[0].toInt()
                        val m = horaPartes[1]
                        val ampm = if (h >= 12) "p. m." else "a. m."
                        val h12 = if (h == 0) 12 else if (h > 12) h - 12 else h
                        "$h12:$m $ampm"
                    } catch (e: Exception) {
                        v.fecha ?: "--:--"
                    }

                    val facturaCodigo = if (!v.numeroComprobante.isNullOrBlank()) {
                        v.numeroComprobante
                    } else if (!v.id.isNullOrBlank()) {
                        v.id
                    } else {
                        "---"
                    }

                    VentaReciente(
                        id = v.id ?: "",
                        cliente = "Factura #$facturaCodigo",
                        monto = currencyFormatter.format(v.total ?: v.monto ?: 0.0),
                        hora = horaFormateada
                    )
                })
            }
        }.onFailure {
            Log.e("DASHBOARD", "Error cargando datos", it)
            metricas = DashboardMetrics("0", "0", "0", "$ 0")
        }
        estaCargando = false
    }

    if (estaCargando) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    } else {
        ContenidoDashboard(
            padding = PaddingValues(0.dp),
            metricas = metricas,
            ventasRecientes = ventasDelDia
        )
    }
}

@Composable
fun ContenidoDashboard(
    padding: PaddingValues,
    metricas: DashboardMetrics,
    ventasRecientes: List<VentaReciente>
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item { 
            Column(modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)) {
                Text(
                    text = "¡Hola de nuevo!",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Aquí tienes el resumen de hoy en la librería.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Componente 2: Grid 2x2 de Tarjetas de Métricas del Negocio
        item {
            val azulSolicitado = androidx.compose.ui.graphics.Color(0xFF2738F5)
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    MetricCard("Total Clientes", metricas.totalClientes, Icons.Default.People, Modifier.weight(1f), colorBorde = MaterialTheme.colorScheme.primary)
                    MetricCard("Libros Registrados", metricas.librosRegistrados, Icons.Default.AutoStories, Modifier.weight(1f), colorBorde = azulSolicitado)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    MetricCard("Ventas Mes", metricas.ventasMes, Icons.Default.ShoppingBag, Modifier.weight(1f), colorBorde = MaterialTheme.colorScheme.primary)
                    MetricCard("Ingresos Mes", metricas.ingresosMes, Icons.Default.AttachMoney, Modifier.weight(1f), colorBorde = azulSolicitado)
                }
            }
        }

        // Sección divisoria para las transacciones diarias
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Últimas ventas de hoy",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 8.dp)
                )
                if (ventasRecientes.isNotEmpty()) {
                    Badge(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.primary
                    ) {
                        Text(ventasRecientes.size.toString())
                    }
                }
            }
        }

        // Componente 3: Lista Dinámica de Ventas Recientes o Mensaje de Vacío
        if (ventasRecientes.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Box(modifier = Modifier.padding(24.dp).fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text("No se registran ventas en la jornada actual.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        } else {
            items(ventasRecientes) { venta ->
                FilaVentaMinima(venta = venta)
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
fun FilaVentaMinima(venta: VentaReciente) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier.padding(12.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                val azulIcono = androidx.compose.ui.graphics.Color(0xFF2738F5)
                Surface(
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                    color = azulIcono.copy(alpha = 0.15f),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.Default.ReceiptLong,
                            contentDescription = null,
                            tint = azulIcono,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = venta.cliente,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.Schedule,
                            contentDescription = null,
                            modifier = Modifier.size(12.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = venta.hora,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            Text(
                text = venta.monto,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun MetricCard(
    titulo: String,
    valor: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier,
    colorBorde: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.primary
) {
    Card(
        modifier = modifier.height(130.dp),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
    ) {
        Column {
            // Línea de color superior estilo Web
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(colorBorde)
            )
            
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = titulo,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.weight(1f)
                    )
                    Surface(
                        shape = androidx.compose.foundation.shape.CircleShape,
                        color = colorBorde.copy(alpha = 0.1f),
                        modifier = Modifier.size(32.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                icon,
                                contentDescription = null,
                                tint = colorBorde,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.weight(1f))
                
                // Valor con tamaño de fuente dinámico para evitar saltos de línea
                Text(
                    text = valor,
                    style = if (valor.length > 10) MaterialTheme.typography.titleMedium else MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                )
            }
        }
    }
}
