package su.aks.lamp.db

import android.content.Context
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(entities = [Room::class, Lamp::class], version = 1)
@TypeConverters(value = [RoomTypeConverter::class])
abstract class LampDatabase : RoomDatabase() {

    abstract fun roomStore(): RoomStore
    abstract fun lampStore(): LampStore

    companion object {
        private const val DATABASE_NAME = "lamp-database.db"

        fun create(context: Context): LampDatabase {
            return androidx.room.Room.databaseBuilder(
                context = context,
                klass = LampDatabase::class.java,
                name = DATABASE_NAME
            ).fallbackToDestructiveMigration(true)
                .build()
        }

        fun delete(context: Context) {
            context.deleteDatabase(DATABASE_NAME)
        }
    }
}