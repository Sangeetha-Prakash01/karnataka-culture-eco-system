package com.karunada.kala.presentation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person

import androidx.compose.material3.*

import androidx.compose.runtime.*

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp

import androidx.navigation.compose.rememberNavController

import com.karunada.kala.data.UserSession

import com.karunada.kala.domain.model.Workshop

import com.karunada.kala.presentation.screens.artisan.ArtisanMainScreen

import com.karunada.kala.presentation.screens.explore.CategoryEventsContent
import com.karunada.kala.presentation.screens.explore.PublicArtisanProfileContent
import com.karunada.kala.presentation.screens.explore.WorkshopDetailContent
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import com.karunada.kala.presentation.screens.explore.MyRegisteredEventsScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.karunada.kala.presentation.viewmodel.WorkshopViewModel

import com.google.firebase.firestore.FirebaseFirestore
import com.karunada.kala.domain.model.WorkshopRegistration
import kotlinx.coroutines.tasks.await

import com.karunada.kala.ui.theme.BackgroundDark
import com.karunada.kala.ui.theme.GoldPrimary
import com.karunada.kala.ui.theme.TextSecondary

@Composable
fun MainScreen(

    onNavigateToDetail: (String) -> Unit,

    onNavigateToEvents: () -> Unit,

    onNavigateToFavorites: () -> Unit,

    onLogout: () -> Unit

) {

    ////////////////////////////////////////////////////////////
    // NAV CONTROLLER
    ////////////////////////////////////////////////////////////

    val navController = rememberNavController()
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
// WORKSHOPS
////////////////////////////////////////////////////////////

    val allWorkshops by workshopViewModel
        .workshops
        .collectAsStateWithLifecycle()
    ////////////////////////////////////////////////////////////
// REGISTERED WORKSHOPS
////////////////////////////////////////////////////////////

    var registeredWorkshops by remember {

        mutableStateOf<List<Workshop>>(
            emptyList()
        )
    }

////////////////////////////////////////////////////////////
// LOAD REGISTERED WORKSHOPS
////////////////////////////////////////////////////////////

    LaunchedEffect(allWorkshops) {

        try {

            if (allWorkshops.isEmpty()) {

                registeredWorkshops = emptyList()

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

            registeredWorkshops =
                allWorkshops.filter {

                    registeredIds.contains(
                        it.workshopId
                    )
                }

        } catch (e: Exception) {

            registeredWorkshops = emptyList()
        }
    }

    ////////////////////////////////////////////////////////////
    // ARTISAN FLOW
    ////////////////////////////////////////////////////////////

    if (

        UserSession.selectedRole
            .trim()
            .lowercase() == "artisan"

    ) {

        ArtisanMainScreen(

            navController = navController
        )

        return
    }

    ////////////////////////////////////////////////////////////
    // STATES
    ////////////////////////////////////////////////////////////

    var selectedIndex by rememberSaveable {

        mutableIntStateOf(0)
    }

    var selectedCategory by rememberSaveable {

        mutableStateOf("")
    }

    var selectedArtisanId by rememberSaveable {

        mutableStateOf("")
    }

    ////////////////////////////////////////////////////////////
    // WORKSHOP STATE
    ////////////////////////////////////////////////////////////

    var selectedWorkshop by remember {

        mutableStateOf<Workshop?>(null)
    }
    var showRegisteredEvents by rememberSaveable {

        mutableStateOf(false)
    }
    ////////////////////////////////////////////////////////////
    // SCAFFOLD
    ////////////////////////////////////////////////////////////

    Scaffold(

        containerColor = BackgroundDark,

        bottomBar = {

            NavigationBar(

                containerColor = BackgroundDark
            ) {

                ////////////////////////////////////////////////////////
                // HOME
                ////////////////////////////////////////////////////////

                NavigationBarItem(

                    selected = selectedIndex == 0,

                    onClick = {

                        selectedIndex = 0

                        selectedCategory = ""

                        selectedWorkshop = null

                        selectedArtisanId = ""
                    },

                    icon = {

                        Icon(
                            Icons.Default.Home,
                            contentDescription = null
                        )
                    },

                    label = {

                        Text(
                            "Home",
                            fontSize = 10.sp
                        )
                    },

                    colors = NavigationBarItemDefaults.colors(

                        selectedIconColor = GoldPrimary,

                        selectedTextColor = GoldPrimary,

                        unselectedIconColor = TextSecondary,

                        unselectedTextColor = TextSecondary
                    )
                )

                ////////////////////////////////////////////////////////
                // EXPLORE
                ////////////////////////////////////////////////////////

                NavigationBarItem(

                    selected = selectedIndex == 1,

                    onClick = {

                        selectedIndex = 1

                        selectedWorkshop = null

                        selectedArtisanId = ""
                    },

                    icon = {

                        Icon(
                            Icons.Default.Explore,
                            contentDescription = null
                        )
                    },

                    label = {

                        Text(
                            "Explore",
                            fontSize = 10.sp
                        )
                    },

                    colors = NavigationBarItemDefaults.colors(

                        selectedIconColor = GoldPrimary,

                        selectedTextColor = GoldPrimary,

                        unselectedIconColor = TextSecondary,

                        unselectedTextColor = TextSecondary
                    )
                )

                ////////////////////////////////////////////////////////
                // AI GURU
                ////////////////////////////////////////////////////////

                NavigationBarItem(

                    selected = selectedIndex == 2,

                    onClick = {

                        selectedIndex = 2

                        selectedCategory = ""

                        selectedWorkshop = null

                        selectedArtisanId = ""
                    },

                    icon = {

                        Icon(
                            Icons.Default.AutoAwesome,
                            contentDescription = null
                        )
                    },

                    label = {

                        Text(
                            "AI Guru",
                            fontSize = 10.sp
                        )
                    },

                    colors = NavigationBarItemDefaults.colors(

                        selectedIconColor = GoldPrimary,

                        selectedTextColor = GoldPrimary,

                        unselectedIconColor = TextSecondary,

                        unselectedTextColor = TextSecondary
                    )
                )

                ////////////////////////////////////////////////////////
                // PROFILE
                ////////////////////////////////////////////////////////

                NavigationBarItem(

                    selected = selectedIndex == 3,

                    onClick = {

                        selectedIndex = 3

                        selectedCategory = ""

                        selectedWorkshop = null

                        selectedArtisanId = ""
                    },

                    icon = {

                        Icon(
                            Icons.Default.Person,
                            contentDescription = null
                        )
                    },

                    label = {

                        Text(
                            "Profile",
                            fontSize = 10.sp
                        )
                    },

                    colors = NavigationBarItemDefaults.colors(

                        selectedIconColor = GoldPrimary,

                        selectedTextColor = GoldPrimary,

                        unselectedIconColor = TextSecondary,

                        unselectedTextColor = TextSecondary
                    )
                )
            }
        }

    ) { padding ->

        Box(

            modifier = Modifier
                .padding(padding)
        ) {

            when {

                ////////////////////////////////////////////////////////
                // REGISTERED EVENTS SCREEN
                ////////////////////////////////////////////////////////

                showRegisteredEvents -> {

                    MyRegisteredEventsScreen(

                        workshops = registeredWorkshops,

                        onBack = {

                            showRegisteredEvents = false
                        },

                        onWorkshopClick = { workshop ->

                            selectedWorkshop = workshop
                        }
                    )
                }

                ////////////////////////////////////////////////////////
                // PUBLIC ARTISAN
                ////////////////////////////////////////////////////////

                selectedArtisanId.isNotEmpty() -> {

                    PublicArtisanProfileContent(

                        artisanId = selectedArtisanId,

                        onBack = {

                            selectedArtisanId = ""
                        }
                    )
                }

                ////////////////////////////////////////////////////////
                // WORKSHOP DETAIL
                ////////////////////////////////////////////////////////

                selectedWorkshop != null -> {

                    WorkshopDetailContent(

                        workshop = selectedWorkshop!!,

                        onBack = {

                            selectedWorkshop = null
                        },

                        onViewArtisan = {

                            selectedArtisanId =
                                selectedWorkshop!!.artisanId
                        }
                    )
                }

                ////////////////////////////////////////////////////////
                // CATEGORY EVENTS
                ////////////////////////////////////////////////////////

                selectedIndex == 1 &&
                        selectedCategory.isNotEmpty() -> {

                    CategoryEventsContent(

                        category = selectedCategory,

                        onWorkshopClick = { workshop ->

                            selectedWorkshop = workshop
                        },

                        onBack = {

                            selectedCategory = ""
                        }
                    )
                }

                ////////////////////////////////////////////////////////
                // NORMAL NAVIGATION
                ////////////////////////////////////////////////////////

                else -> {

                    when (selectedIndex) {

                        ////////////////////////////////////////////////////
                        // HOME
                        ////////////////////////////////////////////////////

                        0 -> {

                            HomeScreen(

                                navController = navController,

                                onViewRegisteredEvents = {

                                    showRegisteredEvents = true
                                }
                            )
                        }

                        ////////////////////////////////////////////////////
                        // EXPLORE
                        ////////////////////////////////////////////////////

                        1 -> {

                            ExploreScreen(

                                onCategoryClick = { category ->

                                    selectedCategory = category
                                }
                            )
                        }

                        ////////////////////////////////////////////////////
                        // AI
                        ////////////////////////////////////////////////////

                        2 -> {

                            AIChatScreen()
                        }

                        ////////////////////////////////////////////////////
                        // PROFILE
                        ////////////////////////////////////////////////////

                        3 -> {

                            ProfileScreen(

                                onLogout = onLogout
                            )
                        }
                    }
                }
            }
        }
    }
}