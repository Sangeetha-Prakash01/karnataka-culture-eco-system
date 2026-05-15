package com.karunada.kala.presentation.screens.explore

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.Text

import androidx.compose.runtime.*

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.draw.clip

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.layout.ContentScale

import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.lifecycle.compose.collectAsStateWithLifecycle

import coil.compose.AsyncImage

import com.karunada.kala.presentation.viewmodel.ArtisanViewModel
import com.karunada.kala.presentation.viewmodel.WorkshopViewModel

import com.karunada.kala.ui.components.explore.CategoryEventCard

import com.karunada.kala.ui.theme.BackgroundDark
import com.karunada.kala.ui.theme.BackgroundDeep
import com.karunada.kala.ui.theme.GoldPrimary

@Composable
fun PublicArtisanProfileContent(

    artisanId: String,

    onBack: () -> Unit

) {

    ////////////////////////////////////////////////////////////
    // VIEWMODELS
    ////////////////////////////////////////////////////////////

    val artisanViewModel =
        remember {
            ArtisanViewModel()
        }

    val workshopViewModel =
        remember {
            WorkshopViewModel()
        }

    ////////////////////////////////////////////////////////////
    // LOAD DATA
    ////////////////////////////////////////////////////////////

    LaunchedEffect(Unit) {

        artisanViewModel.loadPublicArtisan(
            artisanId
        )

        workshopViewModel.loadAllPublicWorkshops()
    }

    ////////////////////////////////////////////////////////////
    // STATES
    ////////////////////////////////////////////////////////////

    val artisan by artisanViewModel.publicArtisan
        .collectAsStateWithLifecycle()

    val workshops by workshopViewModel.workshops
        .collectAsStateWithLifecycle()

    ////////////////////////////////////////////////////////////
    // FILTER WORKSHOPS
    ////////////////////////////////////////////////////////////

    val artisanWorkshops = workshops.filter {

        it.artisanId == artisanId
    }

    ////////////////////////////////////////////////////////////
    // UI
    ////////////////////////////////////////////////////////////

    Box(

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

        LazyColumn(

            modifier = Modifier.fillMaxSize(),

            contentPadding = PaddingValues(
                bottom = 140.dp
            )
        ) {

            ////////////////////////////////////////////////////
            // BACK BUTTON
            ////////////////////////////////////////////////////

            item {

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

                        fontSize = 28.sp,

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
            }

            artisan?.let {

                ////////////////////////////////////////////////////
                // COVER IMAGE
                ////////////////////////////////////////////////////

                item {

                    Box(

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(340.dp)
                    ) {

                        AsyncImage(

                            model = it.coverImage,

                            contentDescription = null,

                            modifier = Modifier.fillMaxSize(),

                            contentScale =
                                ContentScale.Crop
                        )

                        Box(

                            modifier = Modifier
                                .fillMaxSize()
                                .background(

                                    Brush.verticalGradient(

                                        colors = listOf(

                                            Color.Transparent,

                                            Color(0xCC140604)
                                        )
                                    )
                                )
                        )
                    }
                }

                ////////////////////////////////////////////////////
                // PROFILE SECTION
                ////////////////////////////////////////////////////

                item {

                    Column(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp)
                    ) {

                        AsyncImage(

                            model = it.profileImage,

                            contentDescription = null,

                            modifier = Modifier
                                .size(120.dp)
                                .clip(CircleShape),

                            contentScale =
                                ContentScale.Crop
                        )

                        Spacer(
                            modifier = Modifier.height(20.dp)
                        )

                        Text(

                            text = it.name,

                            color = Color.White,

                            fontSize = 36.sp,

                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.height(10.dp)
                        )

                        Text(

                            text = it.artForm,

                            color = GoldPrimary,

                            fontSize = 15.sp
                        )

                        Spacer(
                            modifier = Modifier.height(18.dp)
                        )

                        Text(

                            text = it.bio,

                            color = Color(0xFFD7CEC8),

                            fontSize = 16.sp,

                            lineHeight = 30.sp
                        )

                        Spacer(
                            modifier = Modifier.height(30.dp)
                        )

                        Box(

                            modifier = Modifier
                                .fillMaxWidth()
                                .background(

                                    color = Color(0xFF1B110E),

                                    shape =
                                        RoundedCornerShape(8.dp)
                                )
                                .padding(20.dp)
                        ) {

                            Column {

                                Text(

                                    text = "Location",

                                    color = GoldPrimary,

                                    fontSize = 14.sp
                                )

                                Spacer(
                                    modifier = Modifier.height(8.dp)
                                )

                                Text(

                                    text = it.location,

                                    color = Color.White,

                                    fontSize = 18.sp
                                )
                            }
                        }

                        Spacer(
                            modifier = Modifier.height(40.dp)
                        )

                        Text(

                            text = "Experiences",

                            color = GoldPrimary,

                            fontSize = 30.sp,

                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.height(20.dp)
                        )
                    }
                }

                ////////////////////////////////////////////////////
                // WORKSHOPS
                ////////////////////////////////////////////////////

                items(artisanWorkshops) {

                        workshop ->

                    CategoryEventCard(

                        workshop = workshop,

                        onReserveClick = {

                        },

                        onDetailsClick = {

                        }
                    )
                }
            }
        }
    }
}