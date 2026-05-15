package com.karunada.kala.ui.components.aiguru

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.Text

import androidx.compose.runtime.Composable

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.layout.ContentScale

import androidx.compose.ui.res.painterResource

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.karunada.kala.R

import com.karunada.kala.ui.theme.*

@Composable
fun AiChatSection(

    messages: List<ChatMessage>

) {

    Column(

        modifier = Modifier
            .padding(horizontal = 24.dp)
    ) {

        ////////////////////////////////////////////////////////
        // HEADER
        ////////////////////////////////////////////////////////

        Text(

            text = "Chat with AI Guru",

            color = GoldPrimary,

            fontFamily = Playfair,

            fontSize = 20.sp
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        ////////////////////////////////////////////////////////
        // CHAT MESSAGES
        ////////////////////////////////////////////////////////

        messages.forEach { message ->

            if (message.isUser) {

                ////////////////////////////////////////////////////
                // USER MESSAGE
                ////////////////////////////////////////////////////

                Box(

                    modifier = Modifier.fillMaxWidth(),

                    contentAlignment =
                        Alignment.CenterEnd
                ) {

                    Column(

                        modifier = Modifier
                            .widthIn(max = 280.dp)
                            .clip(

                                RoundedCornerShape(

                                    topStart = 18.dp,
                                    topEnd = 18.dp,
                                    bottomStart = 18.dp,
                                    bottomEnd = 4.dp
                                )
                            )
                            .background(

                                Color(0xFF2A1713)
                                    .copy(alpha = 0.92f)
                            )
                            .padding(

                                horizontal = 16.dp,
                                vertical = 14.dp
                            )
                    ) {

                        Text(

                            text = message.text,

                            color = Color.White,

                            fontSize = 13.sp,

                            lineHeight = 20.sp,

                            fontWeight =
                                FontWeight.Medium
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        Text(

                            text = "You",

                            color = White60,

                            fontSize = 10.sp
                        )
                    }
                }
            }

            else {

                ////////////////////////////////////////////////////
                // AI MESSAGE
                ////////////////////////////////////////////////////

                Row(

                    verticalAlignment =
                        Alignment.Top
                ) {

                    //////////////////////////////////////////////////
                    // AVATAR
                    //////////////////////////////////////////////////

                    Image(

                        painter = painterResource(

                            id = R.drawable.guru_avatar
                        ),

                        contentDescription = null,

                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .border(

                                width = 0.5.dp,

                                color =
                                    GoldSoft.copy(
                                        alpha = 0.25f
                                    ),

                                shape = CircleShape
                            ),

                        contentScale =
                            ContentScale.Crop
                    )

                    Spacer(
                        modifier = Modifier.width(10.dp)
                    )

                    //////////////////////////////////////////////////
                    // AI BUBBLE
                    //////////////////////////////////////////////////

                    Column(

                        modifier = Modifier
                            .widthIn(max = 280.dp)
                            .clip(

                                RoundedCornerShape(

                                    topStart = 4.dp,
                                    topEnd = 18.dp,
                                    bottomStart = 18.dp,
                                    bottomEnd = 18.dp
                                )
                            )
                            .background(

                                Color(0xFF241714)
                                    .copy(alpha = 0.94f)
                            )
                            .padding(

                                horizontal = 16.dp,
                                vertical = 14.dp
                            )
                    ) {

                        Text(

                            text = message.text,

                            color = Color.White,

                            fontSize = 13.sp,

                            lineHeight = 22.sp,

                            fontFamily =
                                FontFamily.Default,

                            fontWeight =
                                FontWeight.Medium
                        )

                        Spacer(
                            modifier = Modifier.height(10.dp)
                        )

                        Text(

                            text = "AI Guru",

                            color = White60,

                            fontSize = 10.sp
                        )
                    }
                }
            }

            Spacer(
                modifier = Modifier.height(18.dp)
            )
        }
    }
}
