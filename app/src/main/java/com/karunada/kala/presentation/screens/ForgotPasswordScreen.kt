/*
package com.karunada.kala.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LockReset
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.karunada.kala.ui.theme.Playfair
import com.karunada.kala.ui.theme.Montserrat

@Composable
fun ForgotPasswordScreen(
    onBack: () -> Unit
) {

    var email by remember { mutableStateOf("") }

    Box(Modifier.fillMaxSize()) {

        // 🔥 BACKGROUND
        AsyncImage(
            model = "YOUR_IMAGE_URL",
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = 1.35f
                    scaleY = 1.35f
                    translationY = 180f
                }
                .alpha(0.28f)
        )

        // 🔥 CENTER CARD
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 1.dp,
                        color = Color(0x22FFFFFF),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .background(Color(0x401B110E), RoundedCornerShape(12.dp))
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // 🔥 ICON
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .border(
                            1.dp,
                            Color(0xFFD4AF37),
                            RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.LockReset,
                        contentDescription = null,
                        tint = Color(0xFFD4AF37),
                        modifier = Modifier.size(32.dp)
                    )
                }

                Spacer(Modifier.height(20.dp))

                // 🔥 TITLE
                Text(
                    "Recover\nAccess",
                    fontFamily = Playfair,
                    fontSize = 36.sp,
                    lineHeight = 40.sp,
                    color = Color(0xFFF2DED9),
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(16.dp))

                // 🔥 DESCRIPTION
                Text(
                    "Enter your email to receive a reset link. We will send instructions to regain entry to your collection.",
                    fontFamily = Montserrat,
                    fontSize = 14.sp,
                    color = Color(0xFFBFA79D),
                    textAlign = TextAlign.Center,
                    lineHeight = 20.sp
                )

                Spacer(Modifier.height(24.dp))

                // 🔥 LABEL
                Text(
                    "EMAIL ADDRESS",
                    color = Color(0xFFD4AF37),
                    fontSize = 12.sp,
                    letterSpacing = 2.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(Modifier.height(10.dp))

                // 🔥 EMAIL FIELD
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Icon(
                        Icons.Default.Email,
                        contentDescription = null,
                        tint = Color(0xFFBFA79D)
                    )

                    Spacer(Modifier.width(10.dp))

                    TextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = {
                            Text("curator@heritage.com", color = Color(0xFF8C7B73))
                        },
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            disabledContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color(0xFFE9C349),
                            unfocusedIndicatorColor = Color(0x66E9C349),
                            cursorColor = Color.White,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Spacer(Modifier.height(24.dp))

                // 🔥 BUTTON
                Button(
                    onClick = { },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC45A3C))
                ) {
                    Text(
                        "SEND RESET LINK",
                        letterSpacing = 2.sp,
                        color = Color.White
                    )
                }

                Spacer(Modifier.height(20.dp))

                // 🔥 BACK
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable { onBack() }
                ) {
                    Icon(
                        Icons.Default.ArrowBack,
                        contentDescription = null,
                        tint = Color(0xFFD4AF37),
                        modifier = Modifier.size(18.dp)
                    )

                    Spacer(Modifier.width(6.dp))

                    Text(
                        "Back to Sign In",
                        color = Color(0xFFD4AF37)
                    )
                }
            }
        }
    }
}*/
package com.karunada.kala.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LockReset
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.karunada.kala.ui.theme.Montserrat
import com.karunada.kala.ui.theme.Playfair

@Composable
fun ForgotPasswordScreen(
    onBack: () -> Unit
) {

    var email by remember { mutableStateOf("") }

    Box(Modifier.fillMaxSize()) {

        // 🔥 BACKGROUND IMAGE (FIXED)
        AsyncImage(
            model = "https://lh3.googleusercontent.com/aida-public/AB6AXuAGxZA1MrYeejGkGble5m-1PbeRZJlAjDLAQUF-_Pkg7NA4FEm1a3QO0b_Md3F9iRTL8ItIwALLqIOa5GKWU35QPnCaTcmDIORCJ9ZdQmmb_TYv13KwK6zZdFVp8KVojsqQZh4GhXDN5G9qCiLjU-wtdInOuejmMGmK9hJmWaa7POue8p5MfkXo2hs0yGYsBixa2QB4B_8gY5hHYYJAUahkAVlLkF9NdqtCVWbNQ3-iMf6sQxUF9zOXPpRP5UYkMe4x1ec_-CoeMQg",
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = 1.35f
                    scaleY = 1.35f
                    translationY = 180f
                }
                .alpha(0.14f) // 🔥 balanced visibility
        )

        // 🔥 CENTER CONTENT
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0x661B110E)) // glass effect
                    .border(1.dp, Color(0x55D4AF37)) // gold border
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // 🔥 ICON
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .border(
                            1.dp,
                            Color(0x55E9C349),
                            shape = MaterialTheme.shapes.medium
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.LockReset,
                        contentDescription = null,
                        tint = Color(0xFFE9C349),
                        modifier = Modifier.size(30.dp)
                    )
                }

                Spacer(Modifier.height(20.dp))

                // 🔥 TITLE
                Text(
                    "Recover\nAccess",
                    fontFamily = Playfair,
                    fontSize = 42.sp,
                    lineHeight = 46.sp,
                    textAlign = TextAlign.Center,
                    color = Color(0xFFF2DED9)
                )

                Spacer(Modifier.height(14.dp))

                // 🔥 DESCRIPTION
                Text(
                    "Enter your email to receive a reset link. We will send instructions to regain entry to your collection.",
                    fontFamily = Montserrat,
                    fontSize = 18.sp,
                    color = Color(0xFFE0CFC8),
                    textAlign = TextAlign.Center,
                    lineHeight = 22.sp
                )

                Spacer(Modifier.height(26.dp))

                // 🔥 LABEL
                Text(
                    "EMAIL ADDRESS",
                    color = Color(0xFFE9C349),
                    fontSize = 12.sp,
                    letterSpacing = 2.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(10.dp))

                // 🔥 INPUT FIELD
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {

                    Icon(
                        Icons.Default.Email,
                        contentDescription = null,
                        tint = Color(0xFFA58B84)
                    )

                    Spacer(Modifier.width(6.dp))

                    BasicTextField(
                        value = email,
                        onValueChange = { email = it },
                        textStyle = TextStyle(
                            color = Color(0xFFF2DED9),
                            fontSize = 16.sp
                        ),
                        modifier = Modifier.weight(1f),
                        decorationBox = {
                            if (email.isEmpty()) {
                                Text(
                                    "curator@heritage.com",
                                    color = Color(0x668C7B73)
                                )
                            }
                            it()
                        }
                    )
                }

                // 🔥 UNDERLINE
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(Color(0x66E9C349))
                )

                Spacer(Modifier.height(28.dp))

                // 🔥 BUTTON
                Button(
                    onClick = { },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC65D3B)),
                    shape = MaterialTheme.shapes.medium,
                    elevation = ButtonDefaults.buttonElevation(6.dp)
                ) {
                    Text(
                        "SEND RESET LINK",
                        letterSpacing = 3.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(Modifier.height(22.dp))

                // 🔥 BACK LINK
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable { onBack() }
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = null,
                        tint = Color(0xFFE9C349),
                        modifier = Modifier.size(16.dp)
                    )

                    Spacer(Modifier.width(6.dp))

                    Text(
                        "Back to Sign In",
                        color = Color(0xFFE9C349),
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}