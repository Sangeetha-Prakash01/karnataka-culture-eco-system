package com.karunada.kala.ui.components.artisan

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.karunada.kala.domain.model.Workshop
import com.karunada.kala.ui.theme.ArtisanGold

@Composable
fun WorkshopCard(

    workshop: Workshop

) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1F110D)
        )
    ) {

        Row(
            modifier = Modifier.padding(14.dp)
        ) {

            AsyncImage(
                model = workshop.imageUrl,
                contentDescription = null,
                modifier = Modifier.size(110.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = workshop.title,
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = workshop.date,
                    color = Color(0xFFD8C9B8)
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = workshop.location,
                    color = Color(0xFFD8C9B8)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "${workshop.registrations} Registrations",
                    color = ArtisanGold
                )
            }
        }
    }
}
