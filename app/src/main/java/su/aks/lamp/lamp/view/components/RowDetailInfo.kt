package su.aks.lamp.lamp.view.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import su.aks.lamp.ui.theme.Black
import su.aks.lamp.ui.theme.Gray

@Composable
internal fun RowDetailInfo(
    title: String,
    value: String,
    modifier: Modifier = Modifier,
    painter: Painter? = null
) {
    Row(
        modifier = modifier
    ) {

        if (painter != null)
            Icon(
                modifier = Modifier.padding(end = 4.dp),
                painter = painter,
                contentDescription = null,
                tint = Color.Unspecified
            )
        Text(
            modifier = Modifier.weight(1f),
            text = title,
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal,
            color = Gray,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            modifier = Modifier.padding(start = 12.dp),
            text = value,
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal,
            color = Black
        )
    }
}