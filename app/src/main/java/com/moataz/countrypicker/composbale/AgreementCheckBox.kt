package com.moataz.countrypicker.composbale

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import com.moataz.countrypicker.ui.theme.BlueRoyal
import com.moataz.countrypicker.ui.theme.BlueSky

@Composable
fun AgreementCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    text: String,
    termes: String,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = BlueRoyal,
                uncheckedColor = Color.Gray
            )
        )

        Row {
            Text(
                text = text,
                fontSize = 12.sp,
                color = Color.Black
            )
            Text(
                text = termes,
                fontSize = 12.sp,
                color = BlueSky
            )
        }
    }
}