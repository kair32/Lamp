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
import su.aks.lamp.lamp.create.LampFieldState
import su.aks.lamp.ui.theme.ColorHint
import su.aks.lamp.ui.theme.LightGray
import su.aks.lamp.ui.theme.StrokeColor

@Composable
fun AddedLampFieldItem(
    lampField: LampFieldState<*>,
    onValueChange: (LampFieldState<*>) -> Unit,
    trailingIcon: @Composable (() -> Unit)? = null,
) {
    Text(
        modifier = Modifier.padding(top = 16.dp),
        text = stringResource(lampField.config.titleId),
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal,
    )
    OutlinedTextField(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp),
        value = lampField.displayValue,
        onValueChange = { onValueChange(lampField.updateFromInput(it)) },
        label = {
            Text(
                text = stringResource(
                    id = if (lampField.isError && lampField.config.errorRes != null)
                        lampField.config.errorRes
                    else lampField.config.hintRes
                )
            )
        },
        isError = lampField.isError,
        keyboardOptions = KeyboardOptions(keyboardType = lampField.config.keyboardType),
        singleLine = lampField.config.maxLines == 1,
        maxLines = lampField.config.maxLines,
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