package com.moataz.countrypicker.composbale

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.moataz.countrypicker.data.Country
import com.moataz.countrypicker.ui.theme.Gray
import com.moataz.countrypicker.ui.theme.White
import com.moataz.countrypicker.utils.countries

@Composable
fun PhoneNumberInputCard(
    modifier: Modifier = Modifier,
    phoneNumber: String,
    onPhoneNumberChange: (String) -> Unit,
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    onExpandRequest: () -> Unit,
    selectedCountry: Country,
    onCountryChange: (Country) -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, Gray),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = modifier.clickable { onExpandRequest() },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = selectedCountry.flag,
                    fontSize = 24.sp
                )
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = "Select country",
                    modifier = modifier.size(20.dp),
                    tint = Gray
                )
            }
            DropDownMenu(
                modifier = modifier,
                expanded = expanded,
                onDismissRequest = { onDismissRequest() },
                countries = countries,
                onCountrySelected = { country -> onCountryChange(country) }
            )
            Text(
                text = selectedCountry.dialCode,
                fontSize = 16.sp,
                color = Color.Black,
                fontWeight = FontWeight.Medium
            )
            TextField(
                value = phoneNumber,
                onValueChange = { newValue ->
                    onPhoneNumberChange(newValue)
                },
                placeholder = {
                    Text(
                        text = "7xxxxxxxx",
                        style = TextStyle(
                            fontSize = 16.sp,
                            color = Color.Gray
                        )
                    )
                },
                textStyle = TextStyle(
                    fontSize = 16.sp,
                    color = Color.Black
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                modifier = modifier.weight(1f),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )
        }
    }
}

@Composable
fun DropDownMenu(
    modifier: Modifier = Modifier,
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    countries: List<Country>,
    onCountrySelected: (Country) -> Unit
) {
    DropdownMenu(
        expanded = expanded,
        onDismissRequest = { onDismissRequest() }
    ) {
        countries.forEach { country ->
            DropdownMenuItem(
                text = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = country.flag,
                            fontSize = 20.sp
                        )
                        Spacer(modifier = modifier.width(8.dp))
                        Text(
                            text = country.name,
                            fontSize = 14.sp,
                            color = Color.Black
                        )
                        Spacer(modifier = modifier.width(8.dp))
                        Text(
                            text = country.dialCode,
                            fontSize = 14.sp,
                            color = Gray,
                            fontWeight = FontWeight.Medium
                        )
                    }
                },
                onClick = {
                    onCountrySelected(country)
                }
            )
        }
    }
}