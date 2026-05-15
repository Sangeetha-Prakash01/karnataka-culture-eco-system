package com.karunada.kala.ui.components.artisan.workshop

import android.net.Uri

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.rememberScrollState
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

import androidx.compose.ui.window.Dialog

import coil.compose.AsyncImage

import com.karunada.kala.data.UserSession
import com.karunada.kala.domain.model.Workshop

import com.karunada.kala.ui.theme.GoldPrimary

@Composable
fun CreateWorkshopDialog(

    existingWorkshop: Workshop? = null,

    onDismiss: () -> Unit,

    onCreateWorkshop: (Workshop) -> Unit

) {

    ////////////////////////////////////////////////////////////
    // STATES
    ////////////////////////////////////////////////////////////

    var title by remember {

        mutableStateOf(
            existingWorkshop?.title ?: ""
        )
    }

    var mentor by remember {

        mutableStateOf(
            existingWorkshop?.mentor ?: ""
        )
    }

    var description by remember {

        mutableStateOf(
            existingWorkshop?.description ?: ""
        )
    }

    var imageUrl by remember {

        mutableStateOf(
            existingWorkshop?.imageUrl ?: ""
        )
    }

    var date by remember {

        mutableStateOf(
            existingWorkshop?.date ?: ""
        )
    }

    var location by remember {

        mutableStateOf(
            existingWorkshop?.location ?: ""
        )
    }

    var category by remember {

        mutableStateOf(
            existingWorkshop?.category ?: ""
        )
    }

    ////////////////////////////////////////////////////////////
    // IMAGE
    ////////////////////////////////////////////////////////////

    var imageUri by remember {

        mutableStateOf<Uri?>(null)
    }

    val launcher =
        rememberLauncherForActivityResult(

            contract = ActivityResultContracts.GetContent()

        ) {

            imageUri = it
        }

    ////////////////////////////////////////////////////////////
    // DIALOG
    ////////////////////////////////////////////////////////////

    Dialog(

        onDismissRequest = onDismiss

    ) {

        Card(

            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.94f),

            shape = RoundedCornerShape(36.dp),

            colors = CardDefaults.cardColors(

                containerColor = Color(0xFF110403)
            )
        ) {

            Column(

                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(
                        rememberScrollState()
                    )
            ) {

                ////////////////////////////////////////////////////
                // HERO IMAGE
                ////////////////////////////////////////////////////

                Box(

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(270.dp)
                        .clickable {

                            launcher.launch("image/*")
                        }
                ) {

                    when {

                        imageUri != null -> {

                            AsyncImage(

                                model = imageUri,

                                contentDescription = null,

                                modifier = Modifier
                                    .fillMaxSize(),

                                contentScale =
                                    ContentScale.Crop
                            )
                        }

                        imageUrl.isNotEmpty() -> {

                            AsyncImage(

                                model = imageUrl,

                                contentDescription = null,

                                modifier = Modifier
                                    .fillMaxSize(),

                                contentScale =
                                    ContentScale.Crop
                            )
                        }

                        else -> {

                            Box(

                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Color(0xFF24110C)
                                    ),

                                contentAlignment =
                                    Alignment.Center
                            ) {

                                Column(

                                    horizontalAlignment =
                                        Alignment.CenterHorizontally
                                ) {

                                    Icon(

                                        imageVector =
                                            Icons.Default.CameraAlt,

                                        contentDescription = null,

                                        tint = GoldPrimary,

                                        modifier = Modifier
                                            .size(44.dp)
                                    )

                                    Spacer(
                                        modifier = Modifier.height(12.dp)
                                    )

                                    Text(

                                        text =
                                            "Upload Workshop Banner",

                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }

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

                                        Color.Black.copy(
                                            alpha = 0.85f
                                        )
                                    )
                                )
                            )
                    )

                    ////////////////////////////////////////////////////
                    // TITLE
                    ////////////////////////////////////////////////////

                    Column(

                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(22.dp)
                    ) {

                        Text(

                            text =
                                if (existingWorkshop == null)
                                    "Create Workshop"
                                else
                                    "Edit Workshop",

                            color = Color.White,

                            fontSize = 30.sp,

                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        Text(

                            text =
                                "Craft immersive Karnataka cultural experiences.",

                            color = Color(0xFFD8C8BD),

                            fontSize = 14.sp
                        )
                    }
                }

                ////////////////////////////////////////////////////
                // FORM
                ////////////////////////////////////////////////////

                Column(

                    modifier = Modifier
                        .padding(22.dp)
                ) {

                    ////////////////////////////////////////////////////
                    // URL
                    ////////////////////////////////////////////////////

                    WorkshopField(

                        value = imageUrl,

                        onValueChange = {

                            imageUrl = it
                        },

                        label = "Workshop Banner URL"
                    )

                    Spacer(
                        modifier = Modifier.height(18.dp)
                    )

                    WorkshopField(

                        value = title,

                        onValueChange = {

                            title = it
                        },

                        label = "Workshop Title"
                    )

                    Spacer(
                        modifier = Modifier.height(18.dp)
                    )

                    WorkshopField(

                        value = mentor,

                        onValueChange = {

                            mentor = it
                        },

                        label = "Mentor Name"
                    )

                    Spacer(
                        modifier = Modifier.height(18.dp)
                    )

                    WorkshopField(

                        value = category,

                        onValueChange = {

                            category = it
                        },

                        label = "Category"
                    )

                    Spacer(
                        modifier = Modifier.height(18.dp)
                    )

                    WorkshopField(

                        value = date,

                        onValueChange = {

                            date = it
                        },

                        label = "Workshop Date"
                    )

                    Spacer(
                        modifier = Modifier.height(18.dp)
                    )

                    WorkshopField(

                        value = location,

                        onValueChange = {

                            location = it
                        },

                        label = "Location"
                    )

                    Spacer(
                        modifier = Modifier.height(18.dp)
                    )

                    WorkshopField(

                        value = description,

                        onValueChange = {

                            description = it
                        },

                        label = "Workshop Description",

                        singleLine = false,

                        height = 160.dp
                    )

                    Spacer(
                        modifier = Modifier.height(34.dp)
                    )

                    ////////////////////////////////////////////////////
                    // BUTTONS
                    ////////////////////////////////////////////////////

                    Row(

                        modifier = Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.spacedBy(14.dp)
                    ) {

                        OutlinedButton(

                            onClick = onDismiss,

                            modifier = Modifier
                                .weight(1f)
                                .height(58.dp),

                            shape = RoundedCornerShape(20.dp)
                        ) {

                            Text(

                                text = "Cancel",

                                color = Color.White
                            )
                        }

                        Button(

                            onClick = {

                                val workshop =
                                    Workshop(

                                        workshopId =
                                            existingWorkshop
                                                ?.workshopId
                                                ?: "",

                                        artisanId =
                                            UserSession.userUid
                                                ?: "",

                                        title = title,

                                        mentor = mentor,

                                        description =
                                            description,

                                        imageUrl =
                                            if (
                                                imageUrl.isNotEmpty()
                                            ) {

                                                imageUrl

                                            } else {

                                                imageUri?.toString()

                                                    ?: existingWorkshop
                                                        ?.imageUrl

                                                    ?: ""
                                            },

                                        date = date,

                                        location = location,

                                        category = category,

                                        registrations =
                                            existingWorkshop
                                                ?.registrations
                                                ?: 0
                                    )

                                onCreateWorkshop(
                                    workshop
                                )
                            },

                            modifier = Modifier
                                .weight(1f)
                                .height(58.dp),

                            shape = RoundedCornerShape(20.dp),

                            colors =
                                ButtonDefaults.buttonColors(

                                    containerColor =
                                        GoldPrimary
                                )
                        ) {

                            Text(

                                text =
                                    if (
                                        existingWorkshop == null
                                    ) {

                                        "Create"

                                    } else {

                                        "Update"
                                    },

                                color = Color.Black,

                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(20.dp)
                    )
                }
            }
        }
    }
}

////////////////////////////////////////////////////////////
// FIELD
////////////////////////////////////////////////////////////

@Composable
fun WorkshopField(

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

        colors =
            OutlinedTextFieldDefaults.colors(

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