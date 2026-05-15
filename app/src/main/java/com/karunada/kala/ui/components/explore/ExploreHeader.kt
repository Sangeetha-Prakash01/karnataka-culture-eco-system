package com.karunada.kala.ui.components.explore

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material3.Text
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.karunada.kala.R
import com.karunada.kala.ui.theme.TextSecondary

@Composable
fun ExploreHeader() {

    val gold = Color(0xFFD4AF37)
    val secondaryText = TextSecondary

    val playfair = FontFamily(
        Font(R.font.playfair_semibold, weight = FontWeight.SemiBold),
        Font(R.font.playfair_regular, weight = FontWeight.Normal)
    )

    val montserrat = FontFamily(
        Font(R.font.montserrat_regular, weight = FontWeight.Normal),
        Font(R.font.montserrat_medium, weight = FontWeight.Medium)
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp) // px-container-margin
            .padding(bottom = 24.dp)     // mb-stack-md
    ) {

        // TITLE
        Text(
            text = "Explore Heritage",
            color = gold,
            fontFamily = playfair,
            fontWeight = FontWeight.Medium,
            fontSize = 26.sp, // ~32px mapped
            lineHeight = 32.sp,
            modifier = Modifier.padding(bottom = 12.dp) // mb-stack-sm
        )

        // DESCRIPTION
        Text(
            text = "Journey through the soul of Karnataka. Discover the rhythmic beats, vibrant drapes, and timeless narratives of our cultural legacy.",
            color = secondaryText,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            lineHeight = 26.sp,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

