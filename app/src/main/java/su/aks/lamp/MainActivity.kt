package su.aks.lamp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import dagger.hilt.android.AndroidEntryPoint
import su.aks.lamp.home.HomeScreen
import su.aks.lamp.lamp.create.AddedLampScreen
import su.aks.lamp.lamp.view.DetailLampScreen
import su.aks.lamp.navigation.AddedLamp
import su.aks.lamp.navigation.DetailLamp
import su.aks.lamp.navigation.EditRoom
import su.aks.lamp.navigation.Home
import su.aks.lamp.navigation.ViewRoom
import su.aks.lamp.room.edit.EditRoomScreen
import su.aks.lamp.room.detail.RoomDetailScreen
import su.aks.lamp.snack.BottomSnackBar
import su.aks.lamp.snack.BottomSnackBarState
import su.aks.lamp.snack.LocalMessenger
import su.aks.lamp.snack.SnackMessenger
import su.aks.lamp.snack.rememberBottomSnackBarState
import su.aks.lamp.ui.theme.LampTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()//Изза тебя проблема с апп баром
        setContent {
            val backStack = remember { mutableStateListOf<NavKey>(Home) }
            val bottomSnackBarState: BottomSnackBarState = rememberBottomSnackBarState()

            LampTheme {
                CompositionLocalProvider(
                    LocalMessenger provides SnackMessenger(
                        publish = bottomSnackBarState::showMessage
                    )
                ) {
                    NavDisplay(
                        modifier = Modifier.fillMaxSize(),
                        backStack = backStack,
                        onBack = { backStack.removeLastOrNull() },
                        entryProvider = entryProvider {
                            entry<Home> {
                                HomeScreen(
                                    modifier = Modifier,
                                    onAddRoom = { backStack.add(EditRoom) },
                                    onViewRoom = { backStack.add(ViewRoom(idRoom = it)) }
                                )
                            }
                            entry<EditRoom> {
                                EditRoomScreen(
                                    modifier = Modifier,
                                    onBack = { backStack.removeLastOrNull() }
                                )
                            }
                            entry<ViewRoom> {
                                RoomDetailScreen(
                                    modifier = Modifier,
                                    onBack = { backStack.removeLastOrNull() },
                                    onAddLamp = { backStack.add(AddedLamp(it.idRoom)) },
                                    onViewLamp = { lampId -> backStack.add(DetailLamp(lampId)) },
                                    roomId = it.idRoom
                                )
                            }
                            entry<AddedLamp> {
                                AddedLampScreen(
                                    modifier = Modifier,
                                    onBack = { backStack.removeLastOrNull() },
                                    roomId = it.idRoom
                                )
                            }
                            entry<DetailLamp> {
                                DetailLampScreen(
                                    modifier = Modifier,
                                    onBack = { backStack.removeLastOrNull() },
                                    lampId = it.lampId
                                )
                            }
                        }
                    )
                    BottomSnackBar(state = bottomSnackBarState)
                }
            }
        }
    }
}