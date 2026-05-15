package com.karunada.kala.ui.components.artisan.workshop

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.*

import androidx.compose.runtime.Composable

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import coil.compose.AsyncImage

import com.karunada.kala.domain.model.Workshop

@Composable
fun WorkshopManagementCard(

    workshop: Workshop,

    onClick: () -> Unit

) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .clickable {

                onClick()
            },

        shape = RoundedCornerShape(28.dp),

        colors = CardDefaults.cardColors(

            containerColor = Color(0xFF160705)
        )
    ) {

        Column {

            ////////////////////////////////////////////////////////
            // IMAGE
            ////////////////////////////////////////////////////////

            Box {

                AsyncImage(

                    model = workshop.imageUrl,

                    contentDescription = null,

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp),

                    contentScale = ContentScale.Crop
                )

                ////////////////////////////////////////////////////
                // OVERLAY
                ////////////////////////////////////////////////////

                Box(

                    modifier = Modifier
                        .fillMaxSize()
                        .background(

                            Brush.verticalGradient(

                                colors = listOf(

                                    Color.Transparent,

                                    Color.Black.copy(alpha = 0.75f)
                                )
                            )
                        )
                )

                ////////////////////////////////////////////////////
                // CATEGORY
                ////////////////////////////////////////////////////

                Surface(

                    modifier = Modifier
                        .padding(18.dp),

                    shape = RoundedCornerShape(14.dp),

                    color = Color(0xCC1F120C)
                ) {

                    Text(

                        text = workshop.category,

                        color = Color(0xFFD4A017),

                        fontSize = 12.sp,

                        fontWeight = FontWeight.SemiBold,

                        modifier = Modifier.padding(
                            horizontal = 14.dp,
                            vertical = 8.dp
                        )
                    )
                }

                ////////////////////////////////////////////////////
                // TEXT
                ////////////////////////////////////////////////////

                Column(

                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(20.dp)
                ) {

                    Text(

                        text = workshop.title,

                        color = Color.White,

                        fontSize = 24.sp,

                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(

                        text = workshop.description,

                        color = Color(0xFFE0E0E0),

                        fontSize = 13.sp,

                        maxLines = 2
                    )
                }
            }

            ////////////////////////////////////////////////////////
            // DETAILS
            ////////////////////////////////////////////////////////

            Row(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),

                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {

                Column {

                    Text(

                        text = workshop.date,

                        color = Color.White,

                        fontSize = 14.sp
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(

                        text = workshop.location,

                        color = Color(0xFFBBBBBB),

                        fontSize = 12.sp
                    )
                }

                Column(

                    horizontalAlignment =
                        Alignment.End
                ) {

                    Text(

                        text = "${workshop.registrations}",

                        color = Color(0xFFD4A017),

                        fontSize = 22.sp,

                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(

                        text = "Registrations",

                        color = Color(0xFFBBBBBB),

                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}