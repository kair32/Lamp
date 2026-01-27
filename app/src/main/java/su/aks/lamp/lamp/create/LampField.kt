package su.aks.lamp.lamp.create

import androidx.annotation.StringRes
import androidx.compose.ui.text.input.KeyboardType
import su.aks.lamp.R

enum class LampFieldConfig(
    @param:StringRes val titleId: Int,
    @param:StringRes val hintRes: Int,
    @param:StringRes val errorRes: Int? = null,
    val keyboardType: KeyboardType = KeyboardType.Text,
    val maxLines: Int = 1
) {
    Name(
        titleId = R.string.name,
        hintRes = R.string.name_example,
        errorRes = R.string.field_mandatory
    ),

    Manufacturer(
        titleId = R.string.manufacturer,
        hintRes = R.string.manufacturer_example,
        errorRes = R.string.field_mandatory
    ),
    Model(
        titleId = R.string.model,
        hintRes = R.string.enter_model,
        errorRes = R.string.field_mandatory
    ),
    Base(
        titleId = R.string.base,
        hintRes = R.string.enter_model,
        errorRes = R.string.field_mandatory
    ),
    Power(
        titleId = R.string.power,
        hintRes = R.string.power_example,
        keyboardType = KeyboardType.Number
    ),
    LuminousFlux(
        titleId = R.string.luminous_flux,
        hintRes = R.string.luminous_flux_example,
        keyboardType = KeyboardType.Number
    ),
    Date(
        titleId = R.string.date_purchase,
        hintRes = R.string.date_mask
    ),
    Warranty(
        titleId = R.string.warranty,
        hintRes = R.string.warranty_example,
        keyboardType = KeyboardType.Number
    ),
    Notes(
        titleId = R.string.notes,
        hintRes = R.string.additional_information,
        maxLines = 4
    )
}