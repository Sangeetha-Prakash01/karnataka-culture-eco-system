package com.karunada.kala.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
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
import coil.compose.AsyncImage
import com.karunada.kala.data.DummyData
import com.karunada.kala.presentation.viewmodel.MainViewModel

@Composable
fun ArtDetailScreen(
    artId: String,
    viewModel: MainViewModel,
    onBack: () -> Unit
) {

    val art = DummyData.artForms.find { it.id == artId }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0E0E0E))
            .verticalScroll(rememberScrollState())
    ) {

        // 🔥 HERO IMAGE
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
        ) {

            AsyncImage(
                model = art?.imageUrl,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // Gradient overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.8f)
                            )
                        )
                    )
            )

            // Back Button
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .padding(16.dp)
                    .align(Alignment.TopStart)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, tint = Color.White)
            }

            // Title
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(20.dp)
            ) {
                Text(
                    text = art?.name ?: "",
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = art?.region ?: "",
                    color = Color.Gray,
                    fontSize = 14.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 🔥 DESCRIPTION
        Column(modifier = Modifier.padding(horizontal = 20.dp)) {

            Text(
                text = "About",
                color = Color(0xFFD4AF37),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = art?.description ?: "A traditional art form of Karnataka with rich cultural significance.",
                color = Color.LightGray,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 🔥 INFO CARDS
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {

                InfoBox(title = "Region", value = art?.region ?: "")
                InfoBox(title = "Category", value = "Traditional Art")
            }

            Spacer(modifier = Modifier.height(32.dp))

            // 🔥 CTA BUTTON
            Button(
                onClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD4AF37))
            ) {
                Text("Experience Now", color = Color.Black, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

////////////////////////////////////////////////////////////
// INFO BOX COMPONENT
////////////////////////////////////////////////////////////

@Composable
fun InfoBox(title: String, value: String) {
    Column(
        modifier = Modifier
            .background(Color(0xFF1A1A1A), RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Text(title, color = Color.Gray, fontSize = 12.sp)
        Text(value, color = Color.White, fontWeight = FontWeight.Bold)
    }
}