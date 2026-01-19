package su.aks.lamp.room.edit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import su.aks.lamp.db.LampDatabaseHolder
import su.aks.lamp.db.Room

internal sealed class EditRoomSingleEvent {
    data object Successful: EditRoomSingleEvent()
}
@HiltViewModel
internal class EditRoomViewModel @Inject constructor(
    private val lampDatabase: LampDatabaseHolder
) : ViewModel() {
    private val _singleEvents = Channel<EditRoomSingleEvent>()
    val singleEvents = _singleEvents.receiveAsFlow()

    private val _state = MutableStateFlow(EditRoomState())
    val state = _state.asStateFlow()

    fun onTextChange(text: String) {
        _state.update { it.copy(name = text.trim()) }
    }

    fun onSelectRoom(room: RoomType) {
        _state.update { it.copy(selectRoom = room) }
    }

    fun onSaveRoom() {
        viewModelScope.launch(IO) {
            try {
                lampDatabase.saveRoom(
                    Room(
                        roomType = _state.value.selectRoom!!,
                        name = _state.value.name
                    )
                )
                _singleEvents.send(EditRoomSingleEvent.Successful)
            } catch (e: Exception) {
            }
        }
    }
}