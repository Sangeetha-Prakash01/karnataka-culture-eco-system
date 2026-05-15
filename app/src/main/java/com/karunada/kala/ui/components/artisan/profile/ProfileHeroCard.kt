package com.karunada.kala.ui.components.artisan.profile

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.ModeEdit

import androidx.compose.material3.*

import androidx.compose.runtime.Composable

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import coil.compose.AsyncImage

import com.karunada.kala.domain.model.Artisan

@Composable
fun ProfileHeroCard(

    artisan: Artisan,

    onEditClick: () -> Unit

) {

    Card(

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(28.dp),

        colors = CardDefaults.cardColors(

            containerColor = Color(0xFF140605)
        ),

        border = BorderStroke(

            1.dp,

            Color(0x33D4A017)
        )
    ) {

        ////////////////////////////////////////////////////////////
        // MAIN CONTAINER
        ////////////////////////////////////////////////////////////

        Box(

            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)

        ) {

            ////////////////////////////////////////////////////////////
            // COVER IMAGE
            ////////////////////////////////////////////////////////////

            AsyncImage(

                model = artisan.coverImage,

                contentDescription = null,

                modifier = Modifier.fillMaxSize(),

                contentScale = ContentScale.Crop
            )

            ////////////////////////////////////////////////////////////
            // DARK OVERLAY
            ////////////////////////////////////////////////////////////

            Box(

                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Color.Black.copy(alpha = 0.55f)
                    )
            )

            ////////////////////////////////////////////////////////////
            // CONTENT
            ////////////////////////////////////////////////////////////

            Column(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)

            ) {

                Spacer(modifier = Modifier.height(28.dp))

                ////////////////////////////////////////////////////////////
                // PROFILE ROW
                ////////////////////////////////////////////////////////////

                Row(

                    verticalAlignment = Alignment.CenterVertically

                ) {

                    ////////////////////////////////////////////////////////////
                    // PROFILE IMAGE
                    ////////////////////////////////////////////////////////////

                    AsyncImage(

                        model = artisan.profileImage,

                        contentDescription = artisan.name,

                        modifier = Modifier
                            .size(100.dp)
                            .clip(CircleShape)
                            .border(

                                2.dp,

                                Color(0xFFD4A017),

                                CircleShape
                            ),

                        contentScale = ContentScale.Crop
                    )

                    Spacer(modifier = Modifier.width(18.dp))

                    ////////////////////////////////////////////////////////////
                    // USER DETAILS
                    ////////////////////////////////////////////////////////////

                    Column(

                        modifier = Modifier.weight(1f)

                    ) {

                        ////////////////////////////////////////////////////////////
                        // NAME
                        ////////////////////////////////////////////////////////////

                        Text(

                            text = artisan.name,

                            color = Color.White,

                            fontSize = 26.sp,

                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        ////////////////////////////////////////////////////////////
                        // ART FORM
                        ////////////////////////////////////////////////////////////

                        Text(

                            text = artisan.artForm,

                            color = Color(0xFFD4A017),

                            fontSize = 16.sp,

                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        ////////////////////////////////////////////////////////////
                        // LOCATION
                        ////////////////////////////////////////////////////////////

                        Row(

                            verticalAlignment = Alignment.CenterVertically

                        ) {

                            Icon(

                                imageVector = Icons.Outlined.LocationOn,

                                contentDescription = null,

                                tint = Color(0xFFD4A017),

                                modifier = Modifier.size(18.dp)
                            )

                            Spacer(modifier = Modifier.width(6.dp))

                            Text(

                                text = artisan.location,

                                color = Color(0xFFE7E7E7),

                                fontSize = 13.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        ////////////////////////////////////////////////////////////
                        // PHONE
                        ////////////////////////////////////////////////////////////

                        Row(

                            verticalAlignment = Alignment.CenterVertically

                        ) {

                            Icon(

                                imageVector = Icons.Outlined.Call,

                                contentDescription = null,

                                tint = Color(0xFFD4A017),

                                modifier = Modifier.size(18.dp)
                            )

                            Spacer(modifier = Modifier.width(6.dp))

                            Text(

                                text = artisan.phone,

                                color = Color(0xFFE7E7E7),

                                fontSize = 13.sp
                            )
                        }
                    }
                }

                ////////////////////////////////////////////////////////////
                // PUSH BUTTON DOWN
                ////////////////////////////////////////////////////////////

                Spacer(modifier = Modifier.weight(1f))

                ////////////////////////////////////////////////////////////
                // EDIT BUTTON
                ////////////////////////////////////////////////////////////

                Button(

                    onClick = onEditClick,

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),

                    shape = RoundedCornerShape(18.dp),

                    border = BorderStroke(

                        1.dp,

                        Color(0xFFD4A017)
                    ),

                    colors = ButtonDefaults.buttonColors(

                        containerColor = Color.Transparent
                    )
                ) {

                    Icon(

                        imageVector = Icons.Outlined.ModeEdit,

                        contentDescription = null,

                        tint = Color(0xFFD4A017)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(

                        text = "Edit Profile",

                        color = Color(0xFFD4A017),

                        fontWeight = FontWeight.SemiBold,

                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}
/*package com.karunada.kala.ui.components.artisan.profile

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.ModeEdit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.karunada.kala.domain.model.Artisan

@Composable
fun ProfileHeroCard(
    artisan: Artisan,
    onEditClick: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF140605)
        ),
        border = BorderStroke(
            1.dp,
            Color(0x33D4A017)
        )
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF1C0806),
                            Color(0xFF120504)
                        )
                    )
                )
                .padding(20.dp)
        ) {

            Column {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    AsyncImage(
                        model = artisan.profileImage,
                        contentDescription = artisan.name,
                        modifier = Modifier
                            .size(92.dp)
                            .clip(CircleShape)
                            .border(
                                2.dp,
                                Color(0xFFD4A017),
                                CircleShape
                            ),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(modifier = Modifier.width(18.dp))

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {

                        Text(
                            text = artisan.name,
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = artisan.artForm,
                            color = Color(0xFFD4A017),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                imageVector = Icons.Outlined.LocationOn,
                                contentDescription = null,
                                tint = Color(0xFFD4A017),
                                modifier = Modifier.size(18.dp)
                            )

                            Spacer(modifier = Modifier.width(6.dp))

                            Text(
                                text = artisan.location,
                                color = Color(0xFFE0E0E0),
                                fontSize = 13.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                imageVector = Icons.Outlined.Call,
                                contentDescription = null,
                                tint = Color(0xFFD4A017),
                                modifier = Modifier.size(18.dp)
                            )

                            Spacer(modifier = Modifier.width(6.dp))

                            Text(
                                text = artisan.phone,
                                color = Color(0xFFE0E0E0),
                                fontSize = 13.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = onEditClick,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(
                        1.dp,
                        Color(0xFFD4A017)
                    ),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent
                    )
                ) {

                    Icon(
                        imageVector = Icons.Outlined.ModeEdit,
                        contentDescription = null,
                        tint = Color(0xFFD4A017)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "Edit Profile",
                        color = Color(0xFFD4A017),
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}
*/