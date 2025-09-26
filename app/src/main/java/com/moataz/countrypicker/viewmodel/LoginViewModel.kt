package com.moataz.countrypicker.viewmodel

import androidx.lifecycle.ViewModel
import com.moataz.countrypicker.data.Country
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor() : ViewModel() {

    private val _loginUiState = MutableStateFlow(LoginUiState())
    val loginUiState = _loginUiState.asStateFlow()

    fun onPhoneNumberChanged(phoneNumber: String) {
        _loginUiState.update { loginState -> loginState.copy(phoneNumber = phoneNumber) }
    }

    fun onAgreementChecked(isChecked: Boolean) {
        _loginUiState.update { loginState -> loginState.copy(isAgreedOnTerms = isChecked) }
    }

    fun onCountryChanged(country: Country) {
        _loginUiState.update { loginState ->
            loginState.copy(
                selectedCountry = country,
                isExpanded = false
            )
        }
    }

    fun onExpandRequested() {
        _loginUiState.update { loginState -> loginState.copy(isExpanded = true) }
    }

    fun onDismissRequested() {
        _loginUiState.update { loginState -> loginState.copy(isExpanded = false) }
    }
}