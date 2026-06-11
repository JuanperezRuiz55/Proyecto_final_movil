package co.edu.cecar.appsmartbooks.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = ColorPrimarioRojo,
    secondary = ColorSecundarioAzul,
    tertiary = Pink80,
    background = Color(0xFF1C1C1E), // Fondo gris oscuro un poco más claro que el negro puro
    surface = Color(0xFF2C2C2E),    // Superficie un poco más clara para contraste
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color.White,
    onSurface = Color.White,
    onSurfaceVariant = Color(0xFFF2F2F7) // Un gris muy claro, casi blanco, para texto secundario
)

private val LightColorScheme = lightColorScheme(
    primary = ColorPrimarioRojo,
    secondary = ColorSecundarioAzul,
    background = ColorFondoWeb,
    surface = ColorFondoWeb,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = ColorTextoOscuro,
    onSurface = ColorTextoOscuro
)

@Composable
fun APPSmartBooksTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Desactivamos color dinámico por defecto para mantener la identidad visual de la web
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}