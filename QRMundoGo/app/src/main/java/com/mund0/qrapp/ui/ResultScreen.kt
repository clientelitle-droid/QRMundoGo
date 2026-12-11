package com.mund0.qrapp.ui
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.mund0.qrapp.db.KeyDao
import com.mund0.qrapp.db.KeyEntry
import com.mund0.qrapp.key.KeyDeriver
import com.mund0.qrapp.model.MundoGoModelParser
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(nav: NavController, qr: String, dao: KeyDao) {
    val model = remember { MundoGoModelParser.detect(qr) }
    val clave = remember { KeyDeriver.derive(qr) }
    LaunchedEffect(qr) {
        if (dao.findByClave(clave) == null) {
            dao.insert(KeyEntry(qrPayload = qr, clave = clave, modelName = model.name, fwVersion = model.fwVersion))
        }
    }
    Scaffold(topBar = {
        TopAppBar(title = { Text("Resultado") }, navigationIcon = {
            TextButton(onClick = { nav.popBackStack() }) { Text("←") }
        })
    }) { p ->
        Card(Modifier.padding(p).padding(16.dp)) {
            Column(Modifier.padding(16.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("🔓 QR DESCIFRADO", style = MaterialTheme.typography.titleLarge)
                Text("📺 ${model.name} | FW v${model.fwVersion}")
                Divider()
                Text("📄 Data: $qr")
                Text("✅ CLAVE: $clave", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                Button(onClick = { nav.navigate("export/$clave/${model.name}/${model.fwVersion}/$qr") }, Modifier.fillMaxWidth()) { Text("📤 Exportar") }
                Button(onClick = { nav.navigate("downgrade") }, Modifier.fillMaxWidth()) { Text("⬇️ V39") }
                Button(onClick = { nav.navigate("upgrade") }, Modifier.fillMaxWidth()) { Text("⬆️ V40") }
            }
        }
    }
}
