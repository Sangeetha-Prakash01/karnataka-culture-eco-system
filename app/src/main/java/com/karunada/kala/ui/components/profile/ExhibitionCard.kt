package com.karunada.kala.ui.components.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.karunada.kala.ui.theme.GoldPrimary
import com.karunada.kala.ui.theme.Playfair

@Composable
fun ExhibitionCard(
    imageUrl: String,
    category: String,
    title: String,
    description: String
) {

    Box(
        modifier = Modifier
            .padding(horizontal = 24.dp)
            .fillMaxWidth()
            .height(400.dp)
            .clip(RoundedCornerShape(18.dp))
            .border(
                width = 0.8.dp,
                color = GoldPrimary.copy(alpha = 0.12f),
                shape = RoundedCornerShape(18.dp)
            )
    ) {

        // 🔥 IMAGE
        AsyncImage(
            model = imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // 🔥 DARK OVERLAY
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Transparent,
                            Color(0xAA000000),
                            Color(0xEE0A0605)
                        )
                    )
                )
        )

        // 🔥 CONTENT
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(28.dp)
        ) {

            // 🔥 CATEGORY CHIP
            Box(
                modifier = Modifier
                    .border(
                        width = 1.dp,
                        color = GoldPrimary.copy(alpha = 0.8f),
                        shape = RoundedCornerShape(4.dp)
                    )
                    .padding(horizontal = 10.dp, vertical = 5.dp)
            ) {

                Text(
                    text = category,
                    color = GoldPrimary,
                    fontSize = 10.sp,
                    letterSpacing = 1.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Default
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            // 🔥 TITLE
            Text(
                text = title,
                color = Color.White,
                fontSize = 28.sp,
                lineHeight = 32.sp,
                fontWeight = FontWeight.Medium,
                fontFamily = Playfair
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 🔥 DESCRIPTION
            Text(
                text = description,
                color = Color.White.copy(alpha = 0.72f),
                fontSize = 14.sp,
                lineHeight = 24.sp,
                fontFamily = FontFamily.Default
            )
        }
    }
}
