package com.karunada.kala.presentation.screens.explore

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.lazy.LazyColumn

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text

import androidx.compose.runtime.*

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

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

import com.karunada.kala.ui.components.explore.WorkshopRegistrationDialog

import com.karunada.kala.ui.theme.BackgroundDark
import com.karunada.kala.ui.theme.BackgroundDeep
import com.karunada.kala.ui.theme.GoldPrimary

@Composable
fun WorkshopDetailContent(

    workshop: Workshop,

    onViewArtisan: () -> Unit = {},

    onBack: () -> Unit

) {

    ////////////////////////////////////////////////////////////
    // VIEWMODEL
    ////////////////////////////////////////////////////////////

    val viewModel: WorkshopViewModel =
        viewModel()

    ////////////////////////////////////////////////////////////
    // BOOKING DIALOG
    ////////////////////////////////////////////////////////////

    var showBookingDialog by remember {

        mutableStateOf(false)
    }

    ////////////////////////////////////////////////////////////
    // MAIN UI
    ////////////////////////////////////////////////////////////

    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(

                Brush.verticalGradient(

                    colors = listOf(

                        BackgroundDark,
                        BackgroundDeep
                    )
                )
            )
    ) {

        LazyColumn(

            modifier = Modifier.fillMaxSize(),

            contentPadding = PaddingValues(
                bottom = 140.dp
            )
        ) {

            ////////////////////////////////////////////////////
            // HERO IMAGE
            ////////////////////////////////////////////////////

            item {

                Box(

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(620.dp)
                ) {

                    ////////////////////////////////////////////////////////
                    // IMAGE
                    ////////////////////////////////////////////////////////

                    AsyncImage(

                        model = workshop.imageUrl,

                        contentDescription = null,

                        modifier = Modifier.fillMaxSize(),

                        contentScale =
                            ContentScale.Crop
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

                                        Color(0x661B110E),

                                        Color(0xFF140604)
                                    )
                                )
                            )
                    )

                    ////////////////////////////////////////////////////////
                    // BACK BUTTON
                    ////////////////////////////////////////////////////////

                    Row(

                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(
                                horizontal = 20.dp,
                                vertical = 50.dp
                            )
                            .clickable {

                                onBack()
                            },

                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Text(

                            text = "←",

                            color = Color.White,

                            fontSize = 30.sp,

                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.width(10.dp)
                        )

                        Text(

                            text = "Back",

                            color = Color.White,

                            fontSize = 20.sp,

                            fontWeight = FontWeight.SemiBold
                        )
                    }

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

                        Text(

                            text =
                                workshop.category.uppercase(),

                            color = GoldPrimary,

                            fontSize = 12.sp,

                            letterSpacing = 2.sp
                        )

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text(

                            text =
                                workshop.title,

                            color = Color.White,

                            fontSize = 42.sp,

                            lineHeight = 48.sp,

                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.height(18.dp)
                        )

                        Text(

                            text =
                                "${workshop.location} • ${workshop.date}",

                            color = Color(0xFFD6CDC8),

                            fontSize = 14.sp
                        )
                    }
                }
            }

            ////////////////////////////////////////////////////
            // DESCRIPTION SECTION
            ////////////////////////////////////////////////////

            item {

                Column(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp)
                ) {

                    ////////////////////////////////////////////////////////
                    // SECTION TITLE
                    ////////////////////////////////////////////////////////

                    Text(

                        text = "The Experience",

                        color = GoldPrimary,

                        fontSize = 28.sp,

                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )

                    ////////////////////////////////////////////////////////
                    // DESCRIPTION
                    ////////////////////////////////////////////////////////

                    Text(

                        text = workshop.description,

                        color = Color(0xFFD7CEC8),

                        fontSize = 16.sp,

                        lineHeight = 32.sp
                    )

                    Spacer(
                        modifier = Modifier.height(40.dp)
                    )

                    ////////////////////////////////////////////////////////
                    // MENTOR
                    ////////////////////////////////////////////////////////

                    Text(

                        text = "Mentored By",

                        color = GoldPrimary,

                        fontSize = 22.sp,

                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    Text(

                        text = workshop.mentor,

                        color = Color.White,

                        fontSize = 20.sp
                    )

                    Spacer(
                        modifier = Modifier.height(40.dp)
                    )

                    ////////////////////////////////////////////////////////
                    // REGISTRATION CARD
                    ////////////////////////////////////////////////////////

                    Box(

                        modifier = Modifier
                            .fillMaxWidth()
                            .background(

                                color = Color(0xFF1B110E)
                            )
                            .padding(24.dp)
                    ) {

                        Column {

                            Text(

                                text = "Current Registrations",

                                color = GoldPrimary,

                                fontSize = 14.sp
                            )

                            Spacer(
                                modifier = Modifier.height(12.dp)
                            )

                            Text(

                                text =
                                    workshop.registrations.toString(),

                                color = Color.White,

                                fontSize = 42.sp,

                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(40.dp)
                    )

                    ////////////////////////////////////////////////////////
                    // VIEW ARTISAN BUTTON
                    ////////////////////////////////////////////////////////

                    Button(

                        onClick = {

                            onViewArtisan()
                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(58.dp),

                        colors = ButtonDefaults.buttonColors(

                            containerColor =
                                Color(0xFFC65D3B)
                        )
                    ) {

                        Text(

                            text = "VIEW ARTISAN",

                            color = GoldPrimary,

                            fontSize = 13.sp
                        )
                    }
                }
            }
        }

        ////////////////////////////////////////////////////////////
        // FIXED BOOK BUTTON
        ////////////////////////////////////////////////////////////

        Box(

            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(

                    Brush.verticalGradient(

                        colors = listOf(

                            Color.Transparent,

                            BackgroundDark
                        )
                    )
                )
                .padding(20.dp)
        ) {

            Button(

                onClick = {

                    showBookingDialog = true
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),

                colors = ButtonDefaults.buttonColors(

                    containerColor =
                        Color(0xFFC65D3B)
                )
            ) {

                Text(

                    text = "BOOK EXPERIENCE",

                    color = GoldPrimary,

                    fontSize = 13.sp
                )
            }
        }
    }

    ////////////////////////////////////////////////////////////
    // REGISTRATION DIALOG
    ////////////////////////////////////////////////////////////

    if (showBookingDialog) {

        WorkshopRegistrationDialog(

            workshop = workshop,

            viewModel = viewModel,

            onDismiss = {

                showBookingDialog = false
            },

            onSuccess = {

                showBookingDialog = false
            }
        )
    }
}