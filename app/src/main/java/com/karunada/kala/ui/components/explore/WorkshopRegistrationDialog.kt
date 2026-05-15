package com.karunada.kala.ui.components.explore

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll

import androidx.compose.material3.*

import androidx.compose.runtime.*

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.compose.ui.window.Dialog

import com.karunada.kala.data.UserSession

import com.karunada.kala.domain.model.Workshop
import com.karunada.kala.domain.model.WorkshopRegistration

import com.karunada.kala.presentation.viewmodel.WorkshopViewModel

import com.karunada.kala.ui.theme.BackgroundDark
import com.karunada.kala.ui.theme.BackgroundDeep
import com.karunada.kala.ui.theme.GoldPrimary

@Composable
fun WorkshopRegistrationDialog(

    workshop: Workshop,

    viewModel: WorkshopViewModel,

    onDismiss: () -> Unit,

    onSuccess: () -> Unit

) {

    ////////////////////////////////////////////////////////////
    // STATES
    ////////////////////////////////////////////////////////////

    var attendeeName by remember {

        mutableStateOf("")
    }

    var attendeeEmail by remember {

        mutableStateOf("")
    }

    var seats by remember {

        mutableStateOf("1")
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
                .fillMaxHeight(0.85f),

            shape = RoundedCornerShape(34.dp),

            colors = CardDefaults.cardColors(

                containerColor =
                    Color.Transparent
            )
        ) {

            Column(

                modifier = Modifier
                    .fillMaxWidth()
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
                    .padding(26.dp)
            ) {

                ////////////////////////////////////////////////////
                // TITLE
                ////////////////////////////////////////////////////

                Text(

                    text = "Reserve Experience",

                    color = Color.White,

                    fontSize = 30.sp,

                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier = Modifier.height(10.dp)
                )

                Text(

                    text =
                        "Book your immersive Karnataka cultural experience.",

                    color = Color(0xFFD3C7BF),

                    fontSize = 14.sp,

                    lineHeight = 22.sp
                )

                Spacer(
                    modifier = Modifier.height(30.dp)
                )

                ////////////////////////////////////////////////////
                // WORKSHOP CARD
                ////////////////////////////////////////////////////

                Card(

                    colors =
                        CardDefaults.cardColors(

                            containerColor =
                                Color(0xFF1A0907)
                        ),

                    shape =
                        RoundedCornerShape(26.dp)
                ) {

                    Column(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp)
                    ) {

                        Text(

                            text = workshop.title,

                            color = GoldPrimary,

                            fontSize = 22.sp,

                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.height(10.dp)
                        )

                        Text(

                            text = workshop.location,

                            color = Color.White,

                            fontSize = 14.sp
                        )

                        Spacer(
                            modifier = Modifier.height(6.dp)
                        )

                        Text(

                            text = workshop.date,

                            color = Color(0xFFD3C7BF),

                            fontSize = 13.sp
                        )
                    }
                }

                Spacer(
                    modifier = Modifier.height(28.dp)
                )

                ////////////////////////////////////////////////////
                // NAME
                ////////////////////////////////////////////////////

                OutlinedTextField(

                    value = attendeeName,

                    onValueChange = {

                        attendeeName = it
                    },

                    label = {

                        Text("Attendee Name")
                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(22.dp),

                    singleLine = true
                )

                Spacer(
                    modifier = Modifier.height(18.dp)
                )

                ////////////////////////////////////////////////////
                // EMAIL
                ////////////////////////////////////////////////////

                OutlinedTextField(

                    value = attendeeEmail,

                    onValueChange = {

                        attendeeEmail = it
                    },

                    label = {

                        Text("Email")
                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(22.dp),

                    singleLine = true
                )

                Spacer(
                    modifier = Modifier.height(18.dp)
                )

                ////////////////////////////////////////////////////
                // SEATS
                ////////////////////////////////////////////////////

                OutlinedTextField(

                    value = seats,

                    onValueChange = {

                        seats = it
                    },

                    label = {

                        Text("Seats")
                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(22.dp),

                    singleLine = true
                )

                Spacer(
                    modifier = Modifier.height(34.dp)
                )

                ////////////////////////////////////////////////////
                // ACTIONS
                ////////////////////////////////////////////////////

                Row(

                    modifier = Modifier.fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.spacedBy(14.dp)
                ) {

                    ////////////////////////////////////////////////////
                    // CANCEL
                    ////////////////////////////////////////////////////

                    OutlinedButton(

                        onClick = onDismiss,

                        modifier = Modifier
                            .weight(1f)
                            .height(58.dp),

                        shape =
                            RoundedCornerShape(24.dp)
                    ) {

                        Text(

                            text = "Cancel",

                            color = Color.White
                        )
                    }

                    ////////////////////////////////////////////////////
                    // BOOK
                    ////////////////////////////////////////////////////

                    Button(

                        onClick = {

                            val registration =

                                WorkshopRegistration(

                                    workshopId =
                                        workshop.workshopId,

                                    workshopTitle =
                                        workshop.title,

                                    artisanId =
                                        workshop.artisanId,

                                    userId =
                                        UserSession.userUid,

                                    attendeeName =
                                        attendeeName,

                                    attendeeEmail =
                                        attendeeEmail,

                                    seats =
                                        seats.toIntOrNull()
                                            ?: 1
                                )

                            viewModel.registerForWorkshop(

                                registration = registration,

                                workshop = workshop,

                                onSuccess = {

                                    onSuccess()
                                }
                            )
                        },

                        modifier = Modifier
                            .weight(1f)
                            .height(58.dp),

                        shape =
                            RoundedCornerShape(24.dp),

                        colors =
                            ButtonDefaults.buttonColors(

                                containerColor =
                                    GoldPrimary
                            )
                    ) {

                        Text(

                            text = "Book",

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