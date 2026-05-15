package com.karunada.kala.ui.components.aiguru

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState

import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.karunada.kala.ui.theme.*

@Composable
fun AiSuggestedSection(

    onSuggestionClick: (String) -> Unit

) {

    ////////////////////////////////////////////////////////////
    // RANDOM SUGGESTIONS
    ////////////////////////////////////////////////////////////

    val allSuggestions = listOf(

        "Tell me about Yakshagana",

        "History of Hampi",

        "What is Bidri art?",

        "Famous Karnataka festivals",

        "Explain Carnatic music",

        "Traditional Karnataka dances",

        "Tell me about Mysore Palace",

        "Ancient temples of Karnataka",

        "Famous Karnataka foods",

        "Origins of Bharatanatyam",

        "Kannada literature history",

        "UNESCO heritage places in Karnataka"
    )

    ////////////////////////////////////////////////////////////
    // SHOW RANDOM 4
    ////////////////////////////////////////////////////////////

    val visibleSuggestions = remember {

        allSuggestions.shuffled()
            .take(4)
    }

    ////////////////////////////////////////////////////////////
    // UI
    ////////////////////////////////////////////////////////////

    Column {

        ////////////////////////////////////////////////////////
        // TITLE
        ////////////////////////////////////////////////////////

        Text(

            text = "Suggested for you",

            color = GoldPrimary,

            fontFamily = Playfair,

            fontSize = 18.sp,

            modifier = Modifier.padding(
                horizontal = 24.dp
            )
        )

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        ////////////////////////////////////////////////////////
        // HORIZONTAL SUGGESTIONS
        ////////////////////////////////////////////////////////

        Row(

            modifier = Modifier
                .horizontalScroll(
                    rememberScrollState()
                )
                .padding(start = 24.dp)
        ) {

            visibleSuggestions.forEach { suggestion ->

                SuggestionCard(

                    title = suggestion,

                    onClick = {

                        onSuggestionClick(
                            suggestion
                        )
                    }
                )
            }
        }
    }
}

////////////////////////////////////////////////////////////
// SUGGESTION CARD
////////////////////////////////////////////////////////////

@Composable
fun SuggestionCard(

    title: String,

    onClick: () -> Unit

) {

    Box(

        modifier = Modifier
            .padding(end = 12.dp)
            .width(180.dp)
            .height(90.dp)
            .clickable {

                onClick()
            }
            .border(

                width = 0.8.dp,

                color =
                    GoldSoft.copy(
                        alpha = 0.20f
                    ),

                shape =
                    RoundedCornerShape(18.dp)
            )
            .background(

                Brush.verticalGradient(

                    listOf(

                        SurfaceCard.copy(
                            alpha = 0.95f
                        ),

                        BackgroundDeep
                    )
                ),

                shape = RoundedCornerShape(18.dp)
            )
            .padding(18.dp),

        contentAlignment =
            Alignment.CenterStart
    ) {

        Text(

            text = title,

            color = Color.White,

            fontSize = 14.sp,

            lineHeight = 22.sp,

            fontWeight = FontWeight.Medium,

            textAlign = TextAlign.Start
        )
    }
}
