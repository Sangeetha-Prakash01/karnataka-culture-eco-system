package com.karunada.kala.ui.components.profile

import androidx.compose.foundation.layout.*

import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.*

import androidx.compose.runtime.*

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp

import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

import com.karunada.kala.data.FirebaseCollections
import com.karunada.kala.data.UserSession

import com.karunada.kala.ui.theme.GoldPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileDialog(

    onDismiss: () -> Unit,

    onProfileUpdated: () -> Unit = {}
) {

    ////////////////////////////////////////////////////////////
    // STATES
    ////////////////////////////////////////////////////////////

    var name by remember {

        mutableStateOf(

            TextFieldValue(
                UserSession.userName
            )
        )
    }

    var profileImage by remember {

        mutableStateOf(

            TextFieldValue(
                UserSession.profileImage
            )
        )
    }

    var coverImage by remember {

        mutableStateOf(

            TextFieldValue(
                UserSession.coverImage
            )
        )
    }

    ////////////////////////////////////////////////////////////
    // COLORS
    ////////////////////////////////////////////////////////////

    val fieldColors =

        OutlinedTextFieldDefaults.colors(

            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,

            focusedBorderColor = GoldPrimary,
            unfocusedBorderColor =
                Color.White.copy(alpha = 0.4f),

            focusedLabelColor = GoldPrimary,
            unfocusedLabelColor =
                Color.White.copy(alpha = 0.7f),

            cursorColor = GoldPrimary
        )

    ////////////////////////////////////////////////////////////
    // DIALOG
    ////////////////////////////////////////////////////////////

    AlertDialog(

        onDismissRequest = {

            onDismiss()
        },

        containerColor =
            Color(0xFF1A0E0A),

        shape =
            RoundedCornerShape(22.dp),

        title = {

            Text(

                text = "Edit Profile",

                color = GoldPrimary
            )
        },

        text = {

            Column {

                ////////////////////////////////////////////////////
                // NAME
                ////////////////////////////////////////////////////

                OutlinedTextField(

                    value = name,

                    onValueChange = {

                        name = it
                    },

                    label = {

                        Text("Name")
                    },

                    colors = fieldColors,

                    modifier =
                        Modifier.fillMaxWidth()
                )

                Spacer(
                    modifier = Modifier.height(18.dp)
                )

                ////////////////////////////////////////////////////
                // PROFILE IMAGE
                ////////////////////////////////////////////////////

                OutlinedTextField(

                    value = profileImage,

                    onValueChange = {

                        profileImage = it
                    },

                    label = {

                        Text("Profile Image URL")
                    },

                    colors = fieldColors,

                    modifier =
                        Modifier.fillMaxWidth()
                )

                Spacer(
                    modifier = Modifier.height(18.dp)
                )

                ////////////////////////////////////////////////////
                // COVER IMAGE
                ////////////////////////////////////////////////////

                OutlinedTextField(

                    value = coverImage,

                    onValueChange = {

                        coverImage = it
                    },

                    label = {

                        Text("Cover Image URL")
                    },

                    colors = fieldColors,

                    modifier =
                        Modifier.fillMaxWidth()
                )
            }
        },

        confirmButton = {

            TextButton(

                onClick = {

                    //////////////////////////////////////////////////
                    // UPDATE SESSION
                    //////////////////////////////////////////////////

                    UserSession.userName =
                        name.text

                    UserSession.profileImage =
                        profileImage.text

                    UserSession.coverImage =
                        coverImage.text

                    //////////////////////////////////////////////////
                    // FIRESTORE UPDATE
                    //////////////////////////////////////////////////

                    Firebase.firestore

                        .collection(
                            FirebaseCollections.USERS
                        )

                        .document(
                            UserSession.userUid
                        )

                        .update(

                            mapOf(

                                "name" to
                                        name.text,

                                "profileImage" to
                                        profileImage.text,

                                "coverImage" to
                                        coverImage.text
                            )
                        )

                    //////////////////////////////////////////////////
                    // REFRESH
                    //////////////////////////////////////////////////

                    onProfileUpdated()

                    onDismiss()
                }
            ) {

                Text(

                    text = "Save",

                    color = GoldPrimary
                )
            }
        },

        dismissButton = {

            TextButton(

                onClick = {

                    onDismiss()
                }
            ) {

                Text(

                    text = "Cancel",

                    color = Color.White
                )
            }
        }
    )
}