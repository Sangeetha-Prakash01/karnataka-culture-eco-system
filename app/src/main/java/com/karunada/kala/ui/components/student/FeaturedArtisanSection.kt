package com.karunada.kala.ui.components.student

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Verified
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

import com.karunada.kala.ui.theme.GoldPrimary

@Composable
fun FeaturedArtisanSection() {

    Column {

        ////////////////////////////////////////////////////////////
        // HEADER
        ////////////////////////////////////////////////////////////

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),

            horizontalArrangement = Arrangement.SpaceBetween,

            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Featured Artisan",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Explore",
                color = GoldPrimary,
                fontSize = 14.sp
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        ////////////////////////////////////////////////////////////
        // ARTISAN CARD
        ////////////////////////////////////////////////////////////

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),

            shape = RoundedCornerShape(30.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color.Transparent
            )
        ) {

            Column(
                modifier = Modifier
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF291914),
                                Color(0xFF18110E)
                            )
                        )
                    )
            ) {

                ////////////////////////////////////////////////////////
                // IMAGE
                ////////////////////////////////////////////////////////

                AsyncImage(
                    model = "https://images.unsplash.com/photo-1500648767791-00dcc994a43e",

                    contentDescription = null,

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .clip(
                            RoundedCornerShape(
                                topStart = 30.dp,
                                topEnd = 30.dp
                            )
                        ),

                    contentScale = ContentScale.Crop
                )

                ////////////////////////////////////////////////////////
                // CONTENT
                ////////////////////////////////////////////////////////

                Column(
                    modifier = Modifier.padding(22.dp)
                ) {

                    ////////////////////////////////////////////////////
                    // NAME + VERIFIED
                    ////////////////////////////////////////////////////

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = "Raghavendra Acharya",
                            color = Color.White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Icon(
                            imageVector = Icons.Default.Verified,
                            contentDescription = null,
                            tint = GoldPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    ////////////////////////////////////////////////////
                    // SPECIALIZATION
                    ////////////////////////////////////////////////////

                    Text(
                        text = "Yakshagana Costume Artisan",
                        color = GoldPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    ////////////////////////////////////////////////////
                    // DESCRIPTION
                    ////////////////////////////////////////////////////

                    Text(
                        text = "Preserving Karnataka's rich theatrical heritage through handcrafted traditional Yakshagana costumes and cultural artistry.",
                        color = Color(0xFFD1C1B8),
                        fontSize = 14.sp,
                        lineHeight = 22.sp
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    ////////////////////////////////////////////////////
                    // BUTTON
                    ////////////////////////////////////////////////////

                    Button(
                        onClick = { },

                        modifier = Modifier.fillMaxWidth(),

                        shape = RoundedCornerShape(18.dp),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = GoldPrimary
                        )
                    ) {

                        Text(
                            text = "View Profile",
                            color = Color.Black,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}