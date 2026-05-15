package com.karunada.kala.ui.components.student

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.karunada.kala.ui.theme.GoldPrimary

@Composable
fun DailyQuizSection() {

    Column {

        ////////////////////////////////////////////////////////////
        // HEADER
        ////////////////////////////////////////////////////////////

        Text(
            text = "Daily Cultural Quiz",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(18.dp))

        ////////////////////////////////////////////////////////////
        // QUIZ CARD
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

            Box(
                modifier = Modifier
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF2A1814),
                                Color(0xFF18110E)
                            )
                        )
                    )
                    .padding(24.dp)
            ) {

                Column {

                    ////////////////////////////////////////////////////
                    // ICON + REWARD
                    ////////////////////////////////////////////////////

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .background(
                                    Color(0x22D4AF37),
                                    RoundedCornerShape(22.dp)
                                ),

                            contentAlignment = Alignment.Center
                        ) {

                            Icon(
                                imageVector = Icons.Default.EmojiEvents,
                                contentDescription = null,
                                tint = GoldPrimary,
                                modifier = Modifier.size(34.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column {

                            Text(
                                text = "Today's Challenge",
                                color = Color.White,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = "+50 XP Reward",
                                color = GoldPrimary,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    ////////////////////////////////////////////////////
                    // QUESTION
                    ////////////////////////////////////////////////////

                    Text(
                        text = "Which Karnataka folk theatre form combines dance, music, dialogue, and elaborate costumes?",
                        color = Color(0xFFE0D2CA),
                        fontSize = 16.sp,
                        lineHeight = 26.sp
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    ////////////////////////////////////////////////////
                    // OPTIONS
                    ////////////////////////////////////////////////////

                    QuizOption("Bharatanatyam")
                    QuizOption("Yakshagana")
                    QuizOption("Kathak")
                    QuizOption("Kuchipudi")

                    Spacer(modifier = Modifier.height(24.dp))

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
                            text = "Submit Answer",
                            color = Color.Black,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun QuizOption(
    text: String
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),

        shape = RoundedCornerShape(18.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF211613)
        )
    ) {

        Text(
            text = text,
            color = Color.White,
            fontSize = 15.sp,
            modifier = Modifier.padding(18.dp)
        )
    }
}