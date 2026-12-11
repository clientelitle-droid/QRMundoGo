package com.mund0.qrapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.*
import com.mund0.qrapp.db.AppDatabase
import com.mund0.qrapp.db.KeyDao
import com.mund0.qrapp.ui.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val dao = AppDatabase.getInstance(this).keyDao()
        setContent { MaterialTheme { AppNav(dao) } }
    }
}

@Composable
fun AppNav(dao: KeyDao) {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "home") {
        composable("home") { HomeScreen(nav) }
        composable("scan") { ScanScreen(nav) }
        composable("result/{qr}") { b ->
            ResultScreen(nav, b.arguments?.getString("qr") ?: "", dao)
        }
        composable("export/{clave}/{model}/{fw}/{qr}") { b ->
            ExportScreen(
                nav,
                b.arguments?.getString("clave") ?: "",
                b.arguments?.getString("model") ?: "",
                b.arguments?.getString("fw") ?: "",
                b.arguments?.getString("qr") ?: ""
            )
        }
        composable("downgrade") { PackageScreen(nav, "v39", "ajustes_v39.zip") }
        composable("upgrade") { PackageScreen(nav, "v40", "ajustes_v40.zip") }
        composable("help") { HelpScreen(nav) }
        composable("history") { HistoryScreen(nav, dao) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(nav: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("QR Mundo Go") }) }) { p ->
        Column(Modifier.padding(p).padding(16.dp).fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Menú Principal", style = MaterialTheme.typography.titleLarge)
            MenuBtn("📷 Escanear QR", Modifier) { nav.navigate("scan") }
            MenuBtn("⬇️ Downgrade V39", Modifier) { nav.navigate("downgrade") }
            MenuBtn("⬆️ Upgrade V40", Modifier) { nav.navigate("upgrade") }
            MenuBtn("🕒 Historial", Modifier) { nav.navigate("history") }
            MenuBtn("❓ Ayuda", Modifier) { nav.navigate("help") }
        }
    }
}

@Composable
fun MenuBtn(t: String, m: Modifier, onClick: () -> Unit) {
    Button(onClick, m.fillMaxWidth()) { Text(t) }
}
