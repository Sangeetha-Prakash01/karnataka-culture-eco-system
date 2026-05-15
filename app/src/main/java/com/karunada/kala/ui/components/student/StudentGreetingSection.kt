package com.karunada.kala.ui.components.student

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.karunada.kala.data.UserSession
import com.karunada.kala.ui.theme.GoldPrimary
@Composable
fun StudentGreetingSection() {

    Row(
modifier = Modifier
.fillMaxWidth()
.padding(horizontal = 20.dp),

horizontalArrangement = Arrangement.SpaceBetween,

verticalAlignment = Alignment.CenterVertically
) {

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {

        AsyncImage(
            model = "https://i.pravatar.cc/300",
            contentDescription = null,
            modifier = Modifier
                .size(58.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.width(14.dp))

        Column {

            Text(
                text = "Hello, ${UserSession.userName.ifBlank { "Aditya" }}! 👋",
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Keep learning, keep growing.",
                color = Color(0xFFD2C1B8),
                fontSize = 15.sp
            )
        }
    }

    Row(
        modifier = Modifier
            .background(
                Color(0xFF2A1A14),
                RoundedCornerShape(20.dp)
            )
            .padding(horizontal = 16.dp, vertical = 10.dp),

        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = Icons.Default.LocalFireDepartment,
            contentDescription = null,
            tint = GoldPrimary
        )

        Spacer(modifier = Modifier.width(8.dp))

        Column {

            Text(
                text = "12",
                color = GoldPrimary,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Day Streak",
                color = Color.White,
                fontSize = 12.sp
            )
        }
    }
}
}