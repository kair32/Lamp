package su.aks.lamp.lamp.view.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import su.aks.lamp.R
import su.aks.lamp.ui.components.CardColumnItem
import su.aks.lamp.ui.components.getTextOrDefResource
import su.aks.lamp.ui.theme.Black

@Composable
internal fun BasicInfoSection(
    manufacturer: String?,
    model: String?
) {
    CardColumnItem(
        modifier = Modifier.padding(top = 20.dp)
    ) {
        Text(
            modifier = Modifier,
            text = stringResource(R.string.basic),
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Black
        )

        RowDetailInfo(
            modifier = Modifier.padding(top = 16.dp),
            title = stringResource(R.string.manufacturer),
            value = manufacturer.getTextOrDefResource()
        )

        RowDetailInfo(
            modifier = Modifier.padding(top = 16.dp),
            title = stringResource(R.string.model),
            value = model.getTextOrDefResource()
        )
    }
}