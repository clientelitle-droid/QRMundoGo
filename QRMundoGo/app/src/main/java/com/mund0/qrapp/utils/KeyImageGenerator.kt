package com.mund0.qrapp.utils
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream

object KeyImageGenerator {
    fun generateCardBitmap(context: Context, clave: String, modelName: String, fwVersion: String, qrPayload: String): Bitmap {
        val width = 1080
        val height = 600
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), Paint().apply { color = Color.parseColor("#1A237E") })
        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE; textSize = 72f; typeface = Typeface.DEFAULT_BOLD }
        canvas.drawText("QR DESCIFRADO", 60f, 120f, titlePaint)
        val modelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.parseColor("#BBDEFB"); textSize = 56f }
        canvas.drawText("$modelName | FW v$fwVersion", 60f, 220f, modelPaint)
        canvas.drawLine(60f, 260f, (width - 60).toFloat(), 260f, Paint().apply { color = Color.WHITE; strokeWidth = 4f })
        val dataPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE; textSize = 44f }
        canvas.drawText("Data: $qrPayload", 60f, 340f, dataPaint)
        val keyPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.parseColor("#76FF03"); textSize = 72f; typeface = Typeface.MONOSPACE }
        canvas.drawText("CLAVE: $clave", 60f, 460f, keyPaint)
        return bitmap
    }
    fun saveToCacheAndShare(context: Context, bitmap: Bitmap, fileName: String): Uri {
        val cachePath = File(context.cacheDir, "images")
        cachePath.mkdirs()
        val file = File(cachePath, fileName)
        FileOutputStream(file).use { out -> bitmap.compress(Bitmap.CompressFormat.PNG, 100, out) }
        return FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    }
}
