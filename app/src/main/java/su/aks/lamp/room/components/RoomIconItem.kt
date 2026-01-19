package su.aks.lamp.room.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import su.aks.lamp.room.edit.RoomType
import su.aks.lamp.ui.theme.Gray
import su.aks.lamp.ui.theme.LightGray
import su.aks.lamp.utils.selectPallet

@Composable
fun RoomIconItem(
    select: Boolean = false,
    room: RoomType,
    onClick: () -> Unit
) {
    val colorIcon by animateColorAsState(
        targetValue = if (select) selectPallet(room.name) else Black,
        animationSpec = tween(durationMillis = 300)
    )

    val colorBackground by animateColorAsState(
        targetValue = if (select) colorIcon.copy(alpha = 0.1f) else LightGray,
        animationSpec = tween(durationMillis = 0)
    )

    val scale by animateFloatAsState(
        targetValue = if (select) 1.05f else 1f,
        animationSpec = spring(dampingRatio = 0.6f, stiffness = 300f)
    )

    Column(
        modifier = Modifier
            .clip(shape = RoundedCornerShape(16.dp))
            .background(color = colorBackground)
            .clickable(
                onClick = onClick,
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            )
            .padding(horizontal = 12.dp, vertical = 18.dp)
            .graphicsLayer { scaleX = scale; scaleY = scale },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = painterResource(room.icon),
            contentDescription = stringResource(room.title),
            tint = colorIcon
        )
        Text(
            modifier = Modifier.padding(top = 4.dp),
            text = stringResource(room.title),
            fontSize = 12.sp,
            color = if (select) colorIcon else Gray,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Preview
@Composable
private fun RoomIconItemPreview() {
    RoomIconItem(
        select = true,
        room = RoomType.SHOWER_ROOM
    ) {}
}