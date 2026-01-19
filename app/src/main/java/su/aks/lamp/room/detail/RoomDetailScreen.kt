package su.aks.lamp.room.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.sharp.Add
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import su.aks.lamp.R
import su.aks.lamp.db.Lamp
import su.aks.lamp.db.Room
import su.aks.lamp.ui.components.AppBar

@Composable
fun RoomDetailScreen(
    onBack: () -> Unit,
    onAddLamp: () -> Unit,
    onViewLamp: (id: Int) -> Unit,
    roomId: Int,
    modifier: Modifier,
) {
    val viewModel: RoomDetailViewModel = hiltViewModel(creationCallback = { factory: RoomDetailViewModel.Factory ->
        factory.create(roomId)
    })
    val room by viewModel.room.collectAsStateWithLifecycle(null)
    val lamps = viewModel.lamps.collectAsLazyPagingItems()
    val isLoading = lamps.loadState.refresh is LoadState.Loading
    val isError = lamps.loadState.refresh is LoadState.Error
    val isEmpty = lamps.itemCount == 0 && lamps.loadState.refresh is LoadState.NotLoading

    if (room != null)
        RoomDetailContent(
            modifier = modifier,
            onBack = onBack,
            onAddLamp = onAddLamp,
            onViewLamp = onViewLamp,
            room = room!!,
            lamps = lamps,
            isLoading = isLoading,
            isError = isError,
            isEmpty = isEmpty,
        )
}

@Composable
internal fun RoomDetailContent(
    onBack: () -> Unit,
    onAddLamp: () -> Unit,
    onViewLamp: (id: Int) -> Unit,
    room: Room,
    lamps: LazyPagingItems<Lamp>,
    isLoading: Boolean,
    isError: Boolean,
    isEmpty: Boolean,
    modifier: Modifier,
) {
    Scaffold(
        modifier = modifier.navigationBarsPadding(),
        floatingActionButton = {
            FloatingActionButton(modifier = Modifier, onClick = onAddLamp) {
                Icon(
                    imageVector = Icons.Sharp.Add,
                    contentDescription = stringResource(R.string.add_lamp)
                )
            }
        },
        topBar = {
            AppBar(
                title = room.name,
                onBack = onBack
            )
        }
    ) { innerPadding ->
        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier
                    )
                }
            }

            isError -> {
                val error = lamps.loadState.refresh as? LoadState.Error
                Text(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp),
                    text = stringResource(R.string.error_message) + " " + error?.error?.message,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 20.sp
                )
            }

            isEmpty -> {
                RoomDetailEmptyItem(onAddLamp = onAddLamp, modifier = Modifier.fillMaxSize())
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.padding(innerPadding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    items(
                        count = lamps.itemCount,
                        key = lamps.itemKey { it.id }
                    ) { idx ->
                        lamps[idx]?.let {
                            LampItem(lamp = it, onViewLamp = onViewLamp)
                        }
                    }
                }
            }
        }
    }
}