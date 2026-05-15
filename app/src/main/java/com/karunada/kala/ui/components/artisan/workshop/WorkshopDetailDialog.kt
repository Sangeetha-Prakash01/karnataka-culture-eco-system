package com.karunada.kala.ui.components.artisan.workshop

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit

import androidx.compose.material3.*

import androidx.compose.runtime.Composable

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.layout.ContentScale

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.compose.ui.window.Dialog

import coil.compose.AsyncImage

import com.karunada.kala.domain.model.Workshop

import com.karunada.kala.ui.theme.GoldPrimary

@Composable
fun WorkshopDetailDialog(

    workshop: Workshop,

    onDismiss: () -> Unit,

    onEdit: () -> Unit,

    onDelete: () -> Unit

) {

    Dialog(

        onDismissRequest = onDismiss
    ) {

        Card(

            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.94f),

            shape = RoundedCornerShape(36.dp),

            colors = CardDefaults.cardColors(

                containerColor = Color(0xFF100302)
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
                        .height(340.dp)
                ) {

                    AsyncImage(

                        model = workshop.imageUrl,

                        contentDescription = null,

                        modifier = Modifier
                            .fillMaxSize(),

                        contentScale =
                            ContentScale.Crop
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

                                        Color.Black.copy(
                                            alpha = 0.94f
                                        )
                                    )
                                )
                            )
                    )

                    ////////////////////////////////////////////////////
                    // CATEGORY
                    ////////////////////////////////////////////////////

                    Surface(

                        modifier = Modifier
                            .padding(22.dp),

                        color = Color(0xCC1A0D09),

                        shape =
                            RoundedCornerShape(18.dp)
                    ) {

                        Text(

                            text = workshop.category,

                            color = GoldPrimary,

                            fontSize = 12.sp,

                            fontWeight = FontWeight.Bold,

                            modifier = Modifier.padding(

                                horizontal = 18.dp,
                                vertical = 9.dp
                            )
                        )
                    }

                    ////////////////////////////////////////////////////
                    // TEXT
                    ////////////////////////////////////////////////////

                    Column(

                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(24.dp)
                    ) {

                        Text(

                            text = workshop.title,

                            color = Color.White,

                            fontSize = 32.sp,

                            lineHeight = 38.sp,

                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.height(10.dp)
                        )

                        Text(

                            text = "Mentored by ${workshop.mentor}",

                            color = GoldPrimary,

                            fontSize = 15.sp
                        )
                    }
                }

                ////////////////////////////////////////////////////
                // CONTENT
                ////////////////////////////////////////////////////

                Column(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp)
                ) {

                    ////////////////////////////////////////////////////
                    // SECTION TITLE
                    ////////////////////////////////////////////////////

                    Text(

                        text = "Workshop Overview",

                        color = Color.White,

                        fontSize = 22.sp,

                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(22.dp)
                    )

                    ////////////////////////////////////////////////////
                    // INFO GRID
                    ////////////////////////////////////////////////////

                    Row(

                        modifier = Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.spacedBy(14.dp)
                    ) {

                        WorkshopInfoCard(

                            title = "Date",

                            value = workshop.date,

                            modifier = Modifier.weight(1f)
                        )

                        WorkshopInfoCard(

                            title = "Registrations",

                            value =
                                workshop.registrations
                                    .toString(),

                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    WorkshopInfoCard(

                        title = "Location",

                        value = workshop.location,

                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(
                        modifier = Modifier.height(30.dp)
                    )

                    ////////////////////////////////////////////////////
                    // DESCRIPTION
                    ////////////////////////////////////////////////////

                    Text(

                        text = "About Experience",

                        color = Color.White,

                        fontSize = 22.sp,

                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )

                    Text(

                        text = workshop.description,

                        color = Color(0xFFD4C7BF),

                        fontSize = 15.sp,

                        lineHeight = 30.sp
                    )

                    Spacer(
                        modifier = Modifier.height(40.dp)
                    )

                    ////////////////////////////////////////////////////
                    // MANAGEMENT SECTION
                    ////////////////////////////////////////////////////

                    Text(

                        text = "Workshop Management",

                        color = Color.White,

                        fontSize = 20.sp,

                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(20.dp)
                    )

                    ////////////////////////////////////////////////////
                    // BUTTONS
                    ////////////////////////////////////////////////////

                    Row(

                        modifier = Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.spacedBy(16.dp)
                    ) {

                        ////////////////////////////////////////////////////
                        // EDIT
                        ////////////////////////////////////////////////////

                        Button(

                            onClick = onEdit,

                            modifier = Modifier
                                .weight(1f)
                                .height(60.dp),

                            shape =
                                RoundedCornerShape(22.dp),

                            colors =
                                ButtonDefaults.buttonColors(

                                    containerColor =
                                        GoldPrimary
                                )
                        ) {

                            Icon(

                                imageVector =
                                    Icons.Default.Edit,

                                contentDescription = null,

                                tint = Color.Black
                            )

                            Spacer(
                                modifier = Modifier.width(10.dp)
                            )

                            Text(

                                text = "Edit",

                                color = Color.Black,

                                fontWeight = FontWeight.Bold
                            )
                        }

                        ////////////////////////////////////////////////////
                        // DELETE
                        ////////////////////////////////////////////////////

                        OutlinedButton(

                            onClick = onDelete,

                            modifier = Modifier
                                .weight(1f)
                                .height(60.dp),

                            shape =
                                RoundedCornerShape(22.dp)
                        ) {

                            Icon(

                                imageVector =
                                    Icons.Default.Delete,

                                contentDescription = null,

                                tint = Color.Red
                            )

                            Spacer(
                                modifier = Modifier.width(10.dp)
                            )

                            Text(

                                text = "Delete",

                                color = Color.Red,

                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(24.dp)
                    )
                }
            }
        }
    }
}

////////////////////////////////////////////////////////////
// INFO CARD
////////////////////////////////////////////////////////////

@Composable
fun WorkshopInfoCard(

    title: String,

    value: String,

    modifier: Modifier = Modifier

) {

    Card(

        modifier = modifier,

        colors = CardDefaults.cardColors(

            containerColor = Color(0xFF180806)
        ),

        shape = RoundedCornerShape(24.dp)
    ) {

        Column(

            modifier = Modifier
                .padding(20.dp)
        ) {

            Text(

                text = title,

                color = GoldPrimary,

                fontSize = 12.sp
            )

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            Text(

                text = value,

                color = Color.White,

                fontSize = 15.sp,

                lineHeight = 22.sp,

                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
