package su.aks.lamp.lamp.create.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import su.aks.lamp.ui.theme.Indigo

@Composable
fun LampSlider(
    onValueChange: (Int) -> Unit,
) {
    var sliderValue by remember { mutableFloatStateOf(0f) }
    Slider(
        modifier = Modifier
            .fillMaxWidth()
            .drawBehind {
                drawGradientTrack(
                    trackHeight = 8.dp,
                    gradient = Brush.horizontalGradient(
                        listOf(
                            Color(0xFFFE2E01),
                            Color(0xFFFFFD0A),
                            Color(0xFFFFFFFF),
                            Color(0xFFA4ECFD),
                            Color(0xFF63A8DC),
                        )
                    )
                )
            },
        value = sliderValue,
        valueRange = 1000f..10000f,
        steps = 89,
        onValueChange = {
            sliderValue = it
            onValueChange(it.toInt())
        },
        colors = SliderDefaults.colors(
            thumbColor = Indigo,
            activeTrackColor = Transparent,
            inactiveTrackColor = Transparent,
            activeTickColor = Transparent,
            inactiveTickColor = Transparent,
            disabledActiveTrackColor = Transparent,
            disabledActiveTickColor = Transparent,
        )
    )
}

private fun DrawScope.drawGradientTrack(
    trackHeight: Dp,
    gradient: Brush
) {
    val trackHeightPx = trackHeight.toPx()
    val width = size.width

    drawRoundRect(
        brush = gradient,
        topLeft = Offset(0f, center.y - trackHeightPx / 2),
        size = Size(width, trackHeightPx),
        cornerRadius = CornerRadius(trackHeightPx / 2)
    )
}