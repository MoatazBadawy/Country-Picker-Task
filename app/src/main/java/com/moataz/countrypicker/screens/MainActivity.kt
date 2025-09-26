package com.moataz.countrypicker.screens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.moataz.countrypicker.ui.theme.White
import com.moataz.countrypicker.ui.theme.CountryPickerTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CountryPickerTheme {
                Surface(
                    modifier = Modifier.Companion.fillMaxSize(),
                    color = White
                ) {
                    LoginScreen()
                }
            }
        }
    }
}