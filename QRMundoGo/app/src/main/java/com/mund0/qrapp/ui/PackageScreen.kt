package com.mund0.qrapp.ui
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.mund0.qrapp.usb.PackageExporter

@Composable
fun PackageScreen(nav: NavController, label: String, asset: String) {
    val ctx = LocalContext.current
    var done by remember { mutableStateOf(false) }
    val pick = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { r ->
        val uri: Uri? = r.data?.data
        if (uri != null) {
            PackageExporter.export(ctx, asset, uri)
            done = true
        }
    }
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Paquete $label", style = MaterialTheme.typography.titleLarge)
        Text("Elige tu USB/Almacenamiento para guardar el archivo.")
        Button(onClick = {
            val i = Intent(Intent.ACTION_CREATE_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "application/zip"
                putExtra(Intent.EXTRA_TITLE, asset)
            }
            pick.launch(i)
        }, Modifier.fillMaxWidth()) { Text("Guardar en USB") }
        if (done) Text("✅ Listo.", color = MaterialTheme.colorScheme.primary)
    }
}
