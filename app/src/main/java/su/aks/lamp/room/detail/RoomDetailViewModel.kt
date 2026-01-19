package su.aks.lamp.room.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import su.aks.lamp.db.LampDatabaseHolder

@HiltViewModel(assistedFactory = RoomDetailViewModel.Factory::class)
internal class RoomDetailViewModel @AssistedInject constructor(
    @Assisted private val roomId: Int,
    private val lampDatabase: LampDatabaseHolder
) : ViewModel() {

    val room = lampDatabase.getRoom(roomId)

    val lamps = Pager(
        config = PagingConfig(
            pageSize = 15,
            maxSize = 45
        )
    ) {
        lampDatabase.getLampsByRoomId(roomId)
    }.flow.cachedIn(viewModelScope)

    @AssistedFactory
    interface Factory {
        fun create(roomId: Int): RoomDetailViewModel
    }
}