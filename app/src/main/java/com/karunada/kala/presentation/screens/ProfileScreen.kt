package com.karunada.kala.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.lazy.LazyColumn

import androidx.compose.runtime.*

import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.unit.dp

import com.karunada.kala.ui.components.profile.EditProfileDialog
import com.karunada.kala.ui.components.profile.LogoutSection
import com.karunada.kala.ui.components.profile.ProfileHeroSection
import com.karunada.kala.ui.components.profile.SettingsSection

@Composable
fun ProfileScreen(

    onLogout: () -> Unit
) {

    ////////////////////////////////////////////////////////////
    // EDIT DIALOG
    ////////////////////////////////////////////////////////////

    var showEditDialog by remember {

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

                        Color.Black,
                        Color(0xFF0D0908),
                        Color(0xFF160C09)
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

                top = 18.dp,
                bottom = 120.dp
            )
        ) {

            ////////////////////////////////////////////////////
            // PROFILE HERO
            ////////////////////////////////////////////////////

            item {

                ProfileHeroSection(

                    onEditClick = {

                        showEditDialog = true
                    }
                )
            }

            ////////////////////////////////////////////////////
            // SETTINGS
            ////////////////////////////////////////////////////

            item {

                Spacer(
                    modifier = Modifier.height(54.dp)
                )

                SettingsSection(

                    onPersonalInfoClick = {

                        showEditDialog = true
                    },

                    onAlertsClick = {

                    },

                    onMembershipClick = {

                    },

                    onSupportClick = {

                    }
                )
            }

            ////////////////////////////////////////////////////
            // LOGOUT
            ////////////////////////////////////////////////////

            item {

                Spacer(
                    modifier = Modifier.height(26.dp)
                )

                LogoutSection(

                    onLogout = onLogout
                )

                Spacer(
                    modifier = Modifier.height(40.dp)
                )
            }
        }

        ////////////////////////////////////////////////////////
        // EDIT PROFILE DIALOG
        ////////////////////////////////////////////////////////

        if (showEditDialog) {

            EditProfileDialog(

                onDismiss = {

                    showEditDialog = false
                }
            )
        }
    }
}