package com.moataz.countrypicker.composbale

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.moataz.countrypicker.ui.theme.Black

@Composable
fun Subtitle(
    mainText: String,
    enhancedText: String,
    secondaryText: String
) {
    Text(
        text = mainText,
        fontSize = 16.sp,
        textAlign = TextAlign.Center,
        color = Black
    )
    Row {
        Text(
            text = enhancedText,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Black
        )
        Text(
            text = secondaryText,
            fontSize = 16.sp,
            color = Black
        )
    }
}