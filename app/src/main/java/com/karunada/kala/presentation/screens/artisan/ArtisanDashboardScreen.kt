package com.karunada.kala.presentation.screens.artisan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

import androidx.lifecycle.compose.collectAsStateWithLifecycle

import com.karunada.kala.presentation.viewmodel.ArtisanViewModel

import com.karunada.kala.ui.components.artisan.DashboardHeroCard
import com.karunada.kala.ui.components.artisan.OverviewStatsSection
import com.karunada.kala.ui.components.artisan.QuickActionGrid

import com.karunada.kala.ui.components.home.HomeTopBar

@Composable
fun ArtisanDashboardScreen(

    padding: PaddingValues,

    artisanViewModel: ArtisanViewModel,

    uid: String

) {

    ////////////////////////////////////////////////////////////
    // LOAD ARTISAN PROFILE
    ////////////////////////////////////////////////////////////

    LaunchedEffect(uid) {

        artisanViewModel.loadArtisanProfile(uid)
    }

    ////////////////////////////////////////////////////////////
    // STATE
    ////////////////////////////////////////////////////////////

    val artisan by artisanViewModel
        .artisan
        .collectAsStateWithLifecycle()

    ////////////////////////////////////////////////////////////
    // UI
    ////////////////////////////////////////////////////////////

    Scaffold(

        topBar = {

            HomeTopBar()
        },

        containerColor = Color.Transparent

    ) { innerPadding ->

        Column(

            modifier = Modifier
                .fillMaxSize()

                .background(

                    brush = Brush.verticalGradient(

                        colors = listOf(

                            Color(0xFF140404),
                            Color(0xFF1A0505),
                            Color.Black
                        )
                    )
                )

                .padding(innerPadding)

                .padding(
                    bottom =
                        padding.calculateBottomPadding()
                )

                .verticalScroll(
                    rememberScrollState()
                )

                .padding(horizontal = 20.dp),

            verticalArrangement =
                Arrangement.spacedBy(20.dp)
        ) {

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            ////////////////////////////////////////////////////
            // LOADING
            ////////////////////////////////////////////////////

            if (artisan == null) {

                Column(

                    modifier = Modifier
                        .fillMaxSize(),

                    horizontalAlignment =
                        Alignment.CenterHorizontally,

                    verticalArrangement =
                        Arrangement.Center
                ) {

                    CircularProgressIndicator(

                        color = Color(0xFFD4A017)
                    )
                }

            } else {

                artisan?.let { currentArtisan ->

                    //////////////////////////////////////////////////
                    // HERO SECTION
                    //////////////////////////////////////////////////

                    DashboardHeroCard(

                        artisan = currentArtisan
                    )

                    //////////////////////////////////////////////////
                    // OVERVIEW SECTION
                    //////////////////////////////////////////////////

                    OverviewStatsSection(

                        artisan = currentArtisan
                    )

                    //////////////////////////////////////////////////
                    // QUICK ACTIONS
                    //////////////////////////////////////////////////

                    QuickActionGrid()
                }
            }

            Spacer(
                modifier = Modifier.height(120.dp)
            )
        }
    }
}