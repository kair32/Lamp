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
import su.aks.lamp.ui.components.AppBar
import su.aks.lamp.ui.components.DatePickerModal
import su.aks.lamp.ui.components.LampButton
import su.aks.lamp.ui.components.LampOutlinedButton
import su.aks.lamp.ui.components.collectWithLifecycle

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
    val state by viewModel.state.collectAsStateWithLifecycle()
    var showDatePicker by remember { mutableStateOf(false) }

    viewModel.singleEvents.collectWithLifecycle {
        when (it) {
            is AddedLampSingleEvent.Successful -> onBack()
        }
    }

    if (showDatePicker) {
        DatePickerModal(
            onDateSelected = {
                viewModel.updateField(state.date.copy(value = it))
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
                lampField = state.name,
                onValueChange = { state -> viewModel.updateField(state) },
            )

            AddedLampFieldItem(
                lampField = state.manufacturer,
                onValueChange = { state -> viewModel.updateField(state) },
            )

            AddedLampFieldItem(
                lampField = state.model,
                onValueChange = { state -> viewModel.updateField(state) },
            )

            Text(
                modifier = Modifier.padding(top = 24.dp),
                text = stringResource(R.string.specifications),
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
            )

            AddedLampFieldItem(
                lampField = state.base,
                onValueChange = { state -> viewModel.updateField(state) },
            )

            AddedLampFieldItem(
                lampField = state.power,
                onValueChange = { state -> viewModel.updateField(state) },
            )

            AddedLampFieldItem(
                lampField = state.luminousFlux,
                onValueChange = { state -> viewModel.updateField(state) },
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
                    text = if (state.colorTemperature.value != null && state.colorTemperature.value!! > 0) "${state.colorTemperature.value} K" else "",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                )
            }
            LampSlider(
                onValueChange = {
                    viewModel.updateField(
                        state.colorTemperature.copy(value = it)
                    )
                }
            )

            Text(
                modifier = Modifier.padding(top = 24.dp),
                text = stringResource(R.string.additionally),
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
            )

            AddedLampFieldItem(
                lampField = state.date,
                onValueChange = { state -> viewModel.updateField(state) },
                trailingIcon = {
                    IconButton(onClick = { showDatePicker = true }) {
                        Icon(
                            painter = painterResource(R.drawable.ic_date),
                            contentDescription = null
                        )
                    }
                })

            AddedLampFieldItem(
                lampField = state.warranty,
                onValueChange = { state -> viewModel.updateField(state) },
            )

            AddedLampFieldItem(
                lampField = state.notes,
                onValueChange = { state -> viewModel.updateField(state) },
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