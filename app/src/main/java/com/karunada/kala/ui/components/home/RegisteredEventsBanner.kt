package com.karunada.kala.ui.components.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.karunada.kala.ui.theme.BackgroundDark
import com.karunada.kala.ui.theme.BackgroundDeep
import com.karunada.kala.ui.theme.GoldPrimary
import com.karunada.kala.ui.theme.Playfair

@Composable
fun RegisteredEventsBanner(

    registeredCount: Int,

    onClick: () -> Unit

) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clickable {

                onClick()
            },

        shape = RoundedCornerShape(28.dp),

        colors = CardDefaults.cardColors(

            containerColor = Color.Transparent
        )
    ) {

        Column(

            modifier = Modifier
                .fillMaxWidth()
                .background(

                    Brush.verticalGradient(

                        colors = listOf(

                            BackgroundDark,
                            BackgroundDeep
                        )
                    )
                )
                .padding(24.dp)
        ) {

            ////////////////////////////////////////////////////
            // TITLE
            ////////////////////////////////////////////////////

            Text(

                text = "Registered Events",

                color = GoldPrimary,

                fontFamily = Playfair,

                fontSize = 28.sp,

                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(18.dp)
            )

            ////////////////////////////////////////////////////
            // COUNT
            ////////////////////////////////////////////////////

            Text(

                text =
                    "$registeredCount Experiences Reserved",

                color = Color.White,

                fontSize = 20.sp,

                fontWeight = FontWeight.SemiBold
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            ////////////////////////////////////////////////////
            // SUBTEXT
            ////////////////////////////////////////////////////

            Text(

                text =
                    "Continue your Karnataka cultural journey and revisit your booked heritage experiences.",

                color = Color(0xFFD6CDC8),

                fontSize = 14.sp,

                lineHeight = 24.sp
            )

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            ////////////////////////////////////////////////////
            // CTA
            ////////////////////////////////////////////////////

            Text(

                text = "View My Events →",

                color = GoldPrimary,

                fontSize = 15.sp,

                fontWeight = FontWeight.Bold
            )
        }
    }
}