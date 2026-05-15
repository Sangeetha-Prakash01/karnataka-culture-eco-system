package com.karunada.kala.ui.components.home

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*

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

import androidx.lifecycle.compose.collectAsStateWithLifecycle

import coil.compose.AsyncImage

import com.karunada.kala.domain.model.Artisan

import com.karunada.kala.presentation.viewmodel.ArtisanViewModel

import com.karunada.kala.ui.theme.*
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ArtistSection(

    onArtisanClick: (Artisan) -> Unit = {}

) {

    ////////////////////////////////////////////////////////////
    // VIEWMODEL
    ////////////////////////////////////////////////////////////

    val viewModel: ArtisanViewModel =
        viewModel()

    ////////////////////////////////////////////////////////////
    // LOAD ARTISANS
    ////////////////////////////////////////////////////////////

    LaunchedEffect(Unit) {

        viewModel.loadAllArtisans()
    }

    ////////////////////////////////////////////////////////////
    // STATE
    ////////////////////////////////////////////////////////////

    val artisans by viewModel
        .allArtisans
        .collectAsStateWithLifecycle()

    ////////////////////////////////////////////////////////////
    // EMPTY
    ////////////////////////////////////////////////////////////

    if (artisans.isEmpty()) {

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

            text = "Artist Spotlight",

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
        // NETFLIX STYLE ROW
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

            artisans.forEach { artisan ->

                ArtistCard(

                    artisan = artisan,

                    onClick = {

                        onArtisanClick(artisan)
                    }
                )
            }
        }
    }
}

////////////////////////////////////////////////////////////
// CARD
////////////////////////////////////////////////////////////

@Composable
fun ArtistCard(

    artisan: Artisan,

    onClick: () -> Unit

) {

    Row(

        modifier = Modifier
            .width(330.dp)
            .height(170.dp)

            .clip(RoundedCornerShape(24.dp))

            .background(
                Color(0xFF24120D)
            )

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

        Box(

            modifier = Modifier
                .width(140.dp)
                .fillMaxHeight()
        ) {

            AsyncImage(

                model =
                    artisan.profileImage,

                contentDescription = null,

                contentScale =
                    ContentScale.Crop,

                modifier = Modifier
                    .fillMaxSize()
            )

            Box(

                modifier = Modifier
                    .matchParentSize()

                    .background(

                        Brush.horizontalGradient(

                            colors = listOf(

                                Color.Transparent,

                                Color(0xFF24120D)
                            )
                        )
                    )
            )
        }

        ////////////////////////////////////////////////////////
        // CONTENT
        ////////////////////////////////////////////////////////

        Column(

            modifier = Modifier
                .fillMaxHeight()
                .padding(16.dp),

            verticalArrangement =
                Arrangement.Center
        ) {

            Text(

                text =
                    artisan.artForm.uppercase(),

                color = GoldPrimary,

                fontSize = 11.sp,

                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(

                text = artisan.name,

                color = GoldPrimary,

                fontFamily = Playfair,

                fontSize = 26.sp,

                fontWeight = FontWeight.SemiBold,

                maxLines = 2
            )

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            Text(

                text = artisan.bio,

                color = Color(0xFFD9C8BD),

                fontSize = 12.sp,

                lineHeight = 20.sp,

                maxLines = 3,

                overflow = TextOverflow.Ellipsis
            )
        }
    }
}