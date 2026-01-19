package su.aks.lamp.room.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import su.aks.lamp.R
import su.aks.lamp.ui.components.LampIconButton
import su.aks.lamp.ui.theme.Gray

@Composable
fun RoomDetailEmptyItem(
    onAddLamp: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            modifier = Modifier.padding(top = 12.dp, bottom = 18.dp),
            text = stringResource(R.string.empty_so_far),
            fontWeight = FontWeight.SemiBold,
            fontSize = 20.sp
        )
        Text(
            modifier = Modifier,
            text = stringResource(R.string.empty_lamp_desc),
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            color = Gray
        )
        LampIconButton(
            modifier = Modifier
                .padding(top = 40.dp, start = 30.dp, end = 30.dp),
            onClick = onAddLamp,
            text = stringResource(R.string.add_lamp),
            painter = painterResource(R.drawable.ic_plus),
        )
    }
}