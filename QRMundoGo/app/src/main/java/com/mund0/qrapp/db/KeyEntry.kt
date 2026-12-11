package com.mund0.qrapp.db
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "key_history")
data class KeyEntry(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val qrPayload: String,
    val clave: String,
    val modelName: String,
    val fwVersion: String,
    val timestamp: Long = System.currentTimeMillis()
)
