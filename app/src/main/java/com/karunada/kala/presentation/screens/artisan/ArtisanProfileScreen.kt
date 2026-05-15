package com.karunada.kala.presentation.screens.artisan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material.icons.outlined.Workspaces

import androidx.compose.material3.*

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.google.firebase.auth.FirebaseAuth
import com.karunada.kala.data.UserSession

import com.karunada.kala.presentation.viewmodel.ArtisanViewModel

import com.karunada.kala.ui.components.artisan.profile.AboutArtistSection
import com.karunada.kala.ui.components.artisan.profile.ProfileHeroCard
import com.karunada.kala.ui.components.home.HomeTopBar
import androidx.compose.material.icons.outlined.Logout



@Composable
fun ArtisanProfileScreen(

    padding: PaddingValues,

    viewModel: ArtisanViewModel,

    onEditProfile: () -> Unit,

    onWorkshopsClick: () -> Unit,

    onProductsClick: () -> Unit,

    onRegistrationsClick: () -> Unit,

    onOrdersClick: () -> Unit,

    onSettingsClick: () -> Unit,
    onLogout: () -> Unit

) {

    ////////////////////////////////////////////////////////////
    // STATE
    ////////////////////////////////////////////////////////////

    val artisan by viewModel.artisan.collectAsStateWithLifecycle()

    ////////////////////////////////////////////////////////////
    // MAIN UI
    ////////////////////////////////////////////////////////////

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(

                Brush.verticalGradient(

                    colors = listOf(

                        Color(0xFF120504),

                        Color(0xFF090201)
                    )
                )
            )
            .padding(padding)
    ) {

        ////////////////////////////////////////////////////////
        // TOP BAR
        ////////////////////////////////////////////////////////

        HomeTopBar()

        ////////////////////////////////////////////////////////
        // CONTENT
        ////////////////////////////////////////////////////////

        Column(

            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(
                    rememberScrollState()
                )
                .padding(horizontal = 18.dp)
        ) {

            Spacer(modifier = Modifier.height(18.dp))

            ////////////////////////////////////////////////////
            // HERO SECTION
            ////////////////////////////////////////////////////

            ProfileHeroCard(

                artisan = artisan,

                onEditClick = onEditProfile
            )

            Spacer(modifier = Modifier.height(24.dp))

            ////////////////////////////////////////////////////
            // ABOUT SECTION
            ////////////////////////////////////////////////////

            AboutArtistSection(

                bio = artisan.bio
            )

            Spacer(modifier = Modifier.height(34.dp))

            ////////////////////////////////////////////////////
            // SECTION TITLE
            ////////////////////////////////////////////////////

            Text(

                text = "Management",

                color = Color.White,

                fontSize = 30.sp,

                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(24.dp))

            ////////////////////////////////////////////////////
            // MANAGEMENT CARDS
            ////////////////////////////////////////////////////

            LuxuryManagementCard(

                title = "My Workshops",

                subtitle = "Manage your cultural sessions",

                icon = Icons.Outlined.Workspaces,

                onClick = onWorkshopsClick
            )

            Spacer(modifier = Modifier.height(18.dp))

            LuxuryManagementCard(

                title = "My Products",

                subtitle = "Showcase handmade creations",

                icon = Icons.Outlined.Storefront,

                onClick = onProductsClick
            )

            Spacer(modifier = Modifier.height(18.dp))

            LuxuryManagementCard(

                title = "Registrations",

                subtitle = "Track workshop participants",

                icon = Icons.Outlined.Inventory2,

                onClick = onRegistrationsClick
            )

            Spacer(modifier = Modifier.height(18.dp))

            LuxuryManagementCard(

                title = "Orders",

                subtitle = "Manage customer purchases",

                icon = Icons.Outlined.ShoppingCart,

                onClick = onOrdersClick
            )

            Spacer(modifier = Modifier.height(18.dp))

            LuxuryManagementCard(

                title = "Settings",

                subtitle = "Personalize artisan account",

                icon = Icons.Outlined.Settings,

                onClick = onSettingsClick
            )
            Spacer(modifier = Modifier.height(18.dp))

            LuxuryManagementCard(

                title = "Logout",

                subtitle = "Securely sign out from artisan account",

                icon = Icons.Outlined.Logout,

                onClick = {

                    ////////////////////////////////////////////////////////
                    // FIREBASE LOGOUT
                    ////////////////////////////////////////////////////////

                    FirebaseAuth
                        .getInstance()
                        .signOut()

                    ////////////////////////////////////////////////////////
                    // CLEAR SESSION
                    ////////////////////////////////////////////////////////

                    UserSession.userUid = ""

                    UserSession.selectedRole = ""

                    ////////////////////////////////////////////////////////
                    // NAVIGATE LOGIN
                    ////////////////////////////////////////////////////////

                    onLogout()
                }
            )

            Spacer(modifier = Modifier.height(120.dp))
        }
    }
}

@Composable
fun LuxuryManagementCard(

    title: String,

    subtitle: String,

    icon: androidx.compose.ui.graphics.vector.ImageVector,

    onClick: () -> Unit

) {

    Card(

        onClick = onClick,

        modifier = Modifier.fillMaxWidth(),

        shape = MaterialTheme.shapes.extraLarge,

        colors = CardDefaults.cardColors(

            containerColor = Color(0xFF170706)
        ),

        border = ButtonDefaults.outlinedButtonBorder.copy(

            brush = Brush.horizontalGradient(

                listOf(

                    Color(0x22D4A017),

                    Color.Transparent
                )
            )
        )
    ) {

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 22.dp,
                    vertical = 24.dp
                ),

            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Row {

                Icon(

                    imageVector = icon,

                    contentDescription = null,

                    tint = Color(0xFFD4A017),

                    modifier = Modifier.size(28.dp)
                )

                Spacer(modifier = Modifier.width(18.dp))

                Column {

                    Text(

                        text = title,

                        color = Color.White,

                        fontSize = 20.sp,

                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(

                        text = subtitle,

                        color = Color(0xFFBDBDBD),

                        fontSize = 13.sp
                    )
                }
            }

            Text(

                text = "›",

                color = Color(0xFFD4A017),

                fontSize = 28.sp
            )
        }
    }
}
