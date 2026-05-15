package com.karunada.kala.presentation.screens.artisan

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Store
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.karunada.kala.data.UserSession
import com.karunada.kala.presentation.screens.CreateArtisanProfileScreen
import com.karunada.kala.presentation.viewmodel.ArtisanViewModel
import com.karunada.kala.ui.theme.BackgroundDark
import com.karunada.kala.ui.theme.GoldPrimary
import com.karunada.kala.ui.theme.TextSecondary

@Composable
fun ArtisanMainScreen(
    navController: NavController
) {


    ////////////////////////////////////////////////////////////
    // SELECTED TAB
    ////////////////////////////////////////////////////////////

    var selectedIndex by remember {

        mutableStateOf(0)
    }

    ////////////////////////////////////////////////////////////
    // EDIT PROFILE STATE
    ////////////////////////////////////////////////////////////

    var showEditProfile by remember {

        mutableStateOf(false)
    }

    ////////////////////////////////////////////////////////////
    // VIEWMODEL
    ////////////////////////////////////////////////////////////

    val artisanViewModel: ArtisanViewModel = viewModel()

    ////////////////////////////////////////////////////////////
    // USER UID
    ////////////////////////////////////////////////////////////

    val uid = UserSession.userUid ?: ""

    ////////////////////////////////////////////////////////////
    // LOAD DASHBOARD
    ////////////////////////////////////////////////////////////

    LaunchedEffect(Unit) {

        if (uid.isNotEmpty()) {

            artisanViewModel.loadDashboard(uid)
        }
    }

    ////////////////////////////////////////////////////////////
    // MAIN SCAFFOLD
    ////////////////////////////////////////////////////////////

    Scaffold(

        ////////////////////////////////////////////////////////
        // BOTTOM NAVIGATION
        ////////////////////////////////////////////////////////

        bottomBar = {

            NavigationBar(

                containerColor = BackgroundDark

            ) {

                ////////////////////////////////////////////////////
                // DASHBOARD
                ////////////////////////////////////////////////////

                NavigationBarItem(

                    selected = selectedIndex == 0,

                    onClick = {

                        selectedIndex = 0

                        showEditProfile = false
                    },

                    icon = {

                        Icon(
                            Icons.Default.Home,
                            contentDescription = null
                        )
                    },

                    label = {

                        Text(
                            text = "Dashboard",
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

                ////////////////////////////////////////////////////
                // WORKSHOPS
                ////////////////////////////////////////////////////

                NavigationBarItem(

                    selected = selectedIndex == 1,

                    onClick = {

                        selectedIndex = 1

                        showEditProfile = false
                    },

                    icon = {

                        Icon(
                            Icons.Default.Event,
                            contentDescription = null
                        )
                    },

                    label = {

                        Text(
                            text = "Workshops",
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

                ////////////////////////////////////////////////////
                // PRODUCTS
                ////////////////////////////////////////////////////

                NavigationBarItem(

                    selected = selectedIndex == 2,

                    onClick = {

                        selectedIndex = 2

                        showEditProfile = false
                    },

                    icon = {

                        Icon(
                            Icons.Default.Store,
                            contentDescription = null
                        )
                    },

                    label = {

                        Text(
                            text = "Products",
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

                ////////////////////////////////////////////////////
                // PROFILE
                ////////////////////////////////////////////////////

                NavigationBarItem(

                    selected = selectedIndex == 3,

                    onClick = {

                        selectedIndex = 3
                    },

                    icon = {

                        Icon(
                            Icons.Default.Person,
                            contentDescription = null
                        )
                    },

                    label = {

                        Text(
                            text = "Profile",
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

        ////////////////////////////////////////////////////////////
        // SCREEN SWITCHING
        ////////////////////////////////////////////////////////////

        when (selectedIndex) {

            ////////////////////////////////////////////////////////
            // DASHBOARD
            ////////////////////////////////////////////////////////

            0 -> {

                ArtisanDashboardScreen(

                    padding = padding,

                    artisanViewModel = artisanViewModel,

                    uid = uid
                )
            }

            ////////////////////////////////////////////////////////
            // WORKSHOPS
            ////////////////////////////////////////////////////////

            1 -> {

                ArtisanWorkshopScreen(

                    padding = padding
                )
            }

            ////////////////////////////////////////////////////////
            // PRODUCTS
            ////////////////////////////////////////////////////////

            2 -> {

                ArtisanProductsScreen(

                    padding = padding
                )
            }

            ////////////////////////////////////////////////////////
            // PROFILE
            ////////////////////////////////////////////////////////

            3 -> {

                ////////////////////////////////////////////////////
                // EDIT PROFILE SCREEN
                ////////////////////////////////////////////////////

                if (showEditProfile) {

                    CreateArtisanProfileScreen(

                        existingArtisan =
                            artisanViewModel.artisan.collectAsState().value,

                        onProfileCreated = {

                            showEditProfile = false

                            artisanViewModel.loadDashboard(uid)
                        }
                    )

                } else {

                    ////////////////////////////////////////////////////
                    // PROFILE SCREEN
                    ////////////////////////////////////////////////////

                    ArtisanProfileScreen(

                        padding = padding,

                        viewModel = artisanViewModel,

                        //////////////////////////////////////////////////
                        // EDIT PROFILE
                        //////////////////////////////////////////////////

                        onEditProfile = {

                            showEditProfile = true
                        },

                        //////////////////////////////////////////////////
                        // WORKSHOPS
                        //////////////////////////////////////////////////

                        onWorkshopsClick = {

                            selectedIndex = 1
                        },

                        //////////////////////////////////////////////////
                        // PRODUCTS
                        //////////////////////////////////////////////////

                        onProductsClick = {

                            selectedIndex = 2
                        },

                        //////////////////////////////////////////////////
                        // REGISTRATIONS
                        //////////////////////////////////////////////////

                        onRegistrationsClick = {

                        },

                        //////////////////////////////////////////////////
                        // ORDERS
                        //////////////////////////////////////////////////

                        onOrdersClick = {

                        },

                        //////////////////////////////////////////////////
// SETTINGS
//////////////////////////////////////////////////

                        onSettingsClick = {

                        },

//////////////////////////////////////////////////
// LOGOUT
//////////////////////////////////////////////////

                        onLogout = {

                            //////////////////////////////////////////////////
                            // GO TO LOGIN SCREEN
                            //////////////////////////////////////////////////

                            navController.navigate("login") {

                                popUpTo(
                                    navController.graph.startDestinationId
                                ) {

                                    inclusive = true
                                }

                                launchSingleTop = true
                            }
                        }
                    )
                }
            }
        }
    }
}
