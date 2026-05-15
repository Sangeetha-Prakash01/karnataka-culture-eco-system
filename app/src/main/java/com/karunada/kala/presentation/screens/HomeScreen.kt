package com.karunada.kala.presentation.screens

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*

import androidx.navigation.NavHostController

import com.google.firebase.firestore.FirebaseFirestore

import com.karunada.kala.data.UserSession

import com.karunada.kala.presentation.screens.artisan.ArtisanMainScreen
import com.karunada.kala.presentation.screens.home.ArtisanHome
import com.karunada.kala.presentation.screens.home.OrganizerHome
import com.karunada.kala.presentation.screens.home.VisitorHome

@Composable
fun HomeScreen(

    navController: NavHostController,

    onViewRegisteredEvents: () -> Unit = {}

) {

    ////////////////////////////////////////////////////////////
    // USER ROLE
    ////////////////////////////////////////////////////////////

    when (

        UserSession.selectedRole
            .trim()
            .lowercase()

    ) {

        ////////////////////////////////////////////////////////
        // VISITOR
        ////////////////////////////////////////////////////////

        "visitor" -> {

            VisitorHome(

                onViewRegisteredEvents = {

                    onViewRegisteredEvents()
                }
            )
        }

        ////////////////////////////////////////////////////////
        // ARTISAN
        ////////////////////////////////////////////////////////

        "artisan" -> {

            val firestore =
                FirebaseFirestore.getInstance()

            var loading by remember {

                mutableStateOf(true)
            }

            var profileExists by remember {

                mutableStateOf(false)
            }

            ////////////////////////////////////////////////////
            // CHECK PROFILE
            ////////////////////////////////////////////////////

            LaunchedEffect(Unit) {

                firestore
                    .collection("artisans")
                    .document(UserSession.userUid)
                    .get()
                    .addOnSuccessListener {

                        profileExists = it.exists()

                        loading = false
                    }
                    .addOnFailureListener {

                        loading = false
                    }
            }

            ////////////////////////////////////////////////////
            // UI
            ////////////////////////////////////////////////////

            when {

                loading -> {

                    CircularProgressIndicator()
                }

                profileExists -> {

                    ArtisanMainScreen(

                        navController = navController
                    )
                }

                else -> {

                    CreateArtisanProfileScreen(

                        onProfileCreated = {

                            profileExists = true
                        }
                    )
                }
            }
        }

        ////////////////////////////////////////////////////////
        // ORGANIZER
        ////////////////////////////////////////////////////////

        "organizer" -> {

            OrganizerHome()
        }

        ////////////////////////////////////////////////////////
        // DEFAULT
        ////////////////////////////////////////////////////////

        else -> {

            VisitorHome(

                onViewRegisteredEvents = {

                    onViewRegisteredEvents()
                }
            )
        }
    }
}