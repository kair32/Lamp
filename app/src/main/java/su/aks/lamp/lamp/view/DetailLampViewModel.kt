package su.aks.lamp.lamp.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import su.aks.lamp.db.LampDatabaseHolder

internal sealed class DetailLampSingleEvent {
    data object SuccessfulDelete : DetailLampSingleEvent()
}

@HiltViewModel(assistedFactory = DetailLampViewModel.Factory::class)
internal class DetailLampViewModel @AssistedInject constructor(
    @Assisted private val lampId: Int,
    private val lampDatabase: LampDatabaseHolder
) : ViewModel() {
    private val _singleEvents = Channel<DetailLampSingleEvent>()
    val singleEvents = _singleEvents.receiveAsFlow()

    val lamp = lampDatabase.getLampById(lampId)

    @OptIn(ExperimentalCoroutinesApi::class)
    fun getRoom() = lamp
        .filterNotNull()
        .flatMapConcat { lampDatabase.getRoom(it.roomId) }

    fun onBurnedOut(lampId: Int, isBurnedOut: Boolean) {
        viewModelScope.launch(IO) {
            lampDatabase.setBurnedOut(lampId, isBurnedOut)
        }
    }

    fun onDeleteLamp() {
        viewModelScope.launch(IO) {
            try {
                lampDatabase.deleteLamp(lampId)
                _singleEvents.send(DetailLampSingleEvent.SuccessfulDelete)
            } catch (e: Exception) {
            }
        }
    }

    @AssistedFactory
    interface Factory {
        fun create(lampId: Int): DetailLampViewModel
    }
}