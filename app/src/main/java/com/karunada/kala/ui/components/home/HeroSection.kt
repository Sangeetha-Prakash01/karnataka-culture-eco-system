package com.karunada.kala.ui.components.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState

import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.*

import androidx.compose.runtime.*

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.draw.clip

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.layout.ContentScale

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import coil.compose.AsyncImage

import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

import com.karunada.kala.domain.model.Workshop

import com.karunada.kala.presentation.viewmodel.WorkshopViewModel

import com.karunada.kala.ui.theme.*

@Composable
fun HeroSection(

    onWorkshopClick: (Workshop) -> Unit = {}

) {

    ////////////////////////////////////////////////////////////
    // VIEWMODEL
    ////////////////////////////////////////////////////////////

    val viewModel: WorkshopViewModel =
        viewModel()

    ////////////////////////////////////////////////////////////
    // LOAD DATA
    ////////////////////////////////////////////////////////////

    LaunchedEffect(Unit) {

        viewModel.loadAllPublicWorkshops()
    }

    ////////////////////////////////////////////////////////////
    // STATE
    ////////////////////////////////////////////////////////////

    val workshops by viewModel
        .workshops
        .collectAsStateWithLifecycle()

    ////////////////////////////////////////////////////////////
    // EMPTY STATE
    ////////////////////////////////////////////////////////////

    if (workshops.isEmpty()) {

        Box(

            modifier = Modifier
                .fillMaxWidth()
                .height(420.dp)
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(
                    Color(0xFF1A0A08)
                ),

            contentAlignment =
                Alignment.Center
        ) {

            CircularProgressIndicator(

                color = GoldPrimary
            )
        }

        return
    }

    ////////////////////////////////////////////////////////////
    // PAGER
    ////////////////////////////////////////////////////////////

    val pagerState = rememberPagerState(

        pageCount = {

            workshops.size
        }
    )

    ////////////////////////////////////////////////////////////
    // MAIN UI
    ////////////////////////////////////////////////////////////

    Column {

        ////////////////////////////////////////////////////////
        // HERO PAGER
        ////////////////////////////////////////////////////////

        HorizontalPager(

            state = pagerState,

            contentPadding = PaddingValues(
                horizontal = 16.dp
            ),

            pageSpacing = 18.dp
        ) { page ->

            val workshop =
                workshops[page]

            HeroBannerCard(

                workshop = workshop,

                onClick = {

                    onWorkshopClick(workshop)
                }
            )
        }

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        ////////////////////////////////////////////////////////
        // INDICATORS
        ////////////////////////////////////////////////////////

        Row(

            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement =
                Arrangement.Center
        ) {

            repeat(workshops.size) { index ->

                Box(

                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .size(

                            if (
                                pagerState.currentPage == index
                            ) {

                                24.dp

                            } else {

                                8.dp
                            },

                            8.dp
                        )
                        .clip(
                            RoundedCornerShape(100.dp)
                        )
                        .background(

                            if (
                                pagerState.currentPage == index
                            ) {

                                GoldPrimary

                            } else {

                                Color(0x55FFFFFF)
                            }
                        )
                )
            }
        }
    }
}

////////////////////////////////////////////////////////////
// HERO BANNER CARD
////////////////////////////////////////////////////////////

@Composable
fun HeroBannerCard(

    workshop: Workshop,

    onClick: () -> Unit

) {

    Box(

        modifier = Modifier
            .fillMaxWidth()
            .height(440.dp)
            .clip(RoundedCornerShape(28.dp))
            .border(

                width = 1.dp,

                color = GoldSoft,

                shape = RoundedCornerShape(28.dp)
            )
            .clickable {

                onClick()
            }
    ) {

        ////////////////////////////////////////////////////////
        // IMAGE
        ////////////////////////////////////////////////////////

        AsyncImage(

            model = if (

                workshop.coverImageUrl
                    .isNotEmpty()

            ) {

                workshop.coverImageUrl

            } else {

                workshop.imageUrl
            },

            contentDescription = null,

            contentScale = ContentScale.Crop,

            modifier = Modifier
                .fillMaxSize()
        )

        ////////////////////////////////////////////////////////
        // OVERLAY
        ////////////////////////////////////////////////////////

        Box(

            modifier = Modifier
                .fillMaxSize()
                .background(

                    Brush.verticalGradient(

                        colors = listOf(

                            Color.Transparent,

                            Color(0x66000000),

                            Color(0xCC000000),

                            Color(0xFF080303)
                        )
                    )
                )
        )

        ////////////////////////////////////////////////////////
        // CONTENT
        ////////////////////////////////////////////////////////

        Column(

            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(28.dp)
        ) {

            ////////////////////////////////////////////////////
            // CATEGORY
            ////////////////////////////////////////////////////

            Surface(

                shape =
                    RoundedCornerShape(100.dp),

                color = Color(0xAA1A0A08)
            ) {

                Text(

                    text =
                        workshop.category.uppercase(),

                    color = GoldPrimary,

                    fontSize = 11.sp,

                    fontWeight = FontWeight.Bold,

                    modifier = Modifier.padding(

                        horizontal = 16.dp,
                        vertical = 8.dp
                    )
                )
            }

            Spacer(
                modifier = Modifier.height(18.dp)
            )

            ////////////////////////////////////////////////////
            // TITLE
            ////////////////////////////////////////////////////

            Text(

                text = workshop.title,

                color = GoldPrimary,

                fontFamily = Playfair,

                fontSize = 38.sp,

                fontWeight = FontWeight.SemiBold,

                lineHeight = 42.sp,

                maxLines = 2,

                overflow = TextOverflow.Ellipsis
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            ////////////////////////////////////////////////////
            // DESCRIPTION
            ////////////////////////////////////////////////////

            Text(

                text = workshop.description,

                color = Color.White,

                fontSize = 15.sp,

                lineHeight = 24.sp,

                maxLines = 3,

                overflow = TextOverflow.Ellipsis
            )

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            ////////////////////////////////////////////////////
            // META
            ////////////////////////////////////////////////////

            Text(

                text =
                    "${workshop.location} • ${workshop.date}",

                color = Color(0xFFD8C8B7),

                fontSize = 12.sp
            )

            Spacer(
                modifier = Modifier.height(22.dp)
            )

            ////////////////////////////////////////////////////
            // ACTION BUTTONS
            ////////////////////////////////////////////////////

            Row {

                Button(

                    onClick = onClick,

                    shape =
                        RoundedCornerShape(14.dp),

                    colors =
                        ButtonDefaults.buttonColors(

                            containerColor =
                                GoldPrimary,

                            contentColor =
                                Color.Black
                        )
                ) {

                    Text(

                        text = "Reserve",

                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(
                    modifier = Modifier.width(14.dp)
                )

                OutlinedButton(

                    onClick = onClick,

                    shape =
                        RoundedCornerShape(14.dp),

                    border = BorderStroke(
                        1.dp,
                        GoldSoft
                    )
                ) {

                    Text(

                        text = "Details",

                        color = GoldPrimary
                    )
                }
            }
        }
    }
}