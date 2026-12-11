package com.mund0.qrapp.qr
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.barcode.BarcodeScannerOptions
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.common.InputImage

class QrAnalyzer(private val onResult: (String) -> Unit) : ImageAnalysis.Analyzer {
    private val scanner = BarcodeScanning.getClient(
        BarcodeScannerOptions.Builder().setBarcodeFormats(Barcode.FORMAT_QR_CODE).build()
    )
    override fun analyze(frame: ImageProxy) {
        val img = frame.image
        if (img != null) {
            scanner.process(InputImage.fromMediaImage(img, frame.imageInfo.rotationDegrees))
                .addOnSuccessListener { list -> list.firstOrNull()?.rawValue?.let(onResult) }
                .addOnCompleteListener { frame.close() }
        } else frame.close()
    }
}
