package su.aks.lamp.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import su.aks.lamp.R
import su.aks.lamp.ui.theme.Black
import su.aks.lamp.ui.theme.Indigo
import su.aks.lamp.ui.theme.LightGray
import su.aks.lamp.ui.theme.Red
import su.aks.lamp.ui.theme.StrokeColor
import su.aks.lamp.ui.theme.White

@Composable
fun LampIconButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    text: String,
    painter: Painter
) {
    Button(
        modifier = modifier
            .height(52.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = Indigo,
            contentColor = White,
        )
    ) {
        Icon(
            painter = painter,
            contentDescription = null
        )
        Text(
            modifier = Modifier.padding(start = 8.dp),
            text = text
        )
    }
}

@Composable
fun LampButton(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onClick: () -> Unit,
    text: String,
) {
    Button(
        modifier = modifier
            .height(52.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        onClick = onClick,
        enabled = enabled,
        colors = ButtonDefaults.buttonColors(
            containerColor = Indigo,
            contentColor = White,
        )
    ) {
        Text(
            text = text
        )
    }
}

@Composable
fun LampOutlinedButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    text: String,
    enabled: Boolean = true,
) {
    OutlinedButton(
        modifier = modifier
            .height(52.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        onClick = onClick,
        enabled = enabled,
        border = BorderStroke(width = 1.dp, color = StrokeColor),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = LightGray,
            contentColor = Black,
        )
    ) {
        Text(
            text = text
        )
    }
}

@Composable
fun DeleteButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        modifier = modifier
            .height(52.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        onClick = onClick,
        border = BorderStroke(width = 1.dp, color = Red),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = Transparent,
            contentColor = Red,
        )
    ) {
        Icon(painter = painterResource(R.drawable.ic_trash), contentDescription = null)
        Text(
            modifier = Modifier.padding(start = 8.dp),
            text = stringResource(R.string.delete)
        )
    }
}