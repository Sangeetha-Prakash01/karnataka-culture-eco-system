package com.karunada.kala.ui.components.aiguru

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults

import androidx.compose.runtime.Composable

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.unit.dp

import com.karunada.kala.ui.theme.*

@Composable
fun AiInputBar(

    value: String,

    onValueChange: (String) -> Unit,

    onSend: () -> Unit

) {

    Row(

        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),

        verticalAlignment =
            Alignment.CenterVertically
    ) {

        ////////////////////////////////////////////////////////
        // INPUT FIELD
        ////////////////////////////////////////////////////////

        TextField(

            value = value,

            onValueChange = onValueChange,

            placeholder = {

                androidx.compose.material3.Text(

                    text = "Ask me anything...",

                    color = White60
                )
            },

            modifier = Modifier
                .weight(1f)
                .height(56.dp)
                .clip(

                    RoundedCornerShape(40.dp)
                )
                .border(

                    1.dp,

                    GoldSoft,

                    RoundedCornerShape(40.dp)
                ),

            shape = RoundedCornerShape(40.dp),

            singleLine = true,

            colors = TextFieldDefaults.colors(

                focusedContainerColor =
                    SurfaceCard,

                unfocusedContainerColor =
                    SurfaceCard,

                focusedIndicatorColor =
                    Color.Transparent,

                unfocusedIndicatorColor =
                    Color.Transparent,

                cursorColor =
                    GoldPrimary,

                focusedTextColor =
                    Color.White,

                unfocusedTextColor =
                    Color.White
            )
        )

        Spacer(
            modifier = Modifier.width(10.dp)
        )

        ////////////////////////////////////////////////////////
        // SEND BUTTON
        ////////////////////////////////////////////////////////

        Box(

            modifier = Modifier
                .size(54.dp)
                .clip(CircleShape)
                .background(Terracotta),

            contentAlignment =
                Alignment.Center
        ) {

            IconButton(

                onClick = onSend
            ) {

                Icon(

                    imageVector =
                        Icons.Default.Send,

                    contentDescription = null,

                    tint = Color.White
                )
            }
        }
    }
}