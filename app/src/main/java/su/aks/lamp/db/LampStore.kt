package su.aks.lamp.db

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LampStore {

    @Insert
    suspend fun addLamp(lamp: Lamp)

    @Query("DELETE FROM lamp WHERE id = :lampId")
    suspend fun deleteLamp(lampId: Int)

    @Query("SELECT * FROM lamp WHERE room_id = :roomId ORDER BY created_on DESC")
    fun loadLamps(roomId: Int): PagingSource<Int, Lamp>

    @Query("SELECT * FROM lamp WHERE id IN (:lampId)")
    fun getLamp(lampId: Int): Flow<Lamp?>


    @Query("UPDATE lamp SET burned_out = :isBurnedOut WHERE id = :lampId")
    suspend fun setBurnedOut(lampId: Int, isBurnedOut: Boolean)
}