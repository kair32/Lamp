package su.aks.lamp.lamp.create

import su.aks.lamp.ui.components.convertMillisToDate

data class AddedLampState(
    val name: String = "",
    val manufacturer: String = "",
    val model: String = "",
    val base: String = "",
    val power: Int? = null,
    val luminousFlux: Int? = null,
    val date: Long? = null,
    val colorTemperature: Int? = null,
    val warranty: Int? = null,
    val notes: String? = null,

    val isValidateName: StatusField = StatusField.NUN,
    val isValidateManufacturer: StatusField = StatusField.NUN,
    val isValidateModel: StatusField = StatusField.NUN,
    val isValidateBase: StatusField = StatusField.NUN,
) {
    fun isValid(): Boolean {
        return isValidateName == StatusField.VALIDATE &&
                isValidateManufacturer == StatusField.VALIDATE &&
                isValidateModel == StatusField.VALIDATE &&
                isValidateBase == StatusField.VALIDATE
    }

    fun getDisplayDate(): String = convertMillisToDate(date)
}

enum class StatusField {
    NOT_VALIDATE, NUN, VALIDATE;
    companion object {
        fun updateStatus(value: String) =  if (value.isBlank()) NOT_VALIDATE else VALIDATE
    }
}