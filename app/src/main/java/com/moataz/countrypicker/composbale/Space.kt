package com.moataz.countrypicker.composbale

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Space(
    height: Int,
    modifier: Modifier = Modifier,
) {
    Spacer(modifier = modifier.height(height.dp))
}