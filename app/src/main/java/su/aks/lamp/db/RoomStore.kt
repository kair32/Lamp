package su.aks.lamp.db

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow


@Dao
interface RoomStore {
    @Insert
    suspend fun addRoom(room: Room)

    @Delete
    suspend fun deleteRoom(room: Room)

    @Query("SELECT * FROM room ORDER BY created_on DESC")
    fun loadRooms(): PagingSource<Int, Room>

    @Query("SELECT * FROM room WHERE id IN (:roomId)")
    fun getRoom(roomId: Int): Flow<Room?>
    @Query("""
        SELECT 
            room.*, 
            COUNT(lamp.id) as lamp_count,
            SUM(CASE WHEN lamp.burned_out = 1 THEN 1 ELSE 0 END) as lamp_burned_count
        FROM room
        LEFT JOIN lamp ON room.id = lamp.room_id
        GROUP BY room.id 
        ORDER BY room.created_on
    """)
    fun getRoomWithCounterLamp(): PagingSource<Int, RoomWithCounterLamp>
}