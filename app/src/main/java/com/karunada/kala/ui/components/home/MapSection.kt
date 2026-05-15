package com.karunada.kala.ui.components.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn

import androidx.compose.material3.*

import androidx.compose.runtime.*

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.draw.clip

import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.lifecycle.compose.collectAsStateWithLifecycle

import coil.compose.AsyncImage

import com.karunada.kala.domain.model.Workshop

import com.karunada.kala.presentation.viewmodel.WorkshopViewModel

import com.karunada.kala.ui.theme.*
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun MapSection(

    onWorkshopClick: (Workshop) -> Unit = {}

) {

    ////////////////////////////////////////////////////////////
    // VIEWMODEL
    ////////////////////////////////////////////////////////////

    val viewModel: WorkshopViewModel =
        viewModel()

    ////////////////////////////////////////////////////////////
    // LOAD WORKSHOPS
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
    // EMPTY
    ////////////////////////////////////////////////////////////

    if (workshops.isEmpty()) {

        return
    }

    ////////////////////////////////////////////////////////////
    // UI
    ////////////////////////////////////////////////////////////

    Column {

        ////////////////////////////////////////////////////////
        // HEADER
        ////////////////////////////////////////////////////////

        Text(

            text = "Nearby Heritage",

            color = GoldPrimary,

            fontFamily = Playfair,

            fontSize = 28.sp,

            fontWeight = FontWeight.SemiBold,

            modifier = Modifier.padding(
                horizontal = 16.dp
            )
        )

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        ////////////////////////////////////////////////////////
        // NETFLIX STYLE LOCATION ROW
        ////////////////////////////////////////////////////////

        Row(

            modifier = Modifier
                .horizontalScroll(
                    rememberScrollState()
                )
                .padding(horizontal = 16.dp),

            horizontalArrangement =
                Arrangement.spacedBy(18.dp)
        ) {

            workshops.take(6).forEach { workshop ->

                HeritageLocationCard(

                    workshop = workshop,

                    onClick = {

                        onWorkshopClick(workshop)
                    }
                )
            }
        }
    }
}

////////////////////////////////////////////////////////////
// LOCATION CARD
////////////////////////////////////////////////////////////

@Composable
fun HeritageLocationCard(

    workshop: Workshop,

    onClick: () -> Unit

) {

    Box(

        modifier = Modifier
            .width(320.dp)
            .height(190.dp)

            .clip(RoundedCornerShape(24.dp))

            .border(
                1.dp,
                GoldSoft,
                RoundedCornerShape(24.dp)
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
        // DARK OVERLAY
        ////////////////////////////////////////////////////////

        Box(

            modifier = Modifier
                .matchParentSize()

                .background(

                    Brush.verticalGradient(

                        colors = listOf(

                            Color.Transparent,

                            Color(0xCC000000),

                            Color(0xFF000000)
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
                .padding(20.dp)
        ) {

            ////////////////////////////////////////////////////
            // LOCATION CHIP
            ////////////////////////////////////////////////////

            Row(

                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Box(

                    modifier = Modifier
                        .size(34.dp)

                        .clip(CircleShape)

                        .background(
                            Color(0x33D4AF37)
                        ),

                    contentAlignment =
                        Alignment.Center
                ) {

                    Icon(

                        imageVector =
                            Icons.Default.LocationOn,

                        contentDescription = null,

                        tint = GoldPrimary,

                        modifier = Modifier.size(18.dp)
                    )
                }

                Spacer(
                    modifier = Modifier.width(10.dp)
                )

                Text(

                    text = workshop.location,

                    color = GoldPrimary,

                    fontFamily = Playfair,

                    fontSize = 22.sp,

                    fontWeight = FontWeight.SemiBold,

                    maxLines = 1,

                    overflow =
                        TextOverflow.Ellipsis
                )
            }

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            ////////////////////////////////////////////////////
            // TITLE
            ////////////////////////////////////////////////////

            Text(

                text = workshop.title,

                color = Color.White,

                fontSize = 14.sp,

                lineHeight = 22.sp,

                maxLines = 2,

                overflow =
                    TextOverflow.Ellipsis
            )

            Spacer(
                modifier = Modifier.height(18.dp)
            )

            ////////////////////////////////////////////////////
            // BUTTON
            ////////////////////////////////////////////////////

            OutlinedButton(

                onClick = onClick,

                border = BorderStroke(
                    1.dp,
                    GoldPrimary
                ),

                colors =
                    ButtonDefaults
                        .outlinedButtonColors(

                            contentColor =
                                GoldPrimary
                        ),

                shape =
                    RoundedCornerShape(14.dp)
            ) {

                Text(

                    text = "Explore Heritage"
                )
            }
        }
    }
}