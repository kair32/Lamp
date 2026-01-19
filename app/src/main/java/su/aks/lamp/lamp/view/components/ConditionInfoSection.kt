package su.aks.lamp.lamp.view.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import su.aks.lamp.R
import su.aks.lamp.ui.components.CardRowItem
import su.aks.lamp.ui.theme.Black
import su.aks.lamp.ui.theme.Gray
import su.aks.lamp.ui.theme.Green
import su.aks.lamp.ui.theme.Red

@Composable
internal fun ConditionInfoSection(
    isBurnedOut: Boolean,
    onBurnedOut: () -> Unit,
) {
    CardRowItem(
        modifier = Modifier.padding(vertical = 16.dp)
    ) {
        Text(
            modifier = Modifier.weight(1f),
            text = stringResource(R.string.condition),
            color = Black,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            modifier = Modifier.padding(start = 8.dp, end = 8.dp),
            text = stringResource(if (isBurnedOut) R.string.burned else R.string.work),
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal,
            color = Gray
        )
        Switch(
            checked = !isBurnedOut,
            onCheckedChange = { onBurnedOut() },
            colors = SwitchDefaults.colors(
                checkedTrackColor = Green,
                checkedBorderColor = Green,
                uncheckedThumbColor = Red,
                uncheckedTrackColor = Transparent,
                uncheckedBorderColor = Red,
            )
        )
    }
}