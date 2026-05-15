package com.karunada.kala.ui.components.student

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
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
fun ContinueLearningSection() {

    Column {

        ////////////////////////////////////////////////////////////
        // TITLE
        ////////////////////////////////////////////////////////////

        Text(
            text = "Continue Learning",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(18.dp))

        ////////////////////////////////////////////////////////////
        // LEARNING CARD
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
                        Brush.horizontalGradient(
                            colors = listOf(
                                Color(0xFF2B1A15),
                                Color(0xFF18110E)
                            )
                        )
                    )
                    .padding(22.dp)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    ////////////////////////////////////////////////////
                    // PLAY BUTTON
                    ////////////////////////////////////////////////////

                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .background(
                                Color(0x22D4AF37),
                                shape = RoundedCornerShape(24.dp)
                            ),

                        contentAlignment = Alignment.Center
                    ) {

                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = null,
                            tint = GoldPrimary,
                            modifier = Modifier.size(40.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(18.dp))

                    ////////////////////////////////////////////////////
                    // CONTENT
                    ////////////////////////////////////////////////////

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {

                        Text(
                            text = "Yakshagana Introduction",
                            color = Color.White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Lesson 4 of 12",
                            color = Color(0xFFD4C4BC),
                            fontSize = 14.sp
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        //////////////////////////////////////////////////
                        // PROGRESS BAR
                        //////////////////////////////////////////////////

                        LinearProgressIndicator(
                            progress = { 0.42f },

                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp),

                            color = GoldPrimary,

                            trackColor = Color(0x33FFFFFF)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "42% Completed",
                            color = GoldPrimary,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}
