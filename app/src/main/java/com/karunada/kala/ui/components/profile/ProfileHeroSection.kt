package com.karunada.kala.ui.components.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.shape.CircleShape

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit

import androidx.compose.material3.Icon
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.draw.clip

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.layout.ContentScale

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import coil.compose.AsyncImage

import com.karunada.kala.data.UserSession

import com.karunada.kala.ui.theme.GoldPrimary
import com.karunada.kala.ui.theme.Playfair

@Composable
fun ProfileHeroSection(

    onEditClick: () -> Unit = {}

) {

    ////////////////////////////////////////////////////////////
    // USER DATA
    ////////////////////////////////////////////////////////////

    val userName =

        UserSession.userName.ifEmpty {

            "Kala User"
        }

    val userEmail =

        UserSession.userEmail.ifEmpty {

            "visitor@karunadakala.com"
        }

    val profileImage =

        UserSession.profileImage.ifEmpty {

            "https://i.imgur.com/4Qy0P9Y.png"
        }

    ////////////////////////////////////////////////////////////
    // UI
    ////////////////////////////////////////////////////////////

    Column(

        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp),

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        ////////////////////////////////////////////////////////
        // COVER SECTION
        ////////////////////////////////////////////////////////

        Box(

            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
        ) {

            ////////////////////////////////////////////////////
            // COVER IMAGE
            ////////////////////////////////////////////////////

            AsyncImage(

                model =
                    "https://images.unsplash.com/photo-1518998053901-5348d3961a04",

                contentDescription = null,

                modifier = Modifier.fillMaxSize(),

                contentScale = ContentScale.Crop
            )

            ////////////////////////////////////////////////////
            // OVERLAY
            ////////////////////////////////////////////////////

            Box(

                modifier = Modifier
                    .fillMaxSize()
                    .background(

                        Brush.verticalGradient(

                            colors = listOf(

                                Color.Transparent,

                                Color(0xCC140604)
                            )
                        )
                    )
            )

            ////////////////////////////////////////////////////
            // EDIT COVER
            ////////////////////////////////////////////////////

            Box(

                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(18.dp)
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(

                        Color(0xCC1B110E)
                    )
                    .clickable {

                        onEditClick()
                    },

                contentAlignment =
                    Alignment.Center
            ) {

                Icon(

                    imageVector =
                        Icons.Default.Edit,

                    contentDescription = null,

                    tint = Color.White,

                    modifier = Modifier.size(18.dp)
                )
            }
        }

        ////////////////////////////////////////////////////////
        // PROFILE IMAGE
        ////////////////////////////////////////////////////////

        Box(

            modifier = Modifier
                .offset(y = (-58).dp)
        ) {

            Box(

                modifier = Modifier
                    .size(132.dp)
                    .clip(CircleShape)
                    .border(

                        width = 1.8.dp,

                        color =
                            GoldPrimary.copy(
                                alpha = 0.32f
                            ),

                        shape = CircleShape
                    )
                    .padding(5.dp)
            ) {

                AsyncImage(

                    model = profileImage,

                    contentDescription = null,

                    contentScale =
                        ContentScale.Crop,

                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                )
            }

            ////////////////////////////////////////////////////
            // EDIT BUTTON
            ////////////////////////////////////////////////////

            Box(

                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = (-2).dp, y = (-2).dp)
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFC65D3B))
                    .clickable {

                        onEditClick()
                    },

                contentAlignment =
                    Alignment.Center
            ) {

                Icon(

                    imageVector =
                        Icons.Default.Edit,

                    contentDescription = null,

                    tint = Color.White,

                    modifier = Modifier.size(16.dp)
                )
            }
        }

        ////////////////////////////////////////////////////////
        // NAME
        ////////////////////////////////////////////////////////

        Text(

            text = userName,

            color = GoldPrimary,

            fontFamily = Playfair,

            fontSize = 34.sp,

            fontWeight = FontWeight.Medium
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        ////////////////////////////////////////////////////////
        // ROLE
        ////////////////////////////////////////////////////////

        Text(

            text =
                UserSession.selectedRole.uppercase(),

            color = Color(0xFFA58B84),

            fontSize = 11.sp,

            fontFamily = FontFamily.Default,

            fontWeight = FontWeight.SemiBold,

            letterSpacing = 3.sp
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        ////////////////////////////////////////////////////////
        // EMAIL
        ////////////////////////////////////////////////////////

        Text(

            text = userEmail,

            color = Color(0xFFD6CDC8),

            fontSize = 14.sp,

            lineHeight = 24.sp,

            modifier = Modifier
                .padding(horizontal = 30.dp)
        )
    }
}