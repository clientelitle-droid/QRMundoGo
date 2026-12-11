package com.mund0.qrapp.model

data class MundoGoModel(val name: String, val fwVersion: String)

object MundoGoModelParser {
    private val regex = Regex("UKG\\d+\\.(\\d+)\\.(\\d+)\\.(\\d+)\\.(\\d+)")
    fun detect(payload: String): MundoGoModel {
        val m = regex.find(payload)
        val fw = if (m != null) "${m.groupValues[3]}.${m.groupValues[4]}" else "?"
        val name = when {
            payload.contains("UKG3") -> "Mundo Go (V2)"
            payload.contains("UKG2") -> "Mundo Go (V1)"
            else -> "Deco Desconocido"
        }
        return MundoGoModel(name, fw)
    }
}
