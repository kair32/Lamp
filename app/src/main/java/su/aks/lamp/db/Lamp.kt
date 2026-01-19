package su.aks.lamp.db

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "lamp",
    foreignKeys = [
        ForeignKey(
            entity = Room::class,
            parentColumns = ["id"],
            childColumns = ["room_id"],
            onDelete = ForeignKey.CASCADE,
            onUpdate = ForeignKey.CASCADE
        )
    ],
    indices = [Index("room_id")]
)
class Lamp(
    @ColumnInfo(name = "id") @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "created_on") val createdOn: Long = System.currentTimeMillis() / 1000,
    @ColumnInfo(name = "room_id") val roomId: Int,
    @ColumnInfo(name = "name") val name: String,
    @ColumnInfo(name = "manufacturer") val manufacturer: String,
    @ColumnInfo(name = "model") val model: String? = null,
    @ColumnInfo(name = "base") val base: String,
    @ColumnInfo(name = "power") val power: Int? = null,
    @ColumnInfo(name = "luminous_flux") val luminousFlux: Int? = null,
    @ColumnInfo(name = "pay_date") val payDate: Long? = null,
    @ColumnInfo(name = "color_temperature") val colorTemperature: Int? = null,
    @ColumnInfo(name = "warranty") val warranty: Int? = null,
    @ColumnInfo(name = "notes") val notes: String? = null,
    @ColumnInfo(name = "cri") val cri: Int? = null,
    @ColumnInfo(name = "burned_out") val isBurnedOut: Boolean = false,
)