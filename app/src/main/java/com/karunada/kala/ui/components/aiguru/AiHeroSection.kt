package com.karunada.kala.ui.components.aiguru

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.karunada.kala.R
import com.karunada.kala.ui.theme.*

@Composable
fun AiHeroSection() {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(285.dp)
    ) {

        // 🔥 BACKGROUND IMAGE
        Image(
            painter = painterResource(id = R.drawable.ai_guru_bg),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alignment = Alignment.CenterEnd,
            modifier = Modifier
                .fillMaxSize()
                .offset(x = 48.dp)
        )

        // 🔥 CINEMATIC LEFT OVERLAY
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.98f),
                            Color.Black.copy(alpha = 0.92f),
                            Color.Black.copy(alpha = 0.74f),
                            Color.Black.copy(alpha = 0.38f),
                            Color.Transparent
                        )
                    )
                )
        )

        // 🔥 TOP/BOTTOM DEPTH
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.30f),
                            Color.Transparent,
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.22f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            Spacer(modifier = Modifier.height(42.dp))

            // 🔥 HERO TEXT
            Column(
                modifier = Modifier
                    .padding(start = 22.dp)
                    .width(175.dp)
            ) {

                Text(
                    text = "AI GURU ✦",
                    color = GoldPrimary,
                    fontFamily = Playfair,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 28.sp,
                    letterSpacing = 0.3.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Your personal guide to Karnataka’s heritage, arts and traditions",
                    color = Color.White.copy(alpha = 0.96f),
                    fontSize = 13.sp,
                    lineHeight = 20.sp,
                    fontWeight = FontWeight.Medium,
                    fontFamily = FontFamily.Default
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // 🔥 FLOATING NAMASKARA CARD
            Row(
                modifier = Modifier
                    .padding(start = 22.dp, bottom = 10.dp)
                    .width(360.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .border(
                        width = 0.6.dp,
                        color = GoldSoft.copy(alpha = 0.26f),
                        shape = RoundedCornerShape(16.dp)
                    )
                    .background(
                        Color.Black.copy(alpha = 0.50f)
                    )
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                // 🔥 ICON
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .border(
                            width = 0.9.dp,
                            color = GoldPrimary,
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "✦",
                        color = GoldPrimary,
                        fontSize = 20.sp
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                // 🔥 TEXT
                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = "Namaskara!",
                        color = GoldPrimary,
                        fontFamily = Playfair,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 15.sp
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = "I am your AI Guru. Ask me anything about Karnataka’s rich heritage, festivals, art forms and history.",
                        color = Color.White.copy(alpha = 0.92f),
                        fontSize = 11.5.sp,
                        lineHeight = 18.sp,
                        fontWeight = FontWeight.Medium,
                        fontFamily = FontFamily.Default
                    )
                }
            }
        }
    }
}