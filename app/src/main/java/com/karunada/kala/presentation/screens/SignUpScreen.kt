package com.karunada.kala.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.karunada.kala.ui.components.SignupTextField
import com.karunada.kala.ui.theme.Montserrat
import com.karunada.kala.ui.theme.Playfair
import androidx.lifecycle.viewmodel.compose.viewModel
import com.karunada.kala.presentation.viewmodel.AuthViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect


@Composable
fun SignUpScreen(
    onBack: () -> Unit,
    onNavigateToLogin: () -> Unit
) {

    val imageUrl =
        "https://lh3.googleusercontent.com/aida-public/AB6AXuBXXYLYIIK77Q2qOsLdBtwsGCth4kB2UflzUBQWJ4EgHh5_0W5W2Xvqae-xcxZ-nnGJqlJKR5eJNQEPtncODSOgo-jb_pKD-qqFFIvGRpK-Q43OXHF9j5O_V_0D3WcMvCCaQxwVOthSVTXJBUkz-nXoRvFzTTcDY3c3lD3VAqHq4tVzaPdgH_brKnLcu8lXygGiBHXyGrjta3boX1cStxhLbnJLort2z6MZesYAvQCZc3QVqawTLu5VDJHO-8Gj9j-JgPVx9rEssE4"

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    val authViewModel: AuthViewModel = viewModel()

    val authState by authViewModel.authState.collectAsState()


    Box(Modifier.fillMaxSize()) {

        // 🔥 SAME BACKGROUND (DO NOT TOUCH)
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

        Box(
            Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0x331B110E),
                            Color(0x771B110E),
                            Color(0xCC1B110E),
                            Color(0xFF1B110E)
                        )
                    )
                )
        )

        Column {

            // 🔥 SAME TOP BAR
            Box(
                Modifier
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
                    "KARUNADA KALA",
                    fontFamily = Playfair,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 30.sp,
                    letterSpacing = 3.sp,
                    color = Color(0xFFD4AF37),
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }

        // 🔥 CONTENT
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp)
                .padding(top = 120.dp, bottom = 40.dp),
            verticalArrangement = Arrangement.Top
        ) {

           /* Text(
                "Create Account",
                fontFamily = Playfair,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 30.sp,
                color = Color(0xFFF2DED9),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )*/
            Text(
                text = "Create Account",
                fontFamily = Playfair,
                fontSize = 38.sp, // 🔥 increase
                fontWeight = FontWeight.SemiBold,
                lineHeight = 44.sp,
                textAlign = TextAlign.Center,
                color = Color(0xFFF2DED9),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(10.dp))

            /*Text(
                "Begin your cultural legacy.",
                fontFamily = Montserrat,
                fontSize = 15.sp,
                color = Color(0xFFDDC0B8),
                fontStyle = FontStyle.Normal,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.fillMaxWidth()
            )*/
            Text(
                "Begin your cultural legacy.",
                fontFamily = Montserrat,
                fontSize = 14.sp,
                fontStyle = FontStyle.Italic,
                color = Color(0xFFBFA89E), // 🔥 brighter than before
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(25.dp))

            Label("FULL NAME")
            SignupTextField(name, "Enter your full name") { name = it }

            Spacer(Modifier.height(28.dp))

            Label("EMAIL ADDRESS")
            SignupTextField(email, "email@example.com") { email = it }

            Spacer(Modifier.height(28.dp))

            Label("PASSWORD")
            SignupTextField(password, "••••••••") { password = it }

            Spacer(Modifier.height(28.dp))

            Label("CONFIRM PASSWORD")
            SignupTextField(confirmPassword, "••••••••") { confirmPassword = it }

            Spacer(Modifier.height(35.dp))

            Button(
                onClick = { if (
                    name.isNotEmpty() &&
                    email.isNotEmpty() &&
                    password.isNotEmpty() &&
                    confirmPassword.isNotEmpty()
                ) {

                    if (password == confirmPassword) {

                        authViewModel.signup(
                            name,
                            email,
                            password,

                            onSuccess = {

                                onNavigateToLogin()
                            }
                        )
                    }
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
                    "CREATE ACCOUNT",
                    letterSpacing = 3.sp,
                    fontSize = 12.sp,
                    color = Color.White
                )
            }

            Spacer(Modifier.height(48.dp))

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text("Already have an account? ", color = Color(0xFFDDC0B8))
                Text(
                    "Sign In",
                    color = Color(0xFFD4AF37),
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onNavigateToLogin() }
                )
            }

            Spacer(Modifier.height(20.dp))

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                HorizontalDivider(Modifier.width(50.dp), color = Color(0x33E9C349))
                Text(" ✦ ", color = Color(0xFFE9C349))
                HorizontalDivider(Modifier.width(50.dp), color = Color(0x33E9C349))
            }
        }
    }
}