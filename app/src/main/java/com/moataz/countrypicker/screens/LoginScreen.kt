package com.moataz.countrypicker.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.moataz.countrypicker.composbale.AgreementCheckbox
import com.moataz.countrypicker.composbale.ContinueButton
import com.moataz.countrypicker.composbale.InfoText
import com.moataz.countrypicker.composbale.PhoneNumberInputCard
import com.moataz.countrypicker.composbale.Space
import com.moataz.countrypicker.composbale.Subtitle
import com.moataz.countrypicker.composbale.Title
import com.moataz.countrypicker.data.Country
import com.moataz.countrypicker.ui.theme.CountryPickerTheme
import com.moataz.countrypicker.ui.theme.White

@Composable
fun LoginScreen() {

    var phoneNumber by remember { mutableStateOf("7xxxxxxxx") }
    var isAgreed by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 54.dp)
            .background(White),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Title("One last step")
        Space(18)
        Subtitle(
            mainText = "Please login or signup for a",
            enhacedText = "free",
            secondaryText = " account to continue",
        )
        Space(30)
        PhoneNumberInputCard(
            phoneNumber = phoneNumber,
            onPhoneNumberChange = { number -> phoneNumber = number },
            selectedCountry = Country("United Kingdom", "🇬🇧", "+44")
        )
        Space(12)
        InfoText("We will use this to verify your account")
        Space(26)
        AgreementCheckbox(
            checked = isAgreed,
            onCheckedChange = { checked -> isAgreed = checked },
            text = "I agree and comply to the ",
            termes = "community guidelines"
        )
        Space(26)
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