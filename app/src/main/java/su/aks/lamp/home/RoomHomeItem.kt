package su.aks.lamp.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import su.aks.lamp.R
import su.aks.lamp.db.Room
import su.aks.lamp.utils.selectPallet

@Composable
fun RoomHomeItem(
    room: Room,
    totalLamp: Int,
    lampBurned: Int,
    onViewRoom: (id: Int) -> Unit
) {
    val (colorIcon, colorBackground) = remember {
        val icon = selectPallet(room.roomType.name)
        icon to icon.copy(alpha = 0.1f)
    }
    Card(
        modifier = Modifier,
        shape = RoundedCornerShape(16.dp),
        onClick = { onViewRoom(room.id) }
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(shape = CircleShape)
                    .background(color = colorBackground),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(room.roomType.icon),
                    contentDescription = stringResource(room.roomType.title),
                    tint = colorIcon
                )
            }

            Text(
                modifier = Modifier.padding(top = 12.dp),
                text = stringResource(room.roomType.title),
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
            )

            Text(
                modifier = Modifier.padding(top = 4.dp),
                text = pluralStringResource(R.plurals.lamp, totalLamp, totalLamp),
                fontSize = 14.sp,
            )

            if (lampBurned > 0)
                Text(
                    text = pluralStringResource(R.plurals.burned, lampBurned, lampBurned),
                    fontSize = 14.sp,
                )
        }
    }
}