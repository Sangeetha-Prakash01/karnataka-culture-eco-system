package com.karunada.kala.presentation.screens.explore

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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

import com.karunada.kala.domain.model.Workshop

import com.karunada.kala.ui.theme.BackgroundDark
import com.karunada.kala.ui.theme.BackgroundDeep
import com.karunada.kala.ui.theme.GoldPrimary
import com.karunada.kala.ui.theme.Playfair

@Composable
fun MyRegisteredEventsScreen(

    workshops: List<Workshop>,

    onBack: () -> Unit,

    onWorkshopClick: (Workshop) -> Unit

) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(

                Brush.verticalGradient(

                    colors = listOf(

                        BackgroundDark,
                        BackgroundDeep
                    )
                )
            )
    ) {

        ////////////////////////////////////////////////////////
        // BACK
        ////////////////////////////////////////////////////////

        Row(

            modifier = Modifier
                .padding(
                    horizontal = 20.dp,
                    vertical = 20.dp
                )
                .clickable {

                    onBack()
                },

            verticalAlignment =
                Alignment.CenterVertically
        ) {

            Text(

                text = "←",

                color = GoldPrimary,

                fontSize = 30.sp,

                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.width(10.dp)
            )

            Text(

                text = "Back",

                color = GoldPrimary,

                fontSize = 18.sp,

                fontWeight = FontWeight.SemiBold
            )
        }

        ////////////////////////////////////////////////////////
        // TITLE
        ////////////////////////////////////////////////////////

        Text(

            text = "My Registered Events",

            color = GoldPrimary,

            fontFamily = Playfair,

            fontSize = 34.sp,

            fontWeight = FontWeight.Bold,

            modifier = Modifier.padding(
                horizontal = 20.dp
            )
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        ////////////////////////////////////////////////////////
        // EVENTS
        ////////////////////////////////////////////////////////

        LazyColumn(

            contentPadding = PaddingValues(
                bottom = 120.dp
            )
        ) {

            items(workshops) { workshop ->

                Card(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = 16.dp,
                            vertical = 10.dp
                        )
                        .clickable {

                            onWorkshopClick(workshop)
                        },

                    shape = RoundedCornerShape(24.dp),

                    colors = CardDefaults.cardColors(

                        containerColor =
                            Color(0xFF1B110E)
                    )
                ) {

                    Column {

                        AsyncImage(

                            model = workshop.imageUrl,

                            contentDescription = null,

                            modifier = Modifier
                                .fillMaxWidth()
                                .height(220.dp)
                                .clip(

                                    RoundedCornerShape(
                                        topStart = 24.dp,
                                        topEnd = 24.dp
                                    )
                                ),

                            contentScale =
                                ContentScale.Crop
                        )

                        Column(

                            modifier = Modifier
                                .padding(20.dp)
                        ) {

                            Text(

                                text = workshop.title,

                                color = Color.White,

                                fontSize = 26.sp,

                                fontWeight = FontWeight.Bold
                            )

                            Spacer(
                                modifier = Modifier.height(10.dp)
                            )

                            Text(

                                text =
                                    "${workshop.location} • ${workshop.date}",

                                color = Color(0xFFD6CDC8),

                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
        }
    }
}