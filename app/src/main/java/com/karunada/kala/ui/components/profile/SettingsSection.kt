package com.karunada.kala.ui.components.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.WorkspacePremium

import androidx.compose.material3.Icon
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.karunada.kala.ui.theme.GoldPrimary

@Composable
fun SettingsSection(

    onPersonalInfoClick: () -> Unit = {},

    onAlertsClick: () -> Unit = {},

    onMembershipClick: () -> Unit = {},

    onSupportClick: () -> Unit = {}
) {

    Column(

        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
    ) {

        ////////////////////////////////////////////////////////
        // TITLE
        ////////////////////////////////////////////////////////

        Text(

            text = "ACCOUNT SETTINGS",

            color = Color(0xFFA58B84),

            fontSize = 11.sp,

            letterSpacing = 3.sp,

            fontWeight = FontWeight.Bold,

            fontFamily = FontFamily.Default
        )

        Spacer(
            modifier = Modifier.height(22.dp)
        )

        ////////////////////////////////////////////////////////
        // PERSONAL INFO
        ////////////////////////////////////////////////////////

        SettingsItem(

            icon = {

                Icon(

                    imageVector =
                        Icons.Default.Person,

                    contentDescription = null,

                    tint = GoldPrimary
                )
            },

            title = "Personal Information",

            onClick = onPersonalInfoClick
        )

        ////////////////////////////////////////////////////////
        // ALERTS
        ////////////////////////////////////////////////////////

        SettingsItem(

            icon = {

                Icon(

                    imageVector =
                        Icons.Default.Notifications,

                    contentDescription = null,

                    tint = GoldPrimary
                )
            },

            title = "Cultural Alerts",

            onClick = onAlertsClick
        )

        ////////////////////////////////////////////////////////
        // MEMBERSHIP
        ////////////////////////////////////////////////////////

        SettingsItem(

            icon = {

                Icon(

                    imageVector =
                        Icons.Default.WorkspacePremium,

                    contentDescription = null,

                    tint = GoldPrimary
                )
            },

            title = "Membership Status",

            onClick = onMembershipClick
        )

        ////////////////////////////////////////////////////////
        // SUPPORT
        ////////////////////////////////////////////////////////

        SettingsItem(

            icon = {

                Icon(

                    imageVector =
                        Icons.Default.Help,

                    contentDescription = null,

                    tint = GoldPrimary
                )
            },

            title = "Support & Feedback",

            onClick = onSupportClick
        )
    }
}

@Composable
fun SettingsItem(

    icon: @Composable () -> Unit,

    title: String,

    onClick: () -> Unit
) {

    Row(

        modifier = Modifier
            .fillMaxWidth()
            .background(

                Color.Transparent,

                RoundedCornerShape(12.dp)
            )
            .clickable {

                onClick()
            }
            .padding(vertical = 22.dp),

        verticalAlignment =
            Alignment.CenterVertically
    ) {

        icon()

        Spacer(
            modifier = Modifier.width(18.dp)
        )

        Text(

            text = title,

            color = Color.White.copy(alpha = 0.92f),

            fontSize = 16.sp,

            fontFamily = FontFamily.Default,

            modifier = Modifier.weight(1f)
        )

        Icon(

            imageVector =
                Icons.AutoMirrored.Filled.ArrowForwardIos,

            contentDescription = null,

            tint = Color(0xFFA58B84),

            modifier = Modifier.size(16.dp)
        )
    }
}