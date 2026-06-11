package co.edu.cecar.appsmartbooks

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import co.edu.cecar.appsmartbooks.network.SessionManager
import co.edu.cecar.appsmartbooks.Navegacion.AppNavigation
import co.edu.cecar.appsmartbooks.ui.theme.APPSmartBooksTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        SessionManager.init(applicationContext)
        enableEdgeToEdge()
        setContent {
            APPSmartBooksTheme {
                AppNavigation()
            }
        }
    }
}
