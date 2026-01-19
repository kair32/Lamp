package su.aks.lamp.lamp.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import su.aks.lamp.db.Lamp
import su.aks.lamp.db.Room
import su.aks.lamp.lamp.view.components.AdditionallyInfoSection
import su.aks.lamp.lamp.view.components.BasicInfoSection
import su.aks.lamp.lamp.view.components.ConditionInfoSection
import su.aks.lamp.lamp.view.components.SpecificationsInfoSection
import su.aks.lamp.ui.components.AppBar
import su.aks.lamp.ui.components.DeleteButton
import su.aks.lamp.ui.components.collectWithLifecycle

@Composable
fun DetailLampScreen(
    onBack: () -> Unit,
    lampId: Int,
    modifier: Modifier,
) {
    val viewModel: DetailLampViewModel =
        hiltViewModel(creationCallback = { factory: DetailLampViewModel.Factory ->
            factory.create(lampId)
        })
    viewModel.singleEvents.collectWithLifecycle {
        when (it) {
            DetailLampSingleEvent.SuccessfulDelete -> onBack()
        }
    }
    val room by viewModel.getRoom().collectAsStateWithLifecycle(null)
    val lamp by viewModel.lamp.collectAsStateWithLifecycle(null)
    if (lamp != null && room != null)
        DetailLampContent(
            onBack = onBack,
            lamp = lamp!!,
            room = room!!,
            onBurnedOut = viewModel::onBurnedOut,
            onDelete = viewModel::onDeleteLamp,
            modifier = modifier
        )

}

@Composable
internal fun DetailLampContent(
    onBack: () -> Unit,
    lamp: Lamp,
    room: Room,
    onBurnedOut: (lampId: Int, isBurnedOut: Boolean) -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier,
) {
    Column(
        modifier = modifier
            .navigationBarsPadding()
    ) {
        AppBar(
            title = lamp.name,
            onBack = onBack
        )
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
        ) {

            BasicInfoSection(
                manufacturer = lamp.manufacturer,
                model = lamp.model
            )

            ConditionInfoSection(
                isBurnedOut = lamp.isBurnedOut,
                onBurnedOut = { onBurnedOut(lamp.id, !lamp.isBurnedOut) }
            )

            SpecificationsInfoSection(
                base = lamp.base,
                power = lamp.power,
                luminousFlux = lamp.luminousFlux,
                colorTemperature = lamp.colorTemperature,
                cri = lamp.cri,
            )

            AdditionallyInfoSection(
                roomName = room.name,
                payDate = lamp.payDate,
                warranty = lamp.warranty,
                notes = lamp.notes,
            )

            DeleteButton(
                onClick = onDelete,
                modifier = Modifier.padding(top = 12.dp, bottom = 32.dp)
            )
        }
    }
}