package com.mund0.qrapp.ui
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HelpScreen(nav: NavController) {
    Column(Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        TextButton(onClick = { nav.popBackStack() }) { Text("← Volver") }
        Text("Decos soportados", style = MaterialTheme.typography.titleLarge)
        Text("• Mundo Go V1 (UKG2)\n• Mundo Go V2 (UKG3)\n• Entel / Audiobox")
    }
}
