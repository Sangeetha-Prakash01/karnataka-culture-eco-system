package com.karunada.kala.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.google.firebase.auth.FirebaseAuth

// ✅ Import ALL screens properly
import com.karunada.kala.presentation.screens.*

import com.karunada.kala.presentation.viewmodel.MainViewModel
import androidx.compose.material3.Text

@Composable
fun NavGraph() {

    val navController = rememberNavController()
    val viewModel: MainViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "landing"
    ) {

        /* ================= LANDING ================= */

        composable("landing") {

            LandingScreen(

                onEnterClick = {

                    // 🔥 NOW GO TO USER TYPE SCREEN
                    navController.navigate("user_type") {

                        popUpTo("landing") {
                            inclusive = false
                        }

                        launchSingleTop = true
                    }
                }
            )
        }

        /* ================= USER TYPE ================= */

        /* ================= USER TYPE ================= */

        composable("user_type") {

            UserTypeSelectionScreen(

                onContinue = {

                    // 🔥 ALWAYS GO TO LOG IN FIRST

                    navController.navigate("login") {

                        popUpTo("user_type") {
                            inclusive = true
                        }

                        launchSingleTop = true
                    }
                }
            )
        }

        /* ================= LOGIN ================= */

        composable("login") {

            LoginScreen(

                onLoginSuccess = {

                    navController.navigate("main") {

                        popUpTo("login") {
                            inclusive = true
                        }

                        launchSingleTop = true
                    }
                },

                onNavigateToSignup = {

                    navController.navigate("signup")
                },

                onNavigateToForgot = {

                    navController.navigate("forgot")
                },

                onBack = {

                    navController.navigate("user_type") {

                        popUpTo("login") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        /* ================= SIGNUP ================= */

        composable("signup") {

            SignUpScreen(

                onBack = {
                    navController.popBackStack()
                },

                onNavigateToLogin = {

                    // 🔥 CLOSE SIGNUP SCREEN
                    // 🔥 RETURN TO PREVIOUS LOGIN SCREEN

                    navController.popBackStack()
                }
            )
        }

        /* ================= FORGOT ================= */

        composable("forgot") {

            ForgotPasswordScreen(

                onBack = {
                    navController.popBackStack()
                }
            )
        }

        /* ================= MAIN ================= */

        composable("main") {

            MainScreen(

                onNavigateToDetail = { artId: String ->

                    navController.navigate("art_detail/$artId")
                },

                onNavigateToEvents = {

                    navController.navigate("events")
                },

                onNavigateToFavorites = {

                    navController.navigate("favorites")
                },

                onLogout = {

                    FirebaseAuth.getInstance().signOut()

                    navController.navigate("login") {

                        popUpTo("main") {
                            inclusive = true
                        }

                        launchSingleTop = true
                    }
                }
            )
        }

        /* ================= DETAIL ================= */

        composable("art_detail/{artId}") { backStackEntry ->

            val artId = backStackEntry.arguments?.getString("artId") ?: ""

            ArtDetailScreen(

                artId = artId,
                viewModel = viewModel,

                onBack = {
                    navController.popBackStack()
                }
            )
        }

        /* ================= EVENTS ================= */

        composable("events") {

            EventsScreen(viewModel = viewModel)
        }

        /* ================= FAVORITES ================= */

        composable("favorites") {

            FavoritesScreen(

                viewModel = viewModel,

                onNavigateToDetail = { artId: String ->

                    navController.navigate("art_detail/$artId")
                }
            )
        }
    }
}
