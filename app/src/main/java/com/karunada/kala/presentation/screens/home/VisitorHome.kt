package com.karunada.kala.presentation.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

import androidx.compose.runtime.*

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp

import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

import com.google.firebase.firestore.FirebaseFirestore

import com.karunada.kala.data.UserSession

import com.karunada.kala.domain.model.Workshop
import com.karunada.kala.domain.model.WorkshopRegistration

import com.karunada.kala.presentation.viewmodel.WorkshopViewModel

import com.karunada.kala.ui.components.home.ArtistSection
import com.karunada.kala.ui.components.home.HeroSection
import com.karunada.kala.ui.components.home.HomeTopBar
import com.karunada.kala.ui.components.home.MapSection
import com.karunada.kala.ui.components.home.RegisteredEventsBanner

import com.karunada.kala.ui.theme.BackgroundDark
import com.karunada.kala.ui.theme.BackgroundDeep

import kotlinx.coroutines.tasks.await

@Composable
fun VisitorHome(

    onViewRegisteredEvents: () -> Unit = {}

) {

    ////////////////////////////////////////////////////////////
    // VIEWMODEL
    ////////////////////////////////////////////////////////////

    val workshopViewModel: WorkshopViewModel =
        viewModel()

    ////////////////////////////////////////////////////////////
    // LOAD WORKSHOPS
    ////////////////////////////////////////////////////////////

    LaunchedEffect(Unit) {

        workshopViewModel.loadAllPublicWorkshops()
    }

    ////////////////////////////////////////////////////////////
    // ALL WORKSHOPS
    ////////////////////////////////////////////////////////////

    val allWorkshops by workshopViewModel
        .workshops
        .collectAsStateWithLifecycle()

    ////////////////////////////////////////////////////////////
    // REGISTERED EVENTS
    ////////////////////////////////////////////////////////////

    var registeredEvents by remember {

        mutableStateOf<List<Workshop>>(
            emptyList()
        )
    }

    ////////////////////////////////////////////////////////////
    // LOAD USER REGISTRATIONS
    ////////////////////////////////////////////////////////////

    LaunchedEffect(allWorkshops) {

        try {

            if (allWorkshops.isEmpty()) {

                registeredEvents = emptyList()

                return@LaunchedEffect
            }

            val snapshot =

                FirebaseFirestore
                    .getInstance()
                    .collection(
                        "workshop_registrations"
                    )
                    .whereEqualTo(

                        "userId",

                        UserSession.userUid
                    )
                    .get()
                    .await()

            val registrations =
                snapshot.documents.mapNotNull {

                    try {

                        it.toObject(
                            WorkshopRegistration::class.java
                        )

                    } catch (e: Exception) {

                        null
                    }
                }

            val registeredIds =
                registrations.map {

                    it.workshopId
                }

            registeredEvents =
                allWorkshops.filter {

                    registeredIds.contains(
                        it.workshopId
                    )
                }

        } catch (e: Exception) {

            registeredEvents = emptyList()
        }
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
            .verticalScroll(
                rememberScrollState()
            )
    ) {

        ////////////////////////////////////////////////////////
        // TOP SPACE
        ////////////////////////////////////////////////////////

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        ////////////////////////////////////////////////////////
        // TOP BAR
        ////////////////////////////////////////////////////////

        HomeTopBar()

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        ////////////////////////////////////////////////////////
        // HERO
        ////////////////////////////////////////////////////////

        HeroSection()

        Spacer(
            modifier = Modifier.height(28.dp)
        )

        ////////////////////////////////////////////////////////
        // REGISTERED EVENTS
        ////////////////////////////////////////////////////////

        RegisteredEventsBanner(

            registeredCount =
                registeredEvents.size,

            onClick = {

                onViewRegisteredEvents()
            }
        )

        Spacer(
            modifier = Modifier.height(28.dp)
        )

        ////////////////////////////////////////////////////////
        // ARTISTS
        ////////////////////////////////////////////////////////

        ArtistSection()

        Spacer(
            modifier = Modifier.height(28.dp)
        )

        ////////////////////////////////////////////////////////
        // MAP
        ////////////////////////////////////////////////////////

        MapSection()

        Spacer(
            modifier = Modifier.height(120.dp)
        )
    }
}