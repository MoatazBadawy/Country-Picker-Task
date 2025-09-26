package com.moataz.countrypicker.viewmodel

import androidx.annotation.Keep
import com.moataz.countrypicker.data.Country

@Keep
data class LoginUiState(
    val phoneNumber: String = "",
    val isAgreedOnTerms: Boolean = true,
    val isExpanded: Boolean = false,
    val selectedCountry: Country = Country(),
)