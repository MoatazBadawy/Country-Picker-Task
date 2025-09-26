package com.moataz.countrypicker.composbale

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.moataz.countrypicker.ui.theme.BlueRoyal
import com.moataz.countrypicker.ui.theme.White

@Composable
fun ContinueButton(
    modifier: Modifier = Modifier,
    title: String,
    isAgreed: Boolean,
    context: Context = LocalContext.current,
) {
    Button(
        onClick = {
            if (isAgreed) {
                Toast.makeText(
                    context,
                    "Loading....",
                    Toast.LENGTH_SHORT
                ).show()
            }
        },
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(28.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = BlueRoyal
        ),
        enabled = isAgreed
    ) {
        Text(
            text = title,
            fontSize = 17.sp,
            fontWeight = FontWeight.Medium,
            color = White
        )

        Spacer(modifier = modifier.weight(1f))

        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
            contentDescription = title,
            tint = White,
            modifier = modifier.size(26.dp)
        )
    }
}