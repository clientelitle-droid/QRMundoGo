package com.mund0.qrapp.usb
import android.content.Context
import android.net.Uri

object PackageExporter {
    fun export(ctx: Context, assetName: String, dest: Uri) {
        ctx.assets.open(assetName).use { input ->
            ctx.contentResolver.openOutputStream(dest)?.use { out -> input.copyTo(out) }
        }
    }
}
