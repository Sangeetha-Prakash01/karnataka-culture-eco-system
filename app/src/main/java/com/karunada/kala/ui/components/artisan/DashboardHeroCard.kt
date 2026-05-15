package com.karunada.kala.ui.components.artisan

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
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

import com.karunada.kala.domain.model.Artisan
import com.karunada.kala.ui.theme.GoldPrimary

@Composable
fun DashboardHeroCard(
    artisan: Artisan
) {

    Column {

        ////////////////////////////////////////////////////////
        // HERO CARD
        ////////////////////////////////////////////////////////

        Card(
            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(26.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1A0F0B)
            )
        ) {

            Box {

                ////////////////////////////////////////////////////
                // BACKGROUND IMAGE
                ////////////////////////////////////////////////////

                AsyncImage(
                    model = artisan.coverImage,

                    contentDescription = null,

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(230.dp),

                    contentScale = ContentScale.Crop
                )

                ////////////////////////////////////////////////////
                // DARK OVERLAY
                ////////////////////////////////////////////////////

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(230.dp)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xAA000000),
                                    Color(0xEE120907)
                                )
                            )
                        )
                )

                ////////////////////////////////////////////////////
                // CONTENT
                ////////////////////////////////////////////////////

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),

                    horizontalArrangement =
                        Arrangement.SpaceBetween,

                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    //////////////////////////////////////////////////
                    // LEFT SIDE
                    //////////////////////////////////////////////////

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {

                        Spacer(modifier = Modifier.height(40.dp))

                        Text(
                            text = "Namaskara,",
                            color = Color(0xFFD7C6B8),
                            fontSize = 15.sp
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = artisan.name,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 28.sp
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = artisan.artForm,
                            color = GoldPrimary,
                            fontSize = 17.sp
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = artisan.location,
                            color = Color.White,
                            fontSize = 14.sp
                        )
                    }

                    //////////////////////////////////////////////////
                    // PROFILE IMAGE
                    //////////////////////////////////////////////////

                    AsyncImage(
                        model = artisan.profileImage,

                        contentDescription = null,

                        modifier = Modifier
                            .size(110.dp)
                            .clip(CircleShape)
                            .border(
                                width = 2.dp,
                                color = GoldPrimary,
                                shape = CircleShape
                            ),

                        contentScale = ContentScale.Crop
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        ////////////////////////////////////////////////////////
        // PROFILE STRENGTH CARD
        ////////////////////////////////////////////////////////

        Card(
            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(22.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF22120E)
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Profile Strength",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "${artisan.profileProgress}% Complete",
                    color = GoldPrimary,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                LinearProgressIndicator(
                    progress = artisan.profileProgress / 100f,

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp),

                    color = GoldPrimary,

                    trackColor = Color.DarkGray
                )

                Spacer(modifier = Modifier.height(18.dp))
            }
        }
    }
}