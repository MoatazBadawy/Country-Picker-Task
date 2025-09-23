package com.moataz.countrypicker.data

import androidx.annotation.Keep

@Keep
data class Country(
    val name: String,
    val flag: String,
    val dialCode: String
)
