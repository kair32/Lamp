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
    data object Successful: AddedLampSingleEvent()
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

    @Suppress("UNCHECKED_CAST")
    fun updateField(field: LampFieldState<*>) {
        _state.update { current ->
            when (field.config) {
                is LampFieldConfig.Name -> {
                    require(field.value is String) { "Name must be String" }
                        //возможно сюда стоит вкорячить реализацию валидации
                        //И брать данные из LampFieldState.LampFieldConfig.isValidate()
                    current.copy(name = field as LampFieldState<String>)
                }
                is LampFieldConfig.Manufacturer -> {
                    require(field.value is String) { "Manufacturer must be String" }
                    current.copy(manufacturer = field as LampFieldState<String>)
                }

                is LampFieldConfig.Model -> {
                    require(field.value is String) { "Model must be String" }
                    current.copy(model = field as LampFieldState<String>)
                }

                is LampFieldConfig.Base -> {
                    require(field.value is String) { "Base must be String" }
                    current.copy(base = field as LampFieldState<String>)
                }

                is LampFieldConfig.Power -> {
                    require(field.value is Int) { "Power must be Int" }
                    current.copy(power = field as LampFieldState<Int?>)
                }

                is LampFieldConfig.LuminousFlux -> {
                    require(field.value is Int) { "LuminousFlux must be Int" }
                    current.copy(luminousFlux = field as LampFieldState<Int?>)
                }

                is LampFieldConfig.Date -> {
                    require(field.value is Long?) { "Date must be Long?" }
                    current.copy(date = field as LampFieldState<Long?>)
                }

                is LampFieldConfig.ColorTemperature -> {
                    require(field.value is Int) { "ColorTemperature must be Int" }
                    current.copy(colorTemperature = field as LampFieldState<Int?>)
                }

                is LampFieldConfig.Warranty -> {
                    require(field.value is Int) { "Warranty must be Int" }
                    current.copy(warranty = field as LampFieldState<Int?>)
                }

                is LampFieldConfig.Notes -> {
                    require(field.value is String) { "Notes must be String" }
                    current.copy(notes = field as LampFieldState<String?>)
                }
            }
        }
    }

    fun onSave() {
        viewModelScope.launch(IO) {
            with(_state.value) {
                if (isValid()) {
                    try {
                        lampDatabase.saveLamp(
                            Lamp(
                                roomId = roomId,
                                name = name.value,
                                manufacturer = manufacturer.value,
                                model = model.value,
                                base = base.value,
                                power = power.value,
                                luminousFlux = luminousFlux.value,
                                payDate = date.value,
                                colorTemperature = colorTemperature.value,
                                warranty = warranty.value,
                                notes = notes.value,
                            )
                        )
                        _singleEvents.send(AddedLampSingleEvent.Successful)
                    }
                    catch (e: Exception) {}
                }
            }
        }

    }

    @AssistedFactory
    interface Factory {
        fun create(roomId: Int): AddedLampViewModel
    }
}