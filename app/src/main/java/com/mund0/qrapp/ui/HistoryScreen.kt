package com.mund0.qrapp.ui
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.mund0.qrapp.db.KeyDao
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(nav: NavController, dao: KeyDao) {
    val entries by dao.getAll().collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()
    val fmt = remember { SimpleDateFormat("dd/MM HH:mm", Locale.getDefault()) }
    Scaffold(topBar = {
        TopAppBar(title = { Text("Historial") }, navigationIcon = {
            TextButton(onClick = { nav.popBackStack() }) { Text("←") }
        })
    }) { p ->
        if (entries.isEmpty()) {
            Box(Modifier.padding(p).fillMaxSize()) {
                Text("Sin claves.", Modifier.padding(24.dp))
            }
        } else {
            LazyColumn(Modifier.padding(p).padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(entries, key = { it.id }) { entry ->
                    Card(modifier = Modifier.fillMaxWidth().clickable { nav.navigate("result/${entry.qrPayload}") }) {
                        Column(Modifier.padding(16.dp)) {
                            Text(entry.modelName, style = MaterialTheme.typography.titleSmall)
                            Text("FW v${entry.fwVersion} - ${fmt.format(Date(entry.timestamp))}", style = MaterialTheme.typography.bodySmall)
                            Text("✅ ${entry.clave}", fontFamily = FontFamily.Monospace, style = MaterialTheme.typography.titleMedium)
                        }
                    }
                }
                item {
                    Button(
                        onClick = { scope.launch { dao.clearAll() } },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Borrar todo") }
                }
            }
        }
    }
}
