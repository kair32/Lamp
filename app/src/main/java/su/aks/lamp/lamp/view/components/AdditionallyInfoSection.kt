package su.aks.lamp.lamp.view.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import su.aks.lamp.R
import su.aks.lamp.ui.components.CardColumnItem
import su.aks.lamp.ui.components.addMonthsAndFormat
import su.aks.lamp.ui.components.convertMillisToDate
import su.aks.lamp.ui.components.getTextOrDefResource
import su.aks.lamp.ui.theme.Black
import su.aks.lamp.ui.theme.Gray
import su.aks.lamp.ui.theme.StrokeColor

@Composable
internal fun AdditionallyInfoSection(
    roomName: String,
    payDate: Long?,
    warranty: Int?,
    notes: String?,
) {
    val warrantyDate by remember(payDate, warranty) {
        derivedStateOf {
            if (warranty == 0 || warranty == null) return@derivedStateOf null
            payDate?.let {
                addMonthsAndFormat(it, warranty)
            }
        }
    }
    CardColumnItem(
        modifier = Modifier.padding(
            vertical = 16.dp
        )
    ) {
        Text(
            modifier = Modifier,
            text = stringResource(R.string.additionally),
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Black
        )

        RowDetailInfo(
            modifier = Modifier.padding(top = 16.dp),
            title = stringResource(R.string.location),
            value = roomName,
            painter = painterResource(R.drawable.ic_location)
        )

        RowDetailInfo(
            modifier = Modifier.padding(top = 12.dp),
            title = stringResource(R.string.date_purchase),
            value = convertMillisToDate(payDate).getTextOrDefResource(),
            painter = painterResource(R.drawable.ic_date_fill)
        )

        RowDetailInfo(
            modifier = Modifier.padding(top = 12.dp),
            title = stringResource(R.string.warranty),
            value = warrantyDate.getTextOrDefResource(),
            painter = painterResource(R.drawable.ic_warranty)
        )

        RowDetailInfo(
            modifier = Modifier.padding(top = 12.dp),
            title = stringResource(R.string.notes),
            value = if (notes.isNullOrEmpty()) stringResource(R.string.not_available) else "",
            painter = painterResource(R.drawable.ic_notes)
        )
        if (!notes.isNullOrEmpty())
            Text(
                modifier = Modifier
                    .padding(top = 8.dp)
                    .fillMaxWidth()
                    .background(StrokeColor, RoundedCornerShape(8.dp))
                    .padding(all = 12.dp),
                color = Gray,
                text = notes
            )
    }
}