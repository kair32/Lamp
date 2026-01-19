package su.aks.lamp.room.edit

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import su.aks.lamp.R
import su.aks.lamp.room.components.RoomIconItem
import su.aks.lamp.ui.components.AppBar
import su.aks.lamp.ui.components.collectWithLifecycle

@Composable
fun EditRoomScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val viewModel: EditRoomViewModel = hiltViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()
    viewModel.singleEvents.collectWithLifecycle {
        when (it) {
            is EditRoomSingleEvent.Successful -> onBack()
        }
    }

    EditRoomContent(
        modifier = modifier,
        state = state,
        onBack = onBack,
        onTextChange = viewModel::onTextChange,
        onSelectRoom = viewModel::onSelectRoom,
        onSave = viewModel::onSaveRoom
    )
}

@Composable
fun EditRoomContent(
    modifier: Modifier = Modifier,
    state: EditRoomState,
    onBack: () -> Unit,
    onTextChange: (String) -> Unit,
    onSelectRoom: (RoomType) -> Unit,
    onSave: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .navigationBarsPadding()
    ) {
        AppBar(
            title = stringResource(R.string.new_room),
            onBack = onBack,
            onAction = onSave,
            actionIcon = R.drawable.ic_save,
            actionDescription = stringResource(R.string.save),
            actionEnabled = state.isSaveEnabled
        )

        Text(
            modifier = Modifier.padding(top = 20.dp, start = 16.dp, end = 16.dp),
            text = stringResource(R.string.room_name),
            fontSize = 14.sp
        )

        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp, start = 16.dp, end = 16.dp),
            value = state.name,
            onValueChange = { onTextChange(it) },
            label = {
                Text(text = stringResource(R.string.example_room_name))
            },
            singleLine = true,
            maxLines = 1
        )

        Text(
            modifier = Modifier.padding(top = 20.dp, start = 16.dp, end = 16.dp),
            text = stringResource(R.string.select_icon),
            fontSize = 14.sp
        )

        LazyVerticalGrid(
            modifier = Modifier,
            columns = GridCells.Fixed(4),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(
                items = RoomType.entries.toList(),
                key = { it.name }) { room ->
                RoomIconItem(
                    select = state.selectRoom == room,
                    room = room
                ) {
                    onSelectRoom(room)
                }
            }
        }
    }
}