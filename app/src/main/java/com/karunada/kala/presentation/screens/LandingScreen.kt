
package com.karunada.kala.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.karunada.kala.ui.theme.MaterialSymbolFont
import com.karunada.kala.ui.theme.Playfair

@Composable
fun LandingScreen(
    onEnterClick: () -> Unit
) {

    Box(modifier = Modifier.fillMaxSize()) {

        // ==============================
        // 🔥 BACKGROUND IMAGE
        // ==============================
        AsyncImage(
            model = "https://lh3.googleusercontent.com/aida-public/AB6AXuC2-1JB6ZWrWdXjHz3mmNcnHmPQ1CIuBHGvz1oJ3RtFoVEloCjyVyy6VncdnKKcwvLXJA6gwgIBjjuJa1ehYk26s4r-EQxgHIerFAqxY03a4imJ86AhkoHl3g10z7tI1ssFS0VZ4ko-rbIGVJDLEkNaDm18aNaySFMZcLo6rzu5VV828sIzcS2WKS4XVubKBpcTqsYYhTwixQXI7p5i0z96IjADQXXVW1qBtAQudb2JlpKz80F3O3I_phHT8U0x6OSS13qWzj_o2ho",
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = 1.12f
                    scaleY = 1.12f
                    alpha = 0.55f   // 🔥 balanced visibility
                }
        )

        // ==============================
        // 🔥 DARK GRADIENT OVERLAY
        // ==============================
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xCC140805),
                            Color(0x99140805),
                            Color(0xE6000000)
                        )
                    )
                )
        )

        // ==============================
        // 🔥 RADIAL EDGE DARK
        // ==============================
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color(0x88000000)
                        ),
                        radius = 800f
                    )
                )
        )

        // ==============================
        // 🔥 CONTENT
        // ==============================
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 0.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // ==============================
            // 🔥 ICON
            // ==============================
            Box(
                modifier = Modifier
                    .padding(8.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .background(Color(0x33150C09))
                    .border(
                        width = 0.6.dp,
                        color = Color(0xFFD4AF37).copy(alpha = 0.15f),
                        shape = RoundedCornerShape(28.dp)
                    )
                    .shadow(
                        elevation = 30.dp,
                        shape = RoundedCornerShape(28.dp),
                        ambientColor = Color(0xFFD4AF37).copy(alpha = 0.08f),
                        spotColor = Color(0xFFD4AF37).copy(alpha = 0.08f)
                    )
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {

                Box(
                    modifier = Modifier
                        .size(88.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(Color(0xFF140A06))
                        .border(
                            width = 1.dp,
                            color = Color(0xFFD4AF37).copy(alpha = 0.55f),
                            shape = RoundedCornerShape(19.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "temple_hindu",
                        fontFamily = MaterialSymbolFont,
                        fontSize = 42.sp,
                        color = Color(0xFFE0B84F),
                        style = TextStyle(
                            fontFeatureSettings = "liga"
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // ==============================
            // 🔥 TITLE
            // ==============================
            Text(
                text = "KARUNADA\nKALA",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontFamily = Playfair,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 70.sp,
                    lineHeight = 65.sp,
                    letterSpacing = 3.sp
                ),
                color = Color(0xFFFFD76A),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            // ==============================
            // 🔥 SUBTITLE
            // ==============================
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(1.dp)
                            .background(Color(0xFFD4AF37).copy(alpha = 0.4f))
                    )

                    Text(
                        text = "DISCOVER KARNATAKA’S",
                        fontSize = 14.sp,
                        letterSpacing = 5.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White.copy(alpha = 0.95f),
                        modifier = Modifier.padding(horizontal = 12.dp)
                    )

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(1.dp)
                            .background(Color(0xFFD4AF37).copy(alpha = 0.4f))
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "CULTURE",
                    fontSize = 15.sp,
                    letterSpacing = 6.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(48.dp))

            // ==============================
// 🔥 BEGIN JOURNEY (FINAL MATCH)
// ==============================
            Text(
                text = "Begin Journey",
                style = TextStyle(
                    fontFamily = Playfair,           // 🔥 MATCH DESIGN FONT FAMILY
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 18.sp,
                    letterSpacing = 1.2.sp           // 🔥 subtle spacing
                ),
                color = Color(0xFFE6D3B3),           // 🔥 warm gold-white (NOT plain white)
                modifier = Modifier.clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() }
                ) {
                    onEnterClick()
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

// ==============================
// 🔥 GOLD LINE (THINNER + SOFTER)
// ==============================
            Box(
                modifier = Modifier
                    .width(1.dp)                     // 🔥 thinner
                    .height(36.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFFD4AF37),
                                Color(0x00D4AF37)    // 🔥 fade out like web
                            )
                        )
                    )
            )
        }
    }
}


