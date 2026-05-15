package com.karunada.kala.ui.components.explore

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable

import androidx.compose.foundation.layout.*

import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.Text

import androidx.compose.runtime.Composable

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.draw.clip

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.layout.ContentScale

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import coil.compose.AsyncImage

import com.karunada.kala.R

@Composable
fun HeritageCard(

    imageUrl: String,

    label: String,

    title: String,

    onClick: () -> Unit = {}

) {

    ////////////////////////////////////////////////////////////
    // COLORS
    ////////////////////////////////////////////////////////////

    val gold =
        Color(0xFFD4AF37)

    ////////////////////////////////////////////////////////////
    // FONTS
    ////////////////////////////////////////////////////////////

    val playfair = FontFamily(

        Font(
            R.font.playfair_semibold,
            weight = FontWeight.SemiBold
        ),

        Font(
            R.font.playfair_regular,
            weight = FontWeight.Normal
        )
    )

    val montserrat = FontFamily(

        Font(
            R.font.montserrat_regular,
            weight = FontWeight.Normal
        ),

        Font(
            R.font.montserrat_semibold,
            weight = FontWeight.SemiBold
        )
    )

    ////////////////////////////////////////////////////////////
    // CARD
    ////////////////////////////////////////////////////////////

    Box(

        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
            .clip(
                RoundedCornerShape(8.dp)
            )
            .background(
                Color(0xFF1B110E)
            )
            .clickable {

                onClick()
            }
    ) {

        ////////////////////////////////////////////////////////
        // IMAGE
        ////////////////////////////////////////////////////////

        AsyncImage(

            model = imageUrl,

            contentDescription = title,

            contentScale = ContentScale.Crop,

            modifier = Modifier
                .fillMaxSize()
        )

        ////////////////////////////////////////////////////////
        // GRADIENT OVERLAY
        ////////////////////////////////////////////////////////

        Box(

            modifier = Modifier
                .fillMaxSize()
                .background(

                    Brush.verticalGradient(

                        colors = listOf(

                            Color.Transparent,

                            Color(0x661B110E),

                            Color(0xF21B110E)
                        )
                    )
                )
        )

        ////////////////////////////////////////////////////////
        // TEXT CONTENT
        ////////////////////////////////////////////////////////

        Column(

            modifier = Modifier
                .align(
                    Alignment.BottomStart
                )
                .padding(24.dp)
        ) {

            ////////////////////////////////////////////////////
            // LABEL
            ////////////////////////////////////////////////////

            Text(

                text = label.uppercase(),

                color = gold,

                fontFamily = montserrat,

                fontWeight = FontWeight.Bold,

                fontSize = 12.sp,

                letterSpacing = 2.sp,

                modifier = Modifier.padding(
                    bottom = 4.dp
                )
            )

            ////////////////////////////////////////////////////
            // TITLE
            ////////////////////////////////////////////////////

            Text(

                text = title,

                color = gold,

                fontFamily = playfair,

                fontWeight = FontWeight.SemiBold,

                fontSize = 34.sp
            )
        }
    }
}