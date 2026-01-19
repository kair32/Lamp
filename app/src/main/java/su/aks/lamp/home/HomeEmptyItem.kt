package su.aks.lamp.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import su.aks.lamp.R
import su.aks.lamp.ui.components.LampIconButton
import su.aks.lamp.ui.theme.Gray

@Preview
@Composable
fun HomeEmptyItem(
    modifier: Modifier = Modifier,
    onAddRoom: () -> Unit = {}
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.ic_home_lamp),
            contentDescription = null
        )
        Text(
            modifier = Modifier.padding(top = 12.dp, bottom = 18.dp),
            text = stringResource(R.string.empty_so_far),
            fontWeight = FontWeight.SemiBold,
            fontSize = 20.sp
        )
        Text(
            modifier = Modifier,
            text = stringResource(R.string.empty_so_far_desc),
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            color = Gray
        )
        LampIconButton(
            modifier = Modifier
                .padding(top = 40.dp, start = 30.dp, end = 30.dp),
            onClick = onAddRoom,
            text = stringResource(R.string.add_room),
            painter = painterResource(R.drawable.ic_plus),
        )
    }
}