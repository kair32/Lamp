package su.aks.lamp.lamp.create

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import su.aks.lamp.R
import su.aks.lamp.lamp.create.components.AddedLampFieldItem
import su.aks.lamp.lamp.create.components.LampSlider
import su.aks.lamp.snack.LocalMessenger
import su.aks.lamp.ui.components.AppBar
import su.aks.lamp.ui.components.DatePickerModal
import su.aks.lamp.ui.components.LampButton
import su.aks.lamp.ui.components.LampOutlinedButton
import su.aks.lamp.ui.components.collectWithLifecycle
import su.aks.lamp.ui.components.convertDateToMillis

@Composable
fun AddedLampScreen(
    onBack: () -> Unit,
    roomId: Int,
    modifier: Modifier
) {
    val viewModel: AddedLampViewModel =
        hiltViewModel(creationCallback = { factory: AddedLampViewModel.Factory ->
            factory.create(roomId)
        })
    val messenger = LocalMessenger.current
    val state by viewModel.state.collectAsStateWithLifecycle()
    var showDatePicker by remember { mutableStateOf(false) }
    val notValidateText = stringResource(R.string.not_all_required_fields)
    val errorText = stringResource(R.string.error_message)

    viewModel.singleEvents.collectWithLifecycle {
        when (it) {
            is AddedLampSingleEvent.Successful -> onBack()
            is AddedLampSingleEvent.NotValidate -> messenger.publishInfo(notValidateText)
            is AddedLampSingleEvent.Error -> messenger.publishError(errorText + it.msg)
        }
    }

    if (showDatePicker) {
        DatePickerModal(
            onDateSelected = {
                viewModel.updateDate(it)
            },
            onDismiss = { showDatePicker = false })
    }
    Column(
        modifier = modifier.navigationBarsPadding(),
    ) {
        AppBar(
            title = stringResource(R.string.add_lamp),
            onBack = onBack
        )
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
        ) {
            Text(
                modifier = Modifier.padding(top = 16.dp),
                text = stringResource(R.string.basic),
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
            )
            AddedLampFieldItem(
                value = state.name,
                config = LampFieldConfig.Name,
                isError = state.isValidateName == StatusField.NOT_VALIDATE,
                onValueChange = { viewModel.updateName(it) },
            )

            AddedLampFieldItem(
                value = state.manufacturer,
                isError = state.isValidateManufacturer == StatusField.NOT_VALIDATE,
                config = LampFieldConfig.Manufacturer,
                onValueChange = { viewModel.updateManufacturer(it) },
            )

            AddedLampFieldItem(
                value = state.model,
                isError = state.isValidateModel == StatusField.NOT_VALIDATE,
                config = LampFieldConfig.Model,
                onValueChange = { viewModel.updateModel(it) },
            )

            Text(
                modifier = Modifier.padding(top = 24.dp),
                text = stringResource(R.string.specifications),
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
            )

            AddedLampFieldItem(
                value = state.base,
                isError = state.isValidateBase == StatusField.NOT_VALIDATE,
                config = LampFieldConfig.Base,
                onValueChange = { viewModel.updateBase(it) },
            )

            AddedLampFieldItem(
                value = state.power?.toString().orEmpty(),
                config = LampFieldConfig.Power,
                onValueChange = { viewModel.updatePower(it) },
            )

            AddedLampFieldItem(
                value = state.luminousFlux?.toString().orEmpty(),
                config = LampFieldConfig.LuminousFlux,
                onValueChange = { viewModel.updateLuminousFlux(it) },
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    modifier = Modifier,
                    text = stringResource(R.string.color_temperature),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                )

                Text(
                    modifier = Modifier,
                    text = if (state.colorTemperature != null && state.colorTemperature!! > 0) "${state.colorTemperature} K" else "",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                )
            }
            LampSlider(
                onValueChange = { viewModel.updateColorTemperature(it) }
            )

            Text(
                modifier = Modifier.padding(top = 24.dp),
                text = stringResource(R.string.additionally),
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
            )

            AddedLampFieldItem(
                value = state.getDisplayDate(),
                config = LampFieldConfig.Date,
                onValueChange = { viewModel.updateDate(convertDateToMillis(it)) },
                trailingIcon = {
                    IconButton(onClick = { showDatePicker = true }) {
                        Icon(
                            painter = painterResource(R.drawable.ic_date),
                            contentDescription = null
                        )
                    }
                })

            AddedLampFieldItem(
                value = state.warranty?.toString().orEmpty(),
                config = LampFieldConfig.Warranty,
                onValueChange = { viewModel.updateWarranty(it) },
            )

            AddedLampFieldItem(
                value = state.notes.orEmpty(),
                config = LampFieldConfig.Notes,
                onValueChange = { viewModel.updateNotes(it) },
            )

            LampButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                text = stringResource(R.string.save),
                onClick = viewModel::onSave,
            )

            LampOutlinedButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp, bottom = 16.dp),
                text = stringResource(R.string.cancel),
                onClick = onBack,
            )
        }

    }
}