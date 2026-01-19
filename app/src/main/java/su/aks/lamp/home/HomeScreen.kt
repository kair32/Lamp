package su.aks.lamp.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.sharp.Add
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import su.aks.lamp.R
import su.aks.lamp.ui.components.AppBar
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import su.aks.lamp.db.Room
import su.aks.lamp.db.RoomWithCounterLamp

@Composable
fun HomeScreen(
    onAddRoom: () -> Unit,
    onViewRoom: (id: Int) -> Unit,
    modifier: Modifier
) {
    val viewModel: HomeViewModel = hiltViewModel()
    val rooms = viewModel.rooms.collectAsLazyPagingItems()
    val isLoading = rooms.loadState.refresh is LoadState.Loading
    val isError = rooms.loadState.refresh is LoadState.Error
    val isEmpty = rooms.itemCount == 0 && rooms.loadState.refresh is LoadState.NotLoading

    HomeContent(
        modifier = modifier,
        onAddRoom = onAddRoom,
        onViewRoom = onViewRoom,
        rooms = rooms,
        isLoading = isLoading,
        isError = isError,
        isEmpty = isEmpty
    )
}

@Composable
fun HomeContent(
    modifier: Modifier,
    onAddRoom: () -> Unit,
    onViewRoom: (id: Int) -> Unit,
    rooms: LazyPagingItems<RoomWithCounterLamp>,
    isLoading: Boolean,
    isError: Boolean,
    isEmpty: Boolean,
) {
    Scaffold(
        modifier = modifier.navigationBarsPadding(),
        floatingActionButton = {
            FloatingActionButton(modifier = Modifier, onClick = onAddRoom) {
                Icon(
                    imageVector = Icons.Sharp.Add,
                    contentDescription = stringResource(R.string.add_room)
                )
            }
        },
        topBar = {
            AppBar(
                title = stringResource(R.string.my_home),
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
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
                    val error = rooms.loadState.refresh as? LoadState.Error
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
                    HomeEmptyItem(Modifier.fillMaxSize(), onAddRoom)
                }

                else ->
                    LazyVerticalGrid(
                        modifier = Modifier,
                        columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        items(
                            count = rooms.itemCount,
                            key = rooms.itemKey { it.room.id }
                        ) { idx ->
                            rooms[idx]?.let {
                                RoomHomeItem(
                                    room = it.room,
                                    totalLamp = it.totalLamp,
                                    lampBurned = it.lampBurned,
                                    onViewRoom = onViewRoom,
                                )
                            }
                        }
                    }
            }
        }
    }
}