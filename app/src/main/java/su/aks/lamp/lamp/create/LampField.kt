package su.aks.lamp.lamp.create

import androidx.annotation.StringRes
import androidx.compose.ui.text.input.KeyboardType
import su.aks.lamp.R
import su.aks.lamp.ui.components.convertDateToMillis
import su.aks.lamp.ui.components.convertMillisToDate

sealed class LampFieldConfig<T>(
    @StringRes val titleId: Int,
    @StringRes val hintRes: Int,
    @StringRes val errorRes: Int? = null,
    val maxLines: Int = 1,
    val keyboardType: KeyboardType = KeyboardType.Text,
    //val inputTransformers: InputTransformer = InputTransformer
) {
    abstract fun isValidate(value: T): Boolean
    abstract fun parseInput(input: String): T
    abstract fun formatForDisplay(value: T): String
    abstract fun getDefaultValue(): T

    object Name : LampFieldConfig<String>(
        titleId = R.string.name,
        hintRes = R.string.name_example,
        errorRes = R.string.field_mandatory
    ) {
        override fun isValidate(value: String): Boolean = value.isNotBlank()
        override fun parseInput(input: String): String = input
        override fun formatForDisplay(value: String): String = value
        override fun getDefaultValue(): String = ""
    }

    object Manufacturer : LampFieldConfig<String>(
        titleId = R.string.manufacturer,
        hintRes = R.string.manufacturer_example,
        errorRes = R.string.field_mandatory
    ) {
        override fun isValidate(value: String): Boolean = value.isNotBlank()
        override fun parseInput(input: String): String = input
        override fun formatForDisplay(value: String): String = value
        override fun getDefaultValue(): String = ""
    }

    object Model : LampFieldConfig<String>(
        titleId = R.string.model,
        hintRes = R.string.enter_model
    ) {
        override fun isValidate(value: String): Boolean = value.isNotBlank()
        override fun parseInput(input: String): String = input
        override fun formatForDisplay(value: String): String = value
        override fun getDefaultValue(): String = ""
    }

    object Base : LampFieldConfig<String>(
        titleId = R.string.base,
        hintRes = R.string.enter_model
    ) {
        override fun isValidate(value: String): Boolean = value.isNotBlank()
        override fun parseInput(input: String): String = input
        override fun formatForDisplay(value: String): String = value
        override fun getDefaultValue(): String = ""
    }

    object Power : LampFieldConfig<Int?>(
        titleId = R.string.power,
        hintRes = R.string.power_example,
        keyboardType = KeyboardType.Number
    ) {
        override fun isValidate(value: Int?): Boolean = true
        override fun parseInput(input: String): Int? = input.toIntOrNull()
        override fun formatForDisplay(value: Int?): String = value?.toString().orEmpty()
        override fun getDefaultValue(): Int? = null
    }

    object LuminousFlux : LampFieldConfig<Int?>(
        titleId = R.string.luminous_flux,
        hintRes = R.string.luminous_flux_example,
        keyboardType = KeyboardType.Number
    ) {
        override fun isValidate(value: Int?): Boolean = true
        override fun parseInput(input: String): Int? = input.toIntOrNull()
        override fun formatForDisplay(value: Int?): String = value?.toString().orEmpty()
        override fun getDefaultValue(): Int? = null
    }

    object Date : LampFieldConfig<Long?>(
        titleId = R.string.date_purchase,
        hintRes = R.string.date_mask
    ) {
        override fun isValidate(value: Long?): Boolean = true
        override fun parseInput(input: String): Long? = convertDateToMillis(input)
        override fun formatForDisplay(value: Long?): String = convertMillisToDate(value)
        override fun getDefaultValue(): Long? = null
    }

    object Warranty : LampFieldConfig<Int?>(
        titleId = R.string.warranty,
        hintRes = R.string.warranty_example,
        keyboardType = KeyboardType.Number
    ) {
        override fun isValidate(value: Int?): Boolean = true
        override fun parseInput(input: String): Int? = input.toIntOrNull()
        override fun formatForDisplay(value: Int?): String = value?.toString().orEmpty()
        override fun getDefaultValue(): Int? = null
    }

    object Notes : LampFieldConfig<String?>(
        titleId = R.string.notes,
        hintRes = R.string.additional_information,
        maxLines = 4
    ) {
        override fun isValidate(value: String?): Boolean = true
        override fun parseInput(input: String): String = input
        override fun formatForDisplay(value: String?): String = value.orEmpty()
        override fun getDefaultValue(): String = ""
    }

    object ColorTemperature : LampFieldConfig<Int?>(
        titleId = 0,
        hintRes = 0
    ) {
        override fun isValidate(value: Int?): Boolean = true
        override fun parseInput(input: String): Int? = input.toIntOrNull()
        override fun formatForDisplay(value: Int?): String = value?.toString().orEmpty()
        override fun getDefaultValue(): Int? = null
    }
}

data class LampFieldState<T>(
    val config: LampFieldConfig<T>,
    val value: T = config.getDefaultValue(),
    val isError: Boolean = false
) {
    private fun isValidate() = config.isValidate(value)
    private fun copyWithValue(newValue: T): LampFieldState<T> = copy(value = newValue)
    private fun copyWithError(isError: Boolean): LampFieldState<T> = copy(isError = isError)
    private fun copy(newValue: T, isError: Boolean): LampFieldState<T> = copy(value = newValue, isError = isError)

    val displayValue: String get() = config.formatForDisplay(value)

    fun updateFromInput(input: String): LampFieldState<T> {
        val parsedValue = config.parseInput(input)
        return copy(parsedValue, isValidate())
    }
}