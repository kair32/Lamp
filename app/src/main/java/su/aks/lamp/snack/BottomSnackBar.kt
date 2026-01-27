package su.aks.lamp.snack

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import su.aks.lamp.ui.theme.Black
import su.aks.lamp.ui.theme.LightGray

@Composable
fun BottomSnackBar(
    state: BottomSnackBarState = rememberBottomSnackBarState()
) {
    val snackBarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.message) {
        if (state.message.isNotEmpty()) {
            snackBarHostState.showSnackbar(
                message = state.message,
                duration = SnackbarDuration.Short
            )
            state.onShowed()
        }
    }

    SnackbarHost(
        hostState = snackBarHostState,
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .wrapContentHeight(Alignment.Bottom)
    ) {
        Snackbar(
            content = {
                Row(
                    modifier = Modifier.padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = it.visuals.message,
                        style = TextStyle(
                            color = Black,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Normal,
                        )
                    )
                }
            },
            containerColor = LightGray,
            modifier = Modifier.padding(horizontal = 26.dp)
        )
    }
}

@Composable
fun rememberBottomSnackBarState(
): BottomSnackBarState {
    return rememberSaveable(saver = BottomSnackBarState.Saver) {
        BottomSnackBarState()
    }
}

class BottomSnackBarState(
    initMessage: String = ""
) {

    private var _message by mutableStateOf(initMessage)
    val message: String get() = _message

    fun showMessage(message: String) {
        _message = message
    }

    fun onShowed() {
        _message = ""
    }

    companion object {
        val Saver: Saver<BottomSnackBarState, *> = listSaver(
            save = { listOf(it.message) },
            restore = {
                BottomSnackBarState(
                    initMessage = it[0]
                )
            }
        )
    }
}