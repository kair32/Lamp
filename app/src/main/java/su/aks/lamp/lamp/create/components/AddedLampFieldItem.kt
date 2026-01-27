package su.aks.lamp.lamp.create.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import su.aks.lamp.lamp.create.LampFieldConfig
import su.aks.lamp.ui.theme.ColorHint
import su.aks.lamp.ui.theme.LightGray
import su.aks.lamp.ui.theme.StrokeColor

@Composable
fun AddedLampFieldItem(
    value: String,
    config: LampFieldConfig,
    isError: Boolean = false,
    onValueChange: (String) -> Unit,
    trailingIcon: @Composable (() -> Unit)? = null,
) {
    Text(
        modifier = Modifier.padding(top = 16.dp),
        text = stringResource(config.titleId),
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal,
    )
    OutlinedTextField(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp),
        value = value,
        onValueChange = { onValueChange(it) },
        label = {
            Text(
                text = stringResource(
                    id = if (isError && config.errorRes != null)
                        config.errorRes
                    else config.hintRes
                )
            )
        },
        isError = isError,
        keyboardOptions = KeyboardOptions(keyboardType = config.keyboardType),
        singleLine = config.maxLines == 1,
        maxLines = config.maxLines,
        trailingIcon = trailingIcon,
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedLabelColor = ColorHint,
            unfocusedBorderColor = StrokeColor,
            disabledBorderColor = StrokeColor,
            focusedContainerColor = LightGray,
            unfocusedContainerColor = LightGray,
            disabledContainerColor = LightGray,
            errorContainerColor = LightGray,
        )
    )
}