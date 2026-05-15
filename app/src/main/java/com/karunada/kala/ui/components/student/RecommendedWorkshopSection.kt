package com.karunada.kala.ui.components.student

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.lifecycle.viewmodel.compose.viewModel

import coil.compose.AsyncImage

import com.karunada.kala.domain.model.Workshop
import com.karunada.kala.presentation.viewmodel.WorkshopViewModel
import com.karunada.kala.ui.theme.GoldPrimary

@Composable
fun RecommendedWorkshopSection() {

    ////////////////////////////////////////////////////////////
    // VIEWMODEL
    ////////////////////////////////////////////////////////////

    val workshopViewModel: WorkshopViewModel = viewModel()

    val workshops by workshopViewModel
        .workshops
        .collectAsState()

    ////////////////////////////////////////////////////////////
    // UI
    ////////////////////////////////////////////////////////////

    Column {

        ////////////////////////////////////////////////////////////
        // HEADER
        ////////////////////////////////////////////////////////////

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),

            horizontalArrangement = Arrangement.SpaceBetween,

            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Recommended Workshops",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "View All",
                color = GoldPrimary,
                fontSize = 14.sp
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        ////////////////////////////////////////////////////////////
        // DYNAMIC WORKSHOPS
        ////////////////////////////////////////////////////////////

        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            items(workshops) { workshop ->

                WorkshopCard(workshop)
            }
        }
    }
}

@Composable
fun WorkshopCard(
    workshop: Workshop
) {

    Card(
        modifier = Modifier
            .width(280.dp),

        shape = RoundedCornerShape(28.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {

        Column(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF261714),
                            Color(0xFF18110F)
                        )
                    )
                )
        ) {

            ////////////////////////////////////////////////////////
            // IMAGE
            ////////////////////////////////////////////////////////

            AsyncImage(
                model = workshop.imageUrl,

                contentDescription = null,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
                    .clip(
                        RoundedCornerShape(
                            topStart = 28.dp,
                            topEnd = 28.dp
                        )
                    ),

                contentScale = ContentScale.Crop
            )

            ////////////////////////////////////////////////////////
            // CONTENT
            ////////////////////////////////////////////////////////

            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Text(
                    text = workshop.title,
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Mentor: ${workshop.mentor}",
                    color = Color(0xFFD2C3BB),
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = workshop.date,
                    color = GoldPrimary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(16.dp))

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
                        text = "Register",
                        color = Color.Black,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Icon(
                        imageVector = Icons.Default.ArrowForward,
                        contentDescription = null,
                        tint = Color.Black
                    )
                }
            }
        }
    }
}