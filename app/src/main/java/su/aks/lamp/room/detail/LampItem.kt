package su.aks.lamp.room.detail

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import su.aks.lamp.R
import su.aks.lamp.db.Lamp
import su.aks.lamp.ui.theme.Black
import su.aks.lamp.ui.theme.Gray
import su.aks.lamp.ui.theme.Green
import su.aks.lamp.ui.theme.Red
import su.aks.lamp.ui.theme.StrokeColor
import su.aks.lamp.utils.selectPallet

@Composable
fun LampItem(
    lamp: Lamp,
    onViewLamp: (id: Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(width = 1.dp, color = StrokeColor),
        onClick = { onViewLamp(lamp.id) },
        colors = CardDefaults.cardColors(
            containerColor = Transparent
        )
    ) {
        val (colorIcon, colorBackground) = remember {
            val icon = selectPallet(lamp.manufacturer + lamp.model)
            icon to icon.copy(alpha = 0.1f)
        }
        Row(
            modifier = Modifier.padding(all = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(shape = CircleShape)
                    .background(color = colorBackground),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_launcher_foreground),
                    contentDescription = null,
                    tint = colorIcon
                )
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.Center,
            ) {
                Text(
                    text = "${lamp.name} ${lamp.manufacturer} ${lamp.model}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Black
                )

                val details = sequenceOf(
                    lamp.power?.let { "${it}${stringResource(R.string.watts)}" },
                    lamp.colorTemperature?.let { "${it}К" },
                    lamp.luminousFlux?.let { "${it}${stringResource(R.string.lumens)}" }
                )
                    .filterNotNull()
                    .joinToString(" • ")

                Text(
                    modifier = Modifier.padding(top = 4.dp),
                    text = details,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Normal,
                    color = Gray
                )
                if (!lamp.notes.isNullOrEmpty())
                    Text(
                        text = lamp.notes,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal,
                        color = Gray
                    )
            }
            Box(
                modifier = Modifier
                    .size(size = 12.dp)
                    .clip(CircleShape)
                    .background(color = if (lamp.isBurnedOut) Red else Green)
            )
            Text(
                modifier = Modifier.padding(start = 8.dp),
                text = stringResource(if (lamp.isBurnedOut) R.string.burned else R.string.work),
                color = Gray,
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
            )
        }
    }
}