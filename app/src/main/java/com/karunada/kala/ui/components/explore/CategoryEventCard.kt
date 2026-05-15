package com.karunada.kala.ui.components.explore

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable

import androidx.compose.foundation.layout.*

import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier

import androidx.compose.ui.draw.clip

import androidx.compose.ui.graphics.Color

import androidx.compose.ui.layout.ContentScale

import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import coil.compose.AsyncImage

import com.karunada.kala.domain.model.Workshop

import com.karunada.kala.ui.theme.GoldPrimary

@Composable
fun CategoryEventCard(

    workshop: Workshop,

    onReserveClick: () -> Unit = {},

    onDetailsClick: () -> Unit = {}

) {

    ////////////////////////////////////////////////////////////
    // CARD
    ////////////////////////////////////////////////////////////

    Column(

        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 20.dp,
                vertical = 14.dp
            )
            .background(

                color = Color(0xFF2A221E),

                shape = RoundedCornerShape(6.dp)
            )
            .padding(16.dp)
    ) {

        ////////////////////////////////////////////////////////
        // IMAGE
        ////////////////////////////////////////////////////////

        AsyncImage(

            model = workshop.imageUrl,

            contentDescription = workshop.title,

            contentScale = ContentScale.Crop,

            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
                .clip(
                    RoundedCornerShape(2.dp)
                )
        )

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        ////////////////////////////////////////////////////////
        // CATEGORY
        ////////////////////////////////////////////////////////

        Text(

            text =
                workshop.category.uppercase(),

            color = GoldPrimary,

            fontSize = 11.sp,

            letterSpacing = 2.sp,

            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        ////////////////////////////////////////////////////////
        // TITLE
        ////////////////////////////////////////////////////////

        Text(

            text = workshop.title,

            color = Color.White,

            fontSize = 34.sp,

            lineHeight = 38.sp
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        ////////////////////////////////////////////////////////
        // DATE
        ////////////////////////////////////////////////////////

        Text(

            text = workshop.date,

            color = Color(0xFFD8D0CB),

            fontSize = 13.sp
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        ////////////////////////////////////////////////////////
        // LOCATION
        ////////////////////////////////////////////////////////

        Text(

            text = workshop.location,

            color = Color(0xFFD8D0CB),

            fontSize = 13.sp
        )

        Spacer(
            modifier = Modifier.height(22.dp)
        )

        ////////////////////////////////////////////////////////
        // BUTTONS
        ////////////////////////////////////////////////////////

        Row(

            horizontalArrangement =
                Arrangement.spacedBy(12.dp)
        ) {

            ////////////////////////////////////////////////////
            // RESERVE
            ////////////////////////////////////////////////////

            Button(

                onClick = {

                    onReserveClick()
                },

                colors = ButtonDefaults.buttonColors(

                    containerColor =
                        Color(0xFFE07A5F)
                ),

                shape =
                    RoundedCornerShape(2.dp),

                modifier = Modifier.weight(1f)
            ) {

                Text(

                    text = "RESERVE",

                    color = Color.White,

                    fontSize = 12.sp
                )
            }

            ////////////////////////////////////////////////////
            // DETAILS
            ////////////////////////////////////////////////////

            OutlinedButton(

                onClick = {

                    onDetailsClick()
                },

                border =
                    ButtonDefaults.outlinedButtonBorder.copy(

                        brush = androidx.compose.ui.graphics.SolidColor(
                            GoldPrimary
                        )
                    ),

                shape =
                    RoundedCornerShape(2.dp),

                modifier = Modifier.weight(1f)
            ) {

                Text(

                    text = "DETAILS",

                    color = GoldPrimary,

                    fontSize = 12.sp
                )
            }
        }
    }
}
