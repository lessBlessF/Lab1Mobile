package com.example.businesscard

import androidx.compose.ui.platform.LocalConfiguration
import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.ui.graphics.vector.ImageVector

@Composable
fun BusinessCard() {

    val configuration = LocalConfiguration.current
    val isTablet = configuration.smallestScreenWidthDp >= 600
    val isLandscape =
        configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    val nameSize = if (isTablet) 50.sp else 36.sp
    val titleSize = if (isTablet) 22.sp else 16.sp
    val contactSize = if (isTablet) 18.sp else 14.sp
    val logoSize = if (isTablet) 160.dp else 100.dp

    if (isLandscape) {

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            LogoSection(nameSize, titleSize, logoSize)
            ContactSection(contactSize)
        }

    } else {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(Modifier.weight(1f))
            LogoSection(nameSize, titleSize, logoSize)
            Spacer(Modifier.weight(1f))
            ContactSection(contactSize)
        }
    }
}


@Composable
fun LogoSection(nameSize: TextUnit, titleSize: TextUnit, logoSize: Dp) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Image(
            painter = painterResource(R.drawable.android_logo),
            contentDescription = stringResource(R.string.logo_desc),
            modifier = Modifier.size(logoSize)
        )

        Spacer(Modifier.height(dimensionResource(R.dimen.spacing_medium)))

        Text(
            stringResource(R.string.full_name),
            fontSize = nameSize,
            color = colorResource(R.color.text_primary)
        )

        Text(
            stringResource(R.string.title),
            fontSize = titleSize,
            color = colorResource(R.color.android_green),
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun ContactSection(textSize: TextUnit) {
    Column(
        modifier = Modifier.padding(bottom = dimensionResource(R.dimen.spacing_large))
    ) {
        ContactRow(Icons.Default.Call, R.string.phone, textSize)
        ContactRow(Icons.Default.Share, R.string.username, textSize)
        ContactRow(Icons.Default.Email, R.string.email, textSize)
    }
}

@Composable
fun ContactRow(icon: ImageVector, textRes: Int, textSize: TextUnit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(dimensionResource(R.dimen.spacing_small))
    ) {
        Icon(icon, null, tint = colorResource(R.color.android_green))
        Spacer(Modifier.width(dimensionResource(R.dimen.spacing_medium)))
        Text(
            stringResource(textRes),
            fontSize = textSize,
            color = colorResource(R.color.text_primary)
        )
    }
}
