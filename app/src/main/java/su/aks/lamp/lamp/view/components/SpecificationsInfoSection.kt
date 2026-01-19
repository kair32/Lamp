package su.aks.lamp.lamp.view.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import su.aks.lamp.R
import su.aks.lamp.ui.components.CardColumnItem
import su.aks.lamp.ui.components.getTextOrDefResource
import su.aks.lamp.ui.theme.Black

@Composable
internal fun SpecificationsInfoSection(
    base: String?,
    power: Int?,
    luminousFlux: Int?,
    colorTemperature: Int?,
    cri: Int?,
) {
    CardColumnItem(
        modifier = Modifier.padding(vertical = 16.dp)
    ) {
        Text(
            modifier = Modifier,
            text = stringResource(R.string.specifications),
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Black
        )
        RowDetailInfo(
            modifier = Modifier.padding(top = 16.dp),
            title = stringResource(R.string.base),
            value = base.getTextOrDefResource(),
            painter = painterResource(R.drawable.ic_base)
        )

        RowDetailInfo(
            modifier = Modifier.padding(top = 12.dp),
            title = stringResource(R.string.power),
            value = power?.toString().getTextOrDefResource(),
            painter = painterResource(R.drawable.ic_power)
        )

        RowDetailInfo(
            modifier = Modifier.padding(top = 12.dp),
            title = stringResource(R.string.luminous_flux),
            value = luminousFlux?.toString().getTextOrDefResource(),
            painter = painterResource(R.drawable.ic_luminous_flux)
        )

        RowDetailInfo(
            modifier = Modifier.padding(top = 12.dp),
            title = stringResource(R.string.color_temperature),
            value = colorTemperature?.toString().getTextOrDefResource(),
            painter = painterResource(R.drawable.ic_color_temperature)
        )

        RowDetailInfo(
            modifier = Modifier.padding(top = 12.dp),
            title = stringResource(R.string.index_CRI),
            value = cri?.toString().getTextOrDefResource(),
            painter = painterResource(R.drawable.ic_eye)
        )
    }
}