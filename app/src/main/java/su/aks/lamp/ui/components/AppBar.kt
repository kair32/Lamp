package su.aks.lamp.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import su.aks.lamp.R
import su.aks.lamp.ui.theme.Black
import su.aks.lamp.ui.theme.Lavender

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBar(
    title: String,
    onBack: (() -> Unit)? = null,
    onAction: (() -> Unit)? = null,
    actionIcon: Int? = null,
    actionDescription: String? = null,
    actionEnabled: Boolean = false,
) {
    TopAppBar(
        modifier = Modifier,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Lavender,
            titleContentColor = Black,
            actionIconContentColor = Black,
            navigationIconContentColor = Black
        ),
        title = {
            Text(
                text = title,
            )
        },
        navigationIcon = {
            if (onBack != null)
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.back)
                    )
                }
        },
        actions = {
            if (onAction != null)
                IconButton(onClick = onAction, enabled = actionEnabled) {
                    Icon(
                        painter = painterResource(actionIcon!!),
                        contentDescription = actionDescription
                    )
                }
        }
    )
}