package com.karunada.kala.ui.components.explore

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.karunada.kala.R

@Composable
fun ExploreTopBar(
    onMenuClick: () -> Unit = {},
    onSearchClick: () -> Unit = {}
) {

    val gold = Color(0xFFD4AF37)
    val background = Color(0xFF1C1A17)

    val playfair = FontFamily(
        Font(R.font.playfair_semibold, weight = FontWeight.SemiBold),
        Font(R.font.playfair_regular, weight = FontWeight.Normal)
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .background(background.copy(alpha = 0.4f))
            .blur(20.dp)
            .border(
                width = 0.5.dp,
                color = Color.White.copy(alpha = 0.05f),
                shape = RectangleShape
            )
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {

        // LEFT ICON
        IconButton(
            onClick = onMenuClick,
            modifier = Modifier.align(Alignment.CenterStart)
        ) {
            Icon(
                imageVector = Icons.Outlined.Menu,
                contentDescription = "Menu",
                tint = gold
            )
        }

        // CENTER TITLE
        Text(
            text = "KARUNADA KALA",
            color = gold,
            fontFamily = playfair,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 2.sp,
            fontSize = 20.sp,
            modifier = Modifier.align(Alignment.Center),
            textAlign = TextAlign.Center
        )

        // RIGHT ICON
        IconButton(
            onClick = onSearchClick,
            modifier = Modifier.align(Alignment.CenterEnd)
        ) {
            Icon(
                imageVector = Icons.Outlined.Search,
                contentDescription = "Search",
                tint = gold
            )
        }
    }
}
