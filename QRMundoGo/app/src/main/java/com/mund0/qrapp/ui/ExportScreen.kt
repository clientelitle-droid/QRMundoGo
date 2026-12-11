package com.mund0.qrapp.ui
import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.mund0.qrapp.utils.KeyImageGenerator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExportScreen(nav: NavController, clave: String, modelName: String, fwVersion: String, qrPayload: String) {
    val ctx = LocalContext.current
    val bitmap = remember { KeyImageGenerator.generateCardBitmap(ctx, clave, modelName, fwVersion, qrPayload) }
    Scaffold(topBar = {
        TopAppBar(title = { Text("Exportar") }, navigationIcon = {
            TextButton(onClick = { nav.popBackStack() }) { Text("←") }
        })
    }) { p ->
        Column(Modifier.padding(p).padding(16.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Card(elevation = CardDefaults.cardElevation(8.dp)) {
                Image(bitmap = bitmap.asImageBitmap(), contentDescription = "Clave", modifier = Modifier.fillMaxWidth())
            }
            OutlinedButton(onClick = {
                val cm = ctx.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
                cm.setPrimaryClip(android.content.ClipData.newPlainText("CLAVE", clave))
            }, modifier = Modifier.fillMaxWidth()) { Text("📋 Copiar CLAVE") }
            Button(onClick = {
                val uri = KeyImageGenerator.saveToCacheAndShare(ctx, bitmap, "clave_$clave.png")
                val share = Intent(Intent.ACTION_SEND).apply {
                    type = "image/png"
                    putExtra(Intent.EXTRA_STREAM, uri)
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                ctx.startActivity(Intent.createChooser(share, "Compartir"))
            }, modifier = Modifier.fillMaxWidth()) { Text("📤 Compartir Imagen") }
        }
    }
}
