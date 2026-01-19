package su.aks.lamp.db

import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverter
import su.aks.lamp.room.edit.RoomType

@Entity(tableName = "room")
class Room(
    @ColumnInfo(name = "id") @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "created_on") val createdOn: Long = System.currentTimeMillis() / 1000,
    @ColumnInfo(name = "room_type") val roomType: RoomType,
    @ColumnInfo(name = "name") val name: String
)

class RoomWithCounterLamp(
    @Embedded
    val room: Room,
    @ColumnInfo(name = "lamp_count")
    val totalLamp: Int = 0,
    @ColumnInfo(name = "lamp_burned_count")
    val lampBurned: Int = 0
)

class RoomTypeConverter {
    @TypeConverter
    fun fromMenuItemTypeList(roomType: RoomType): String {
        return roomType.name
    }

    @TypeConverter
    fun toMenuItemTypeList(data: String): RoomType {
        return RoomType.valueOf(data)
    }
}