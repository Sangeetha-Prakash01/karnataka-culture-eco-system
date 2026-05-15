package com.karunada.kala.ui.components.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.karunada.kala.ui.theme.*

@Composable
fun HomeTopBar() {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(BackgroundDark)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Icon(Icons.Default.Menu, contentDescription = null, tint = GoldPrimary)

        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Text(
                text = "KARUNADA KALA",
                color = GoldPrimary,
                fontFamily = Playfair,
                fontSize = 18.sp,
                letterSpacing = 2.sp
            )

            Text(
                text = "DISCOVER KARNATAKA'S CULTURE",
                color = TextSecondary,
                fontSize = 10.sp,
                letterSpacing = 2.sp
            )
        }

        Icon(Icons.Default.Search, contentDescription = null, tint = GoldPrimary)
    }
}

