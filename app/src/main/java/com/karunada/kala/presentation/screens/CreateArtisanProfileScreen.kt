package com.karunada.kala.presentation.screens

import android.net.Uri

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt

import androidx.compose.material3.*

import androidx.compose.runtime.*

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

import com.karunada.kala.data.UserSession

import com.karunada.kala.domain.model.Artisan

import com.karunada.kala.presentation.viewmodel.ArtisanViewModel

import com.karunada.kala.ui.theme.BackgroundDark
import com.karunada.kala.ui.theme.BackgroundDeep
import com.karunada.kala.ui.theme.GoldPrimary

@Composable
fun CreateArtisanProfileScreen(

    existingArtisan: Artisan? = null,

    onProfileCreated: () -> Unit

) {

    ////////////////////////////////////////////////////////////
    // VIEWMODEL
    ////////////////////////////////////////////////////////////

    val viewModel = remember {

        ArtisanViewModel()
    }

    ////////////////////////////////////////////////////////////
    // STATES
    ////////////////////////////////////////////////////////////

    val loading by
    viewModel.loading.collectAsState()

    val error by
    viewModel.error.collectAsState()

    ////////////////////////////////////////////////////////////
    // FORM STATES
    ////////////////////////////////////////////////////////////

    var name by remember {

        mutableStateOf(
            existingArtisan?.name ?: ""
        )
    }

    var artForm by remember {

        mutableStateOf(
            existingArtisan?.artForm ?: ""
        )
    }

    var description by remember {

        mutableStateOf(
            existingArtisan?.bio ?: ""
        )
    }

    var phone by remember {

        mutableStateOf(
            existingArtisan?.phone ?: ""
        )
    }

    var village by remember {

        mutableStateOf(
            existingArtisan?.location ?: ""
        )
    }

    var workshopAvailable by remember {

        mutableStateOf(false)
    }

    ////////////////////////////////////////////////////////////
    // IMAGE URL STATES
    ////////////////////////////////////////////////////////////

    var profileImageUrl by remember {

        mutableStateOf(
            existingArtisan?.profileImage ?: ""
        )
    }

    var coverImageUrl by remember {

        mutableStateOf(
            existingArtisan?.coverImage ?: ""
        )
    }

    ////////////////////////////////////////////////////////////
    // SYNC EXISTING ARTISAN
    ////////////////////////////////////////////////////////////

    LaunchedEffect(existingArtisan) {

        existingArtisan?.let {

            name = it.name

            artForm = it.artForm

            description = it.bio

            phone = it.phone

            village = it.location

            profileImageUrl =
                it.profileImage

            coverImageUrl =
                it.coverImage
        }
    }

    ////////////////////////////////////////////////////////////
    // IMAGE PICKERS
    ////////////////////////////////////////////////////////////

    var profileImageUri by remember {

        mutableStateOf<Uri?>(null)
    }

    var coverImageUri by remember {

        mutableStateOf<Uri?>(null)
    }

    ////////////////////////////////////////////////////////////
    // PROFILE PICKER
    ////////////////////////////////////////////////////////////

    val profileLauncher =
        rememberLauncherForActivityResult(

            contract =
                ActivityResultContracts.GetContent()

        ) {

            profileImageUri = it
        }

    ////////////////////////////////////////////////////////////
    // COVER PICKER
    ////////////////////////////////////////////////////////////

    val coverLauncher =
        rememberLauncherForActivityResult(

            contract =
                ActivityResultContracts.GetContent()

        ) {

            coverImageUri = it
        }

    ////////////////////////////////////////////////////////////
    // MAIN UI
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

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        ////////////////////////////////////////////////////////////
        // TITLE
        ////////////////////////////////////////////////////////////

        Text(

            text = if (

                existingArtisan != null

            ) {

                "Edit Artisan Profile"

            } else {

                "Create Artisan Profile"
            },

            color = Color.White,

            fontSize = 32.sp,

            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(

            text =
                "Showcase your Karnataka heritage art to the world.",

            color = Color(0xFFD0C2B6),

            fontSize = 14.sp
        )

        Spacer(
            modifier = Modifier.height(30.dp)
        )

        ////////////////////////////////////////////////////////////
        // COVER IMAGE
        ////////////////////////////////////////////////////////////

        Box(

            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .clip(RoundedCornerShape(34.dp))
                .background(
                    Color(0xFF1D0A07)
                )
                .clickable {

                    coverLauncher.launch("image/*")
                }
        ) {

            ////////////////////////////////////////////////////////
            // COVER IMAGE
            ////////////////////////////////////////////////////////

            if (coverImageUri != null) {

                AsyncImage(

                    model = coverImageUri,

                    contentDescription = null,

                    modifier = Modifier.fillMaxSize(),

                    contentScale = ContentScale.Crop
                )

            } else if (

                coverImageUrl.isNotEmpty()

            ) {

                AsyncImage(

                    model = coverImageUrl,

                    contentDescription = null,

                    modifier = Modifier.fillMaxSize(),

                    contentScale = ContentScale.Crop
                )
            }

            ////////////////////////////////////////////////////////
            // OVERLAY
            ////////////////////////////////////////////////////////

            Box(

                modifier = Modifier
                    .fillMaxSize()
                    .background(

                        Color.Black.copy(
                            alpha = 0.35f
                        )
                    )
            )

            ////////////////////////////////////////////////////////
            // ICON
            ////////////////////////////////////////////////////////

            Icon(

                imageVector =
                    Icons.Default.CameraAlt,

                contentDescription = null,

                tint = GoldPrimary,

                modifier = Modifier
                    .align(Alignment.Center)
                    .size(42.dp)
            )
        }

        Spacer(
            modifier = Modifier.height(22.dp)
        )

        ////////////////////////////////////////////////////////////
        // PROFILE IMAGE
        ////////////////////////////////////////////////////////////

        Box(

            modifier = Modifier.fillMaxWidth(),

            contentAlignment =
                Alignment.Center
        ) {

            Box(

                modifier = Modifier
                    .size(132.dp)
                    .clip(CircleShape)
                    .background(
                        Color(0xFF24110C)
                    )
                    .clickable {

                        profileLauncher.launch(
                            "image/*"
                        )
                    },

                contentAlignment =
                    Alignment.Center
            ) {

                ////////////////////////////////////////////////////
                // PROFILE IMAGE
                ////////////////////////////////////////////////////

                if (profileImageUri != null) {

                    AsyncImage(

                        model = profileImageUri,

                        contentDescription = null,

                        modifier = Modifier.fillMaxSize(),

                        contentScale = ContentScale.Crop
                    )

                } else if (

                    profileImageUrl.isNotEmpty()

                ) {

                    AsyncImage(

                        model = profileImageUrl,

                        contentDescription = null,

                        modifier = Modifier.fillMaxSize(),

                        contentScale = ContentScale.Crop
                    )

                } else {

                    Icon(

                        imageVector =
                            Icons.Default.CameraAlt,

                        contentDescription = null,

                        tint = GoldPrimary,

                        modifier = Modifier.size(40.dp)
                    )
                }
            }
        }

        Spacer(
            modifier = Modifier.height(34.dp)
        )

        ////////////////////////////////////////////////////////////
        // INPUTS
        ////////////////////////////////////////////////////////////

        ArtisanField(

            value = name,

            onValueChange = {

                name = it
            },

            label = "Full Name"
        )

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        ArtisanField(

            value = artForm,

            onValueChange = {

                artForm = it
            },

            label = "Art Form"
        )

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        ArtisanField(

            value = village,

            onValueChange = {

                village = it
            },

            label = "Village / City"
        )

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        ArtisanField(

            value = phone,

            onValueChange = {

                phone = it
            },

            label = "Phone Number"
        )

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        ArtisanField(

            value = description,

            onValueChange = {

                description = it
            },

            label = "About Your Art",

            singleLine = false,

            height = 140.dp
        )

        Spacer(
            modifier = Modifier.height(22.dp)
        )

        ////////////////////////////////////////////////////////////
        // PROFILE URL
        ////////////////////////////////////////////////////////////

        ArtisanField(

            value = profileImageUrl,

            onValueChange = {

                profileImageUrl = it
            },

            label = "Profile Image URL"
        )

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        ////////////////////////////////////////////////////////////
        // COVER URL
        ////////////////////////////////////////////////////////////

        ArtisanField(

            value = coverImageUrl,

            onValueChange = {

                coverImageUrl = it
            },

            label = "Cover Image URL"
        )

        Spacer(
            modifier = Modifier.height(28.dp)
        )

        ////////////////////////////////////////////////////////////
        // WORKSHOP
        ////////////////////////////////////////////////////////////

        Card(

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(24.dp),

            colors = CardDefaults.cardColors(

                containerColor =
                    Color(0xFF24110C)
            )
        ) {

            Row(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),

                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Column {

                    Text(

                        text = "Workshop Available",

                        color = Color.White,

                        fontSize = 16.sp,

                        fontWeight =
                            FontWeight.SemiBold
                    )

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Text(

                        text =
                            "Enable if you conduct workshops",

                        color = Color(0xFFB7AAA0),

                        fontSize = 12.sp
                    )
                }

                Spacer(
                    modifier = Modifier.weight(1f)
                )

                Switch(

                    checked = workshopAvailable,

                    onCheckedChange = {

                        workshopAvailable = it
                    },

                    colors = SwitchDefaults.colors(

                        checkedThumbColor =
                            GoldPrimary
                    )
                )
            }
        }

        Spacer(
            modifier = Modifier.height(30.dp)
        )

        ////////////////////////////////////////////////////////////
        // ERROR
        ////////////////////////////////////////////////////////////

        if (error.isNotEmpty()) {

            Text(

                text = error,

                color = Color.Red
            )

            Spacer(
                modifier = Modifier.height(18.dp)
            )
        }

        ////////////////////////////////////////////////////////////
        // BUTTON
        ////////////////////////////////////////////////////////////

        Button(

            onClick = {

                val artisan = Artisan(

                    uid = UserSession.userUid,

                    name = name,

                    artForm = artForm,

                    bio = description,

                    phone = phone,

                    location = village,

                    profileImage = if (

                        profileImageUrl.isNotEmpty()

                    ) {

                        profileImageUrl

                    } else {

                        profileImageUri?.toString()
                            ?: ""
                    },

                    coverImage = if (

                        coverImageUrl.isNotEmpty()

                    ) {

                        coverImageUrl

                    } else {

                        coverImageUri?.toString()
                            ?: ""
                    },

                    profileProgress = 85
                )

                if (existingArtisan != null) {

                    viewModel.updateArtisanProfile(

                        artisan = artisan,

                        onSuccess = {

                            onProfileCreated()
                        }
                    )

                } else {

                    viewModel.createArtisanProfile(

                        artisan = artisan,

                        onSuccess = {

                            onProfileCreated()
                        }
                    )
                }
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(62.dp),

            shape = RoundedCornerShape(22.dp),

            colors = ButtonDefaults.buttonColors(

                containerColor = GoldPrimary
            )
        ) {

            if (loading) {

                CircularProgressIndicator(
                    color = Color.Black
                )

            } else {

                Text(

                    text = if (

                        existingArtisan != null

                    ) {

                        "Update Profile"

                    } else {

                        "Create Profile"
                    },

                    color = Color.Black,

                    fontSize = 17.sp,

                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(
            modifier = Modifier.height(80.dp)
        )
    }
}

////////////////////////////////////////////////////////////
// INPUT FIELD
////////////////////////////////////////////////////////////

@Composable
fun ArtisanField(

    value: String,

    onValueChange: (String) -> Unit,

    label: String,

    singleLine: Boolean = true,

    height: androidx.compose.ui.unit.Dp = 64.dp

) {

    OutlinedTextField(

        value = value,

        onValueChange = onValueChange,

        label = {

            Text(
                text = label
            )
        },

        modifier = Modifier
            .fillMaxWidth()
            .height(height),

        singleLine = singleLine,

        shape = RoundedCornerShape(20.dp),

        colors = OutlinedTextFieldDefaults.colors(

            focusedContainerColor =
                Color(0xFF241713),

            unfocusedContainerColor =
                Color(0xFF241713),

            focusedBorderColor =
                GoldPrimary,

            unfocusedBorderColor =
                Color(0x33FFFFFF),

            focusedTextColor =
                Color.White,

            unfocusedTextColor =
                Color.White,

            focusedLabelColor =
                GoldPrimary,

            unfocusedLabelColor =
                Color(0xFFD7C6B8)
        )
    )
}