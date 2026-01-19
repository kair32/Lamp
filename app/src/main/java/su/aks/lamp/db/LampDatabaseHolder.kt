package su.aks.lamp.db

import android.content.Context
import androidx.paging.PagingSource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

interface LampDatabaseHolder {
    suspend fun saveRoom(room: Room)

    suspend fun deleteRoom(room: Room)

    fun loadRooms(): PagingSource<Int, Room>

    fun getRoom(roomId: Int): Flow<Room?>

    fun loadRoomsWithCounterLamp(): PagingSource<Int, RoomWithCounterLamp>

    fun getLampsByRoomId(roomId: Int): PagingSource<Int, Lamp>
    fun getLampById(lampId: Int): Flow<Lamp?>
    suspend fun saveLamp(lamp: Lamp)

    suspend fun deleteLamp(lampId: Int)

    suspend fun delete()
    suspend fun setBurnedOut(lampId: Int, isBurnedOut: Boolean)
}

class LampDatabaseHolderImpl(private val context: Context) : LampDatabaseHolder {
    private val lampDatabase: LampDatabase = LampDatabase.create(context)

    override suspend fun saveRoom(room: Room) = lampDatabase.roomStore().addRoom(room)

    override suspend fun deleteRoom(room: Room) = lampDatabase.roomStore().deleteRoom(room)

    override fun loadRooms(): PagingSource<Int, Room> = lampDatabase.roomStore().loadRooms()

    override fun getRoom(roomId: Int): Flow<Room?> = lampDatabase.roomStore().getRoom(roomId)

    override fun loadRoomsWithCounterLamp(): PagingSource<Int, RoomWithCounterLamp> = lampDatabase.roomStore().getRoomWithCounterLamp()


    override fun getLampsByRoomId(roomId: Int): PagingSource<Int, Lamp> =
        lampDatabase.lampStore().loadLamps(roomId)

    override fun getLampById(lampId: Int): Flow<Lamp?> = lampDatabase.lampStore().getLamp(lampId)

    override suspend fun saveLamp(lamp: Lamp) = lampDatabase.lampStore().addLamp(lamp)

    override suspend fun deleteLamp(lampId: Int) = lampDatabase.lampStore().deleteLamp(lampId)

    override suspend fun delete() {
        withContext(Dispatchers.IO) {
            LampDatabase.delete(context)
        }
    }

    override suspend fun setBurnedOut(lampId: Int, isBurnedOut: Boolean) =
        lampDatabase.lampStore().setBurnedOut(lampId, isBurnedOut)
}