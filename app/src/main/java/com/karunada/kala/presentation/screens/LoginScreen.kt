package com.karunada.kala.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.karunada.kala.ui.components.UnderlineTextField
import com.karunada.kala.ui.theme.Montserrat
import com.karunada.kala.ui.theme.Playfair
import androidx.lifecycle.viewmodel.compose.viewModel
import com.karunada.kala.presentation.viewmodel.AuthViewModel


@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onNavigateToSignup: () -> Unit,
    onNavigateToForgot: () -> Unit,
    onBack: () -> Unit
) {

    val imageUrl =
        "https://lh3.googleusercontent.com/aida-public/AB6AXuBXXYLYIIK77Q2qOsLdBtwsGCth4kB2UflzUBQWJ4EgHh5_0W5W2Xvqae-xcxZ-nnGJqlJKR5eJNQEPtncODSOgo-jb_pKD-qqFFIvGRpK-Q43OXHF9j5O_V_0D3WcMvCCaQxwVOthSVTXJBUkz-nXoRvFzTTcDY3c3lD3VAqHq4tVzaPdgH_brKnLcu8lXygGiBHXyGrjta3boX1cStxhLbnJLort2z6MZesYAvQCZc3QVqawTLu5VDJHO-8Gj9j-JgPVx9rEssE4"

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val authViewModel: AuthViewModel = viewModel()



    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        ////////////////////////////////////////////////////////////
        // BACKGROUND IMAGE
        ////////////////////////////////////////////////////////////

        AsyncImage(
            model = imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alignment = Alignment.TopCenter,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = 1.10f
                    scaleY = 1.10f
                    translationY = 250f
                }
                .alpha(0.32f)
        )

        ////////////////////////////////////////////////////////////
        // DARK OVERLAY
        ////////////////////////////////////////////////////////////

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0x331B110E),
                            Color(0x771B110E),
                            Color(0xCC1B110E),
                            Color(0xFF1B110E)
                        )
                    )
                )
        )

        ////////////////////////////////////////////////////////////
        // MAIN CONTENT
        ////////////////////////////////////////////////////////////

        Column {

            ////////////////////////////////////////////////////////////
            // TOP BAR
            ////////////////////////////////////////////////////////////

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp)
                    .background(Color(0xFF2E2A25))
            ) {

                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null,
                    tint = Color(0xFFC65D3B),
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(start = 16.dp)
                        .clickable { onBack() }
                )

                Text(
                    text = "KARUNADA KALA",
                    fontFamily = Playfair,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 30.sp,
                    letterSpacing = 3.sp,
                    color = Color(0xFFD4AF37),
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            ////////////////////////////////////////////////////////////
            // CONTENT
            ////////////////////////////////////////////////////////////

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 32.dp),
                verticalArrangement = Arrangement.Center
            ) {

                ////////////////////////////////////////////////////////////
                // TITLE
                ////////////////////////////////////////////////////////////

                Text(
                    text = "Sign In",
                    fontFamily = Playfair,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 50.sp,
                    color = Color(0xFFF2DED9),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(20.dp))

                ////////////////////////////////////////////////////////////
                // SUBTITLE
                ////////////////////////////////////////////////////////////

                Text(
                    text = "Step back into the gallery of legends.",
                    fontFamily = Montserrat,
                    fontSize = 14.sp,
                    color = Color(0xFFDDC0B8),
                    fontStyle = FontStyle.Normal,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(32.dp))

                ////////////////////////////////////////////////////////////
                // EMAIL
                ////////////////////////////////////////////////////////////

                Label("EMAIL ADDRESS")

                UnderlineTextField(
                    value = email,
                    placeholder = "curator@heritage.com",
                    onValueChange = {
                        email = it
                    }
                )

                Spacer(modifier = Modifier.height(28.dp))

                ////////////////////////////////////////////////////////////
                // PASSWORD
                ////////////////////////////////////////////////////////////

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Label("PASSWORD")

                    Text(
                        text = "FORGOT PASSWORD?",
                        fontSize = 11.sp,
                        letterSpacing = 1.2.sp,
                        color = Color(0xFFDDC0B8),
                        fontFamily = Montserrat,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.clickable {
                            onNavigateToForgot()
                        }
                    )
                }

                UnderlineTextField(
                    value = password,
                    placeholder = "••••••••••",
                    onValueChange = {
                        password = it
                    }
                )

                Spacer(modifier = Modifier.height(40.dp))

                ////////////////////////////////////////////////////////////
                // BUTTON
                ////////////////////////////////////////////////////////////

                Button(
                    onClick = {

                        authViewModel.login(

                            email,
                            password

                        ) {

                            onLoginSuccess()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    shape = RoundedCornerShape(6.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFC65D3B)
                    )
                ) {

                    Text(
                        text = "SIGN IN",
                        letterSpacing = 3.sp,
                        fontSize = 12.sp,
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(48.dp))

                ////////////////////////////////////////////////////////////
                // FOOTER
                ////////////////////////////////////////////////////////////

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {

                    Text(
                        text = "New to the collection? ",
                        color = Color(0xFFDDC0B8)
                    )

                    Text(
                        text = "Create Account",
                        color = Color(0xFFD4AF37),
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable {
                            onNavigateToSignup()
                        }
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                ////////////////////////////////////////////////////////////
                // DIVIDER
                ////////////////////////////////////////////////////////////

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    HorizontalDivider(
                        modifier = Modifier.width(50.dp),
                        color = Color(0x33E9C349)
                    )

                    Text(
                        text = " ✦ ",
                        color = Color(0xFFE9C349)
                    )

                    HorizontalDivider(
                        modifier = Modifier.width(50.dp),
                        color = Color(0x33E9C349)
                    )
                }
            }
        }
    }
}

@Composable
fun Label(text: String) {

    Text(
        text = text,
        fontFamily = Montserrat,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        letterSpacing = 2.5.sp,
        color = Color(0xFFE9C349)
    )
}