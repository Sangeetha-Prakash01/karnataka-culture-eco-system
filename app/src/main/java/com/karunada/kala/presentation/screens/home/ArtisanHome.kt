package com.karunada.kala.presentation.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Store

import androidx.compose.material3.*

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import coil.compose.AsyncImage

import androidx.lifecycle.viewmodel.compose.viewModel

import com.karunada.kala.data.UserSession

import com.karunada.kala.presentation.viewmodel.ArtisanViewModel

import com.karunada.kala.ui.theme.BackgroundDark
import com.karunada.kala.ui.theme.BackgroundDeep
import com.karunada.kala.ui.theme.GoldPrimary

@Composable
fun ArtisanHome() {

    ////////////////////////////////////////////////////////////
    // VIEWMODEL
    ////////////////////////////////////////////////////////////

    val viewModel: ArtisanViewModel = viewModel()

    ////////////////////////////////////////////////////////////
    // STATES
    ////////////////////////////////////////////////////////////

    val artisan by viewModel.artisan.collectAsState()

    ////////////////////////////////////////////////////////////
    // LOAD DATA
    ////////////////////////////////////////////////////////////

    LaunchedEffect(Unit) {

        viewModel.loadDashboard(
            UserSession.userUid
        )
    }

    ////////////////////////////////////////////////////////////
    // UI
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
            .padding(20.dp)
    ) {

        Spacer(modifier = Modifier.height(18.dp))

        ////////////////////////////////////////////////////////
        // TITLE
        ////////////////////////////////////////////////////////

        Text(
            text = "Artisan Dashboard",
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(28.dp))

        ////////////////////////////////////////////////////////
        // PROFILE CARD
        ////////////////////////////////////////////////////////

        Card(
            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(24.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF241713)
            )
        ) {

            Column(
                modifier = Modifier.padding(22.dp)
            ) {

                ////////////////////////////////////////////////////
                // PROFILE IMAGE
                ////////////////////////////////////////////////////

                AsyncImage(
                    model = artisan.profileImage,
                    contentDescription = null,

                    modifier = Modifier
                        .size(90.dp)
                )

                Spacer(modifier = Modifier.height(18.dp))

                ////////////////////////////////////////////////////
                // NAME
                ////////////////////////////////////////////////////

                Text(
                    text = artisan.name,
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                ////////////////////////////////////////////////////
                // ART FORM
                ////////////////////////////////////////////////////

                Text(
                    text = artisan.artForm,
                    color = GoldPrimary,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                ////////////////////////////////////////////////////
                // BIO
                ////////////////////////////////////////////////////

                Text(
                    text = artisan.bio,
                    color = Color(0xFFD7C6B8),
                    fontSize = 14.sp,
                    lineHeight = 24.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                ////////////////////////////////////////////////////
                // LOCATION
                ////////////////////////////////////////////////////

                Text(
                    text = "📍 ${artisan.location}",
                    color = Color.White,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                ////////////////////////////////////////////////////
                // PHONE
                ////////////////////////////////////////////////////

                Text(
                    text = "📞 ${artisan.phone}",
                    color = Color.White,
                    fontSize = 14.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        ////////////////////////////////////////////////////////
        // QUICK ACTIONS
        ////////////////////////////////////////////////////////

        Text(
            text = "Quick Actions",
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        DashboardButton(
            title = "Create Workshop",
            icon = Icons.Default.Event
        )

        Spacer(modifier = Modifier.height(16.dp))

        DashboardButton(
            title = "Add Product",
            icon = Icons.Default.Store
        )

        Spacer(modifier = Modifier.height(16.dp))

        DashboardButton(
            title = "View Registrations",
            icon = Icons.Default.People
        )

        Spacer(modifier = Modifier.height(16.dp))

        DashboardButton(
            title = "Edit Profile",
            icon = Icons.Default.Add
        )

        Spacer(modifier = Modifier.height(120.dp))
    }
}

////////////////////////////////////////////////////////////
// DASHBOARD BUTTON
////////////////////////////////////////////////////////////

@Composable
fun DashboardButton(

    title: String,

    icon: androidx.compose.ui.graphics.vector.ImageVector

) {

    Button(
        onClick = { },

        modifier = Modifier
            .fillMaxWidth()
            .height(62.dp),

        shape = RoundedCornerShape(18.dp),

        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF2B1B16)
        )
    ) {

        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = GoldPrimary
        )

        Spacer(modifier = Modifier.width(14.dp))

        Text(
            text = title,
            color = Color.White,
            fontSize = 16.sp
        )
    }
}