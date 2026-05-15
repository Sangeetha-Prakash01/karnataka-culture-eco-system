package com.karunada.kala.presentation.screens.explore

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable

import androidx.compose.foundation.layout.*

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text

import androidx.compose.runtime.*

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.lifecycle.compose.collectAsStateWithLifecycle

import com.karunada.kala.domain.model.Workshop

import com.karunada.kala.presentation.viewmodel.WorkshopViewModel

import com.karunada.kala.ui.components.explore.CategoryEventCard

import com.karunada.kala.ui.theme.BackgroundDark
import com.karunada.kala.ui.theme.BackgroundDeep
import com.karunada.kala.ui.theme.GoldPrimary

@Composable
fun CategoryEventsContent(

    category: String,

    onWorkshopClick: (Workshop) -> Unit,

    onBack: () -> Unit

) {

    ////////////////////////////////////////////////////////////
    // VIEWMODEL
    ////////////////////////////////////////////////////////////

    val viewModel = remember {

        WorkshopViewModel()
    }

    ////////////////////////////////////////////////////////////
    // STATES
    ////////////////////////////////////////////////////////////

    val workshops by viewModel.workshops
        .collectAsStateWithLifecycle()

    val loading by viewModel.loading
        .collectAsStateWithLifecycle()

    ////////////////////////////////////////////////////////////
    // LOAD PUBLIC WORKSHOPS
    ////////////////////////////////////////////////////////////

    LaunchedEffect(Unit) {

        viewModel.loadAllPublicWorkshops()
    }

    ////////////////////////////////////////////////////////////
    // FILTER CATEGORY
    ////////////////////////////////////////////////////////////

    val filteredWorkshops = workshops.filter { workshop ->

        val workshopCategory =
            workshop.category
                .trim()
                .lowercase()

        val selectedCategory =
            category
                .trim()
                .lowercase()

        ////////////////////////////////////////////////////////
        // FLEXIBLE MATCHING
        ////////////////////////////////////////////////////////

        workshopCategory.contains(selectedCategory) ||

                selectedCategory.contains(workshopCategory) ||

                ////////////////////////////////////////////////////////
                // CRAFTS
                ////////////////////////////////////////////////////////

                (
                        selectedCategory.contains("craft") &&

                                (
                                        workshopCategory.contains("craft") ||
                                                workshopCategory.contains("bidri") ||
                                                workshopCategory.contains("wood") ||
                                                workshopCategory.contains("pottery") ||
                                                workshopCategory.contains("weaving")
                                        )
                        ) ||

                ////////////////////////////////////////////////////////
                // DANCE
                ////////////////////////////////////////////////////////

                (
                        selectedCategory.contains("dance") &&

                                (
                                        workshopCategory.contains("dance") ||
                                                workshopCategory.contains("bharatanatyam") ||
                                                workshopCategory.contains("yakshagana")
                                        )
                        ) ||

                ////////////////////////////////////////////////////////
                // MUSIC
                ////////////////////////////////////////////////////////

                (
                        selectedCategory.contains("music") &&

                                (
                                        workshopCategory.contains("music") ||
                                                workshopCategory.contains("instrument") ||
                                                workshopCategory.contains("classical")
                                        )
                        ) ||

                ////////////////////////////////////////////////////////
                // THEATRE
                ////////////////////////////////////////////////////////

                (
                        selectedCategory.contains("theatre") &&

                                (
                                        workshopCategory.contains("theatre") ||
                                                workshopCategory.contains("drama")
                                        )
                        )
    }

    ////////////////////////////////////////////////////////////
    // MAIN UI
    ////////////////////////////////////////////////////////////

    Column(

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

        ////////////////////////////////////////////////////////
        // CONTENT
        ////////////////////////////////////////////////////////

        LazyColumn(

            modifier = Modifier.fillMaxSize(),

            contentPadding = PaddingValues(

                top = 20.dp,
                bottom = 120.dp
            )
        ) {

            ////////////////////////////////////////////////////
            // HERO SECTION
            ////////////////////////////////////////////////////

            item {

                Column(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                ) {

                    ////////////////////////////////////////////////////
                    // BACK BUTTON
                    ////////////////////////////////////////////////////

                    Row(

                        modifier = Modifier
                            .clickable {

                                onBack()
                            }
                            .padding(bottom = 24.dp),

                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Text(

                            text = "←",

                            color = GoldPrimary,

                            fontSize = 28.sp,

                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.width(10.dp)
                        )

                        Text(

                            text = "Back",

                            color = GoldPrimary,

                            fontSize = 18.sp,

                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    ////////////////////////////////////////////////////
                    // TITLE
                    ////////////////////////////////////////////////////

                    Text(

                        text =
                            "$category Events",

                        color = GoldPrimary,

                        fontSize = 44.sp,

                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    ////////////////////////////////////////////////////
                    // LINE
                    ////////////////////////////////////////////////////

                    Box(

                        modifier = Modifier
                            .width(70.dp)
                            .height(1.dp)
                            .background(GoldPrimary)
                    )

                    Spacer(
                        modifier = Modifier.height(22.dp)
                    )

                    ////////////////////////////////////////////////////
                    // DESCRIPTION
                    ////////////////////////////////////////////////////

                    Text(

                        text =
                            "Experience Karnataka's immersive cultural traditions through curated artistic gatherings and living heritage performances.",

                        color = Color(0xFFD8D0CB),

                        fontSize = 16.sp,

                        lineHeight = 28.sp
                    )

                    Spacer(
                        modifier = Modifier.height(30.dp)
                    )
                }
            }

            ////////////////////////////////////////////////////
            // LOADING
            ////////////////////////////////////////////////////

            if (loading) {

                item {

                    Box(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 80.dp),

                        contentAlignment =
                            Alignment.Center
                    ) {

                        CircularProgressIndicator(

                            color = GoldPrimary
                        )
                    }
                }
            }

            ////////////////////////////////////////////////////
            // EMPTY
            ////////////////////////////////////////////////////

            else if (
                filteredWorkshops.isEmpty()
            ) {

                item {

                    Column(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(40.dp)
                    ) {

                        Text(

                            text =
                                "No Events Available",

                            color = Color.White,

                            fontSize = 28.sp,

                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text(

                            text =
                                "Upcoming experiences will appear here soon.",

                            color = Color(0xFFD8D0CB),

                            fontSize = 14.sp
                        )
                    }
                }
            }

            ////////////////////////////////////////////////////
            // EVENTS
            ////////////////////////////////////////////////////

            else {

                items(filteredWorkshops) {

                        workshop ->

                    CategoryEventCard(

                        workshop = workshop,

                        onReserveClick = {

                            onWorkshopClick(
                                workshop
                            )
                        },

                        onDetailsClick = {

                            onWorkshopClick(
                                workshop
                            )
                        }
                    )
                }
            }
        }
    }
}