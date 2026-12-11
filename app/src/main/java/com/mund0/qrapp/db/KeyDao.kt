package com.mund0.qrapp.db
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface KeyDao {
    @Insert
    suspend fun insert(entry: KeyEntry)

    @Query("SELECT * FROM key_history ORDER BY timestamp DESC")
    fun getAll(): Flow<List<KeyEntry>>

    @Query("SELECT * FROM key_history WHERE clave = :clave LIMIT 1")
    suspend fun findByClave(clave: String): KeyEntry?

    @Query("DELETE FROM key_history")
    suspend fun clearAll()
}
