package com.karunada.kala.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.karunada.kala.R
import com.karunada.kala.ui.theme.MaterialSymbolFont
import com.karunada.kala.ui.theme.Playfair
import com.karunada.kala.data.UserSession

data class UserType(
    val title: String,
    val subtitle: String,
    val icon: Int
)

@Composable
fun UserTypeSelectionScreen(
    onContinue: (String) -> Unit
) {

    val userTypes = listOf(

        /*UserType(
            "Student",
            "Learn Karnataka arts & culture",
            R.drawable.ic_student
        ),*/

        UserType(
            "Artisan",
            "Showcase traditional art",
            R.drawable.ic_artisan
        ),

        /*UserType(
            "Performer",
            "Manage performances & events",
            R.drawable.ic_performer
        ),*/

        UserType(
            "Organizer",
            "Organize cultural experiences",
            R.drawable.ic_organizer
        ),

        UserType(
            "Visitor",
            "Explore Karnataka heritage",
            R.drawable.ic_visitor
        ),

        /*UserType(
            "Supporter",
            "Support local artisans",
            R.drawable.ic_supporter
        )*/
    )

    var selectedRole by remember {
        mutableStateOf("Student")
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        ////////////////////////////////////////////////////////
        // BACKGROUND
        ////////////////////////////////////////////////////////

        Image(
            painter = painterResource(R.drawable.bg_role_selection),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.58f
        )

        ////////////////////////////////////////////////////////
        // OVERLAY
        ////////////////////////////////////////////////////////

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0x88120805),
                            Color(0xCC000000)
                        )
                    )
                )
        )

        ////////////////////////////////////////////////////////
        // CONTENT
        ////////////////////////////////////////////////////////

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp)
        ) {

            Spacer(modifier = Modifier.height(46.dp))

            ////////////////////////////////////////////////////
            // TEMPLE ICON
            ////////////////////////////////////////////////////

            Box(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .clip(RoundedCornerShape(22.dp))
                    .background(Color(0x22150C09))
                    .border(
                        width = 0.8.dp,
                        color = Color(0x55D4AF37),
                        shape = RoundedCornerShape(22.dp)
                    )
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "temple_hindu",
                    fontFamily = MaterialSymbolFont,
                    fontSize = 34.sp,
                    color = Color(0xFFE0B84F),
                    style = TextStyle(
                        fontFeatureSettings = "liga"
                    )
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            ////////////////////////////////////////////////////
            // TITLE
            ////////////////////////////////////////////////////

            Text(
                text = "KARUNADA KALA",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontFamily = Playfair,
                    fontWeight = FontWeight.Bold,
                    fontSize = 30.sp,
                    letterSpacing = 2.sp
                ),
                color = Color(0xFFFFD76A),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(26.dp))

            ////////////////////////////////////////////////////
            // WHO ARE YOU
            ////////////////////////////////////////////////////

            Text(
                text = "Who are you?",
                color = Color.White,
                fontSize = 34.sp,
                fontFamily = Playfair,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Choose your role to personalize your cultural journey.",
                color = Color.White.copy(alpha = 0.72f),
                fontSize = 14.sp,
                lineHeight = 22.sp,
                fontFamily = FontFamily.Default
            )

            Spacer(modifier = Modifier.height(24.dp))

            ////////////////////////////////////////////////////
            // USER TYPES
            ////////////////////////////////////////////////////

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = 18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(userTypes) { type ->

                    val isSelected = selectedRole == type.title

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(22.dp))
                            .background(
                                if (isSelected)
                                    Color(0x221F120A)
                                else
                                    Color(0x14100A07)
                            )
                            .border(
                                width = if (isSelected) 1.2.dp else 0.5.dp,
                                color = if (isSelected)
                                    Color(0xFFD4AF37)
                                else
                                    Color(0x33D4AF37),
                                shape = RoundedCornerShape(22.dp)
                            )
                            .clickable(
                                indication = null,
                                interactionSource = remember {
                                    MutableInteractionSource()
                                }
                            ) {
                                selectedRole = type.title
                            }
                            .padding(
                                horizontal = 14.dp,
                                vertical = 10.dp
                            ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        ////////////////////////////////////////////////////
                        // ICON
                        ////////////////////////////////////////////////////

                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(Color(0x221A120A))
                                .border(
                                    width = 0.7.dp,
                                    color = Color(0x44D4AF37),
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {

                            Image(
                                painter = painterResource(type.icon),
                                contentDescription = null,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        ////////////////////////////////////////////////////
                        // TEXT
                        ////////////////////////////////////////////////////

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(
                                text = type.title,
                                color = Color(0xFFFFD76A),
                                fontSize = 18.sp,
                                fontFamily = Playfair,
                                fontWeight = FontWeight.SemiBold
                            )

                            Spacer(modifier = Modifier.height(2.dp))

                            Text(
                                text = type.subtitle,
                                color = Color.White.copy(alpha = 0.65f),
                                fontSize = 10.sp,
                                lineHeight = 18.sp,
                                fontFamily = FontFamily.Default
                            )
                        }
                    }
                }
            }

            ////////////////////////////////////////////////////
            // BUTTON
            ////////////////////////////////////////////////////

            Button(
                onClick = {
                    // 🔥 SAVE SELECTED ROLE
                    UserSession.selectedRole = selectedRole

                    // 🔥 CONTINUE
                    onContinue(selectedRole)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFD97A4A)
                )
            ) {

                Text(
                    text = "CONTINUE",
                    fontSize = 14.sp,
                    letterSpacing = 2.sp,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(18.dp))
        }
    }
}