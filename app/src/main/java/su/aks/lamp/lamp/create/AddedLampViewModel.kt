package su.aks.lamp.lamp.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import su.aks.lamp.db.Lamp
import su.aks.lamp.db.LampDatabaseHolder
import kotlin.String

internal sealed class AddedLampSingleEvent {
    data object Successful : AddedLampSingleEvent()
    data object NotValidate : AddedLampSingleEvent()
    data class Error(val msg: String?) : AddedLampSingleEvent()
}

@HiltViewModel(assistedFactory = AddedLampViewModel.Factory::class)
internal class AddedLampViewModel @AssistedInject constructor(
    @Assisted private val roomId: Int,
    private val lampDatabase: LampDatabaseHolder
) : ViewModel() {
    private val _state = MutableStateFlow(AddedLampState())
    val state = _state.asStateFlow()

    private val _singleEvents = Channel<AddedLampSingleEvent>()
    val singleEvents = _singleEvents.receiveAsFlow()

    fun updateName(value: String) {
        _state.update {
            it.copy(
                name = value,
                isValidateName = if (value.isBlank()) StatusField.NOT_VALIDATE else StatusField.VALIDATE
            )
        }
    }

    fun updateManufacturer(value: String) {
        _state.update {
            it.copy(
                manufacturer = value,
                isValidateManufacturer = StatusField.updateStatus(value)
            )
        }
    }

    fun updateModel(value: String) {
        _state.update {
            it.copy(
                model = value,
                isValidateModel = StatusField.updateStatus(value)
            )
        }
    }

    fun updateBase(value: String) {
        _state.update {
            it.copy(
                base = value,
                isValidateBase = StatusField.updateStatus(value)
            )
        }
    }

    fun updatePower(value: String) {
        value.toIntOrNull()?.let { valueInt ->
            _state.update { it.copy(power = valueInt) }
        }
    }

    fun updateLuminousFlux(value: String) {
        value.toIntOrNull()?.let { valueInt ->
            _state.update { it.copy(luminousFlux = valueInt) }
        }
    }

    fun updateColorTemperature(value: Int) {
        _state.update { it.copy(colorTemperature = value) }
    }

    fun updateDate(value: Long?) {
        _state.update { it.copy(date = value) }
    }

    fun updateWarranty(value: String) {
        value.toIntOrNull()?.let { valueInt ->
            _state.update { it.copy(warranty = valueInt) }
        }
    }

    fun updateNotes(value: String) {
        _state.update { it.copy(notes = value) }
    }


    fun onSave() {
        viewModelScope.launch(IO) {
            with(_state.value) {
                if (isValid()) {
                    try {
                        lampDatabase.saveLamp(
                            Lamp(
                                roomId = roomId,
                                name = name,
                                manufacturer = manufacturer,
                                model = model,
                                base = base,
                                power = power,
                                luminousFlux = luminousFlux,
                                payDate = date,
                                colorTemperature = colorTemperature,
                                warranty = warranty,
                                notes = notes,
                            )
                        )
                        _singleEvents.send(AddedLampSingleEvent.Successful)
                    } catch (e: Exception) {
                        _singleEvents.send(AddedLampSingleEvent.Error(e.message))
                    }
                } else {
                    _singleEvents.send(AddedLampSingleEvent.NotValidate)
                    _state.update {
                        it.copy(
                            isValidateName = StatusField.updateStatus(name),
                            isValidateManufacturer = StatusField.updateStatus(manufacturer),
                            isValidateModel = StatusField.updateStatus(model),
                            isValidateBase = StatusField.updateStatus(base),
                        )
                    }
                }
            }
        }

    }

    @AssistedFactory
    interface Factory {
        fun create(roomId: Int): AddedLampViewModel
    }
}