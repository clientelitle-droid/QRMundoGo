package com.mund0.qrapp.key
import java.security.MessageDigest

object KeyDeriver {
    fun derive(qrPayload: String): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(qrPayload.toByteArray(Charsets.UTF_8))
        val alphabet = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"
        return buildString {
            for (i in 0 until 10) {
                val index = (digest[i].toInt() and 0xFF) % alphabet.length
                append(alphabet[index])
            }
        }
    }
}
