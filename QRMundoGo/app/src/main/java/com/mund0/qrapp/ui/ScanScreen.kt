package com.mund0.qrapp.ui
import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import com.mund0.qrapp.qr.QrAnalyzer
import java.util.concurrent.Executors

@Composable
fun ScanScreen(nav: NavController) {
    val ctx = LocalContext.current
    val perm = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {}
    LaunchedEffect(Unit) { perm.launch(Manifest.permission.CAMERA) }
    var qr by remember { mutableStateOf<String?>(null) }
    val executor = remember { Executors.newSingleThreadExecutor() }
    DisposableEffect(Unit) { onDispose { executor.shutdown() } }
    Column(Modifier.fillMaxSize()) {
        Text("Apunta a la pantalla de Ajustes", Modifier.padding(12.dp))
        AndroidView(factory = { c -> PreviewView(c).apply { scaleType = PreviewView.ScaleType.FILL_CENTER } }, modifier = Modifier.weight(1f).fillMaxWidth()) { preview ->
            val provider = ProcessCameraProvider.getInstance(ctx).get()
            val previewUse = Preview.Builder().build().also { it.setSurfaceProvider(preview.surfaceProvider) }
            val analysis = ImageAnalysis.Builder().setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST).build().also { it.setAnalyzer(executor, QrAnalyzer { r -> qr = r }) }
            try {
                provider.unbindAll()
                provider.bindToLifecycle(LocalLifecycleOwner.current, CameraSelector.DEFAULT_BACK_CAMERA, previewUse, analysis)
            } catch (_: Exception) {}
        }
        qr?.let { LaunchedEffect(it) { nav.navigate("result/$it") } }
    }
}
