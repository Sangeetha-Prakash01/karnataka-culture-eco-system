package com.karunada.kala.presentation.screens.artisan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add

import androidx.compose.material3.*

import androidx.compose.runtime.*

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.lifecycle.compose.collectAsStateWithLifecycle

import com.karunada.kala.data.UserSession
import com.karunada.kala.domain.model.Workshop

import com.karunada.kala.presentation.viewmodel.WorkshopViewModel

import com.karunada.kala.ui.components.artisan.workshop.CreateWorkshopDialog
import com.karunada.kala.ui.components.artisan.workshop.WorkshopDetailDialog
import com.karunada.kala.ui.components.artisan.workshop.WorkshopManagementCard

import com.karunada.kala.ui.components.home.HomeTopBar

import com.karunada.kala.ui.theme.BackgroundDark
import com.karunada.kala.ui.theme.BackgroundDeep
import com.karunada.kala.ui.theme.GoldPrimary

@Composable
fun ArtisanWorkshopScreen(

    padding: PaddingValues

) {

    ////////////////////////////////////////////////////////////
    // VIEWMODEL
    ////////////////////////////////////////////////////////////

    val viewModel = remember {

        WorkshopViewModel()
    }

    ////////////////////////////////////////////////////////////
    // STATES
    ////////////////////////////////////////////////////////////

    val workshops by viewModel.workshops
        .collectAsStateWithLifecycle()

    val loading by viewModel.loading
        .collectAsStateWithLifecycle()

    ////////////////////////////////////////////////////////////
    // DIALOG STATES
    ////////////////////////////////////////////////////////////

    var showCreateDialog by remember {

        mutableStateOf(false)
    }

    var selectedWorkshop by remember {

        mutableStateOf<Workshop?>(null)
    }

    var editingWorkshop by remember {

        mutableStateOf<Workshop?>(null)
    }

    ////////////////////////////////////////////////////////////
    // LOAD WORKSHOPS
    ////////////////////////////////////////////////////////////

    LaunchedEffect(Unit) {

        viewModel.loadWorkshops(
            UserSession.userUid
        )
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

                        BackgroundDark,
                        BackgroundDeep
                    )
                )
            )
            .padding(padding)
    ) {

        ////////////////////////////////////////////////////////
        // CONTENT
        ////////////////////////////////////////////////////////

        Column {

            ////////////////////////////////////////////////////
            // FIXED TOP BAR
            ////////////////////////////////////////////////////

            HomeTopBar()

            ////////////////////////////////////////////////////
            // CONTENT
            ////////////////////////////////////////////////////

            LazyColumn(

                modifier = Modifier.fillMaxSize(),

                contentPadding = PaddingValues(
                    horizontal = 20.dp,
                    vertical = 18.dp
                ),

                verticalArrangement =
                    Arrangement.spacedBy(22.dp)
            ) {

                ////////////////////////////////////////////////////
                // HERO SECTION
                ////////////////////////////////////////////////////

                item {

                    Column {

                        Text(

                            text = "Workshop Studio",

                            color = Color.White,

                            fontSize = 34.sp,

                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        Text(

                            text =
                                "Preserve Karnataka heritage through immersive cultural learning experiences.",

                            color = Color(0xFFD3C7BF),

                            fontSize = 14.sp,

                            lineHeight = 24.sp
                        )

                        Spacer(
                            modifier = Modifier.height(26.dp)
                        )

                        ////////////////////////////////////////////////////
                        // STATS CARD
                        ////////////////////////////////////////////////////

                        Card(

                            modifier = Modifier
                                .fillMaxWidth(),

                            colors =
                                CardDefaults.cardColors(

                                    containerColor =
                                        Color(0xFF170806)
                                ),

                            shape =
                                MaterialTheme.shapes.extraLarge
                        ) {

                            Row(

                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(24.dp),

                                horizontalArrangement =
                                    Arrangement.SpaceBetween
                            ) {

                                WorkshopStatItem(

                                    title = "Workshops",

                                    value =
                                        workshops.size.toString()
                                )

                                WorkshopStatItem(

                                    title = "Registrations",

                                    value =
                                        workshops.sumOf {

                                            it.registrations
                                        }.toString()
                                )
                            }
                        }
                    }
                }

                ////////////////////////////////////////////////////
                // LOADING
                ////////////////////////////////////////////////////

                if (loading) {

                    item {

                        Box(

                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 40.dp),

                            contentAlignment =
                                Alignment.Center
                        ) {

                            CircularProgressIndicator(

                                color = GoldPrimary
                            )
                        }
                    }
                }

                ////////////////////////////////////////////////////
                // EMPTY STATE
                ////////////////////////////////////////////////////

                else if (workshops.isEmpty()) {

                    item {

                        Card(

                            modifier = Modifier
                                .fillMaxWidth(),

                            colors =
                                CardDefaults.cardColors(

                                    containerColor =
                                        Color(0xFF150705)
                                ),

                            shape =
                                MaterialTheme.shapes.extraLarge
                        ) {

                            Column(

                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(40.dp),

                                horizontalAlignment =
                                    Alignment.CenterHorizontally
                            ) {

                                Text(

                                    text = "No Workshops Yet",

                                    color = Color.White,

                                    fontSize = 26.sp,

                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(
                                    modifier = Modifier.height(14.dp)
                                )

                                Text(

                                    text =
                                        "Start preserving Karnataka culture through immersive workshops and artistic experiences.",

                                    color = Color(0xFFD3C7BF),

                                    fontSize = 14.sp,

                                    lineHeight = 25.sp
                                )

                                Spacer(
                                    modifier = Modifier.height(28.dp)
                                )

                                Button(

                                    onClick = {

                                        showCreateDialog = true
                                    },

                                    colors =
                                        ButtonDefaults.buttonColors(

                                            containerColor =
                                                GoldPrimary
                                        )
                                ) {

                                    Text(

                                        text = "Create Workshop",

                                        color = Color.Black,

                                        fontWeight =
                                            FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                ////////////////////////////////////////////////////
                // WORKSHOPS
                ////////////////////////////////////////////////////

                else {

                    items(workshops) {

                            workshop ->

                        WorkshopManagementCard(

                            workshop = workshop,

                            onClick = {

                                selectedWorkshop =
                                    workshop
                            }
                        )
                    }
                }

                ////////////////////////////////////////////////////
                // BOTTOM SPACE
                ////////////////////////////////////////////////////

                item {

                    Spacer(
                        modifier = Modifier.height(120.dp)
                    )
                }
            }
        }

        ////////////////////////////////////////////////////////////
        // FLOATING BUTTON
        ////////////////////////////////////////////////////////////

        FloatingActionButton(

            onClick = {

                showCreateDialog = true
            },

            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(
                    end = 24.dp,
                    bottom = 26.dp
                ),

            containerColor = GoldPrimary
        ) {

            Icon(

                imageVector = Icons.Default.Add,

                contentDescription = null,

                tint = Color.Black
            )
        }
    }

    ////////////////////////////////////////////////////////////
    // CREATE WORKSHOP
    ////////////////////////////////////////////////////////////

    if (showCreateDialog) {

        CreateWorkshopDialog(

            onDismiss = {

                showCreateDialog = false
            },

            onCreateWorkshop = {

                    workshop ->

                viewModel.createWorkshop(

                    workshop = workshop,

                    onSuccess = {

                        showCreateDialog = false
                    }
                )
            }
        )
    }

    ////////////////////////////////////////////////////////////
    // DETAIL DIALOG
    ////////////////////////////////////////////////////////////

    selectedWorkshop?.let {

            workshop ->

        WorkshopDetailDialog(

            workshop = workshop,

            onDismiss = {

                selectedWorkshop = null
            },

            onEdit = {

                selectedWorkshop = null

                editingWorkshop = workshop
            },

            onDelete = {

                viewModel.deleteWorkshop(

                    workshopId =
                        workshop.workshopId,

                    artisanId =
                        UserSession.userUid,

                    onSuccess = {

                        selectedWorkshop = null
                    }
                )
            }
        )
    }

    ////////////////////////////////////////////////////////////
    // EDIT DIALOG
    ////////////////////////////////////////////////////////////

    editingWorkshop?.let {

            workshop ->

        CreateWorkshopDialog(

            existingWorkshop = workshop,

            onDismiss = {

                editingWorkshop = null
            },

            onCreateWorkshop = {

                    updatedWorkshop ->

                viewModel.updateWorkshop(

                    workshop = updatedWorkshop,

                    artisanId = UserSession.userUid,

                    onSuccess = {

                        editingWorkshop = null
                    }
                )
            }
        )
    }
}

////////////////////////////////////////////////////////////
// STATS ITEM
////////////////////////////////////////////////////////////

@Composable
fun WorkshopStatItem(

    title: String,

    value: String

) {

    Column {

        Text(

            text = value,

            color = GoldPrimary,

            fontSize = 30.sp,

            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(6.dp)
        )

        Text(

            text = title,

            color = Color(0xFFD3C7BF),

            fontSize = 13.sp
        )
    }
}