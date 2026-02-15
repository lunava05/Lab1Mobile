package com.example.lab1mobile.ui

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.lab1mobile.R

@Preview
@Composable
fun BusinessCard() {
    val configuration = LocalConfiguration.current

    if (configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) {
        Row(
            modifier = Modifier
                .fillMaxSize().
                background(colorResource(id = R.color.background)),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            ProfileSection()
            ContactSection()
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(colorResource(id = R.color.background))
                .padding(dimensionResource(id = R.dimen.padding_large)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.weight(1f))

            ProfileSection()

            Spacer(modifier = Modifier.weight(1f))

            ContactSection()
        }
    }
}

@Composable
fun ProfileSection() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = painterResource(id = R.drawable.my_photo),
            contentDescription = null,
            modifier = Modifier.size(dimensionResource(id = R.dimen.avatar_size))
        )
        Text(
            text = stringResource(id = R.string.name),
            fontSize = dimensionResource(id = R.dimen.text_large).value.sp,
            color = colorResource(id = R.color.primary_text),
            modifier = Modifier.padding(dimensionResource(id = R.dimen.padding_small))
        )
        Text(
            text = stringResource(id = R.string.group),
            fontSize = dimensionResource(id = R.dimen.text_medium).value.sp,
            color = colorResource(id = R.color.secondary_text)
        )
    }
}

@Composable
fun ContactRow(icon: ImageVector, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(dimensionResource(id = R.dimen.padding_small))
    ) {
        Icon(icon, contentDescription = null,
            tint = colorResource(id = R.color.primary_text))
        Spacer(modifier = Modifier.width(dimensionResource(R.dimen.spacing_small)))
        Text(text = text)
    }
}

@Composable
fun ContactSection() {
    Column {
        ContactRow(Icons.Default.Email, text = stringResource(id = R.string.email))

        ContactRow(
            icon = Icons.Default.Phone,
            text = stringResource(id = R.string.phone)
        )

    }
}