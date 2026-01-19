package su.aks.lamp.room.edit

import androidx.compose.runtime.Stable

@Stable
data class EditRoomState(
    val selectRoom: RoomType? = null,
    val name: String = "",
) {
    val isSaveEnabled: Boolean
        get() = name.isNotBlank() && selectRoom != null
}