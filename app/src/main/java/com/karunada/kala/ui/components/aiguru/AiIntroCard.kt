package com.karunada.kala.ui.components.aiguru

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.karunada.kala.ui.theme.*

@Composable
fun AiIntroCard() {

    Row(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .border(
                1.dp,
                GoldSoft,
                RoundedCornerShape(24.dp)
            )
            .background(SurfaceCard)
            .padding(horizontal = 18.dp, vertical = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // 🔥 ICON CIRCLE
        Box(
            modifier = Modifier
                .size(82.dp)
                .clip(CircleShape)
                .border(
                    1.5.dp,
                    GoldPrimary,
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "✦",
                color = GoldPrimary,
                fontSize = 34.sp
            )
        }

        Spacer(modifier = Modifier.width(18.dp))

        // 🔥 TEXTS
        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = "Namaskara!",
                color = GoldPrimary,
                fontFamily = Playfair,
                fontWeight = FontWeight.SemiBold,
                fontSize = 28.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "I am your AI Guru. Ask me anything about Karnataka’s rich heritage, festivals, art forms, history and more.",
                color = TextPrimary,
                fontFamily = Montserrat,
                fontSize = 16.sp,
                lineHeight = 26.sp
            )
        }
    }
}
