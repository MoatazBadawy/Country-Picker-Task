package com.moataz.countrypicker.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.moataz.countrypicker.composbale.AgreementCheckbox
import com.moataz.countrypicker.composbale.ContinueButton
import com.moataz.countrypicker.composbale.InfoText
import com.moataz.countrypicker.composbale.PhoneNumberInputCard
import com.moataz.countrypicker.composbale.Space
import com.moataz.countrypicker.composbale.Subtitle
import com.moataz.countrypicker.composbale.Title
import com.moataz.countrypicker.ui.theme.CountryPickerTheme
import com.moataz.countrypicker.ui.theme.White
import com.moataz.countrypicker.viewmodel.LoginViewModel

@Composable
fun LoginScreen(
    viewModel: LoginViewModel = hiltViewModel()
) {
    val loginState = viewModel.loginUiState.collectAsState()
    val phoneNumber = loginState.value.phoneNumber
    val isAgreed = loginState.value.isAgreedOnTerms
    val expanded = loginState.value.isExpanded

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 54.dp)
            .background(White),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Title(title = "One last step")
        Space(height = 18)
        Subtitle(
            mainText = "Please login or signup for a",
            enhancedText = "free",
            secondaryText = " account to continue",
        )
        Space(height = 30)
        PhoneNumberInputCard(
            phoneNumber = phoneNumber,
            onPhoneNumberChange = viewModel::onPhoneNumberChanged,
            expanded = expanded,
            onDismissRequest = viewModel::onDismissRequested,
            onExpandRequest = viewModel::onExpandRequested,
            selectedCountry = loginState.value.selectedCountry,
            onCountryChange = viewModel::onCountryChanged
        )
        Space(height = 12)
        InfoText("We will use this to verify your account")
        Space(height = 26)
        AgreementCheckbox(
            checked = isAgreed,
            onCheckedChange = viewModel::onAgreementChecked,
            text = "I agree and comply to the ",
            termes = "community guidelines"
        )
        Space(height = 26)
        ContinueButton(title = "Continue", isAgreed = isAgreed)
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    CountryPickerTheme {
        LoginScreen()
    }
}