/*package com.karunada.kala.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Text



@Composable
fun UnderlineTextField(
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit
) {
    Column {

        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            textStyle = TextStyle(
                color = Color(0xFFF2DED9), // 🔥 correct light text
                fontSize = 15.sp,
                fontWeight = FontWeight.Normal
            ),
            modifier = Modifier.fillMaxWidth(),
            decorationBox = { innerTextField ->

                Column {

                    // 🔥 PERFECT FIELD CONTAINER
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0x401B110E)) // 🔥 VERY LIGHT dark overlay
                            .padding(horizontal = 14.dp, vertical = 16.dp) // 🔥 height + spacing
                    ) {

                        if (value.isEmpty()) {
                            Text(
                                placeholder,
                                color = Color(0xFF9E8C84), // 🔥 visible but soft
                                fontSize = 15.sp
                            )
                        }

                        innerTextField()
                    }

                    // 🔥 EXACT GOLD LINE
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(Color(0xFFE9C349))
                    )
                }
            }
        )
    }
}*/
package com.karunada.kala.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun UnderlineTextField(
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    isPassword: Boolean = false // 🔥 NEW
) {
    var passwordVisible by remember { mutableStateOf(false) }

    Column {

        BasicTextField(
            value = value,
            onValueChange = onValueChange,

            textStyle = TextStyle(
                color = Color(0xFFE6C7A9), // 🔥 warm readable beige (NOT white)
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium
            ),

            modifier = Modifier.fillMaxWidth(),

            decorationBox = { innerTextField ->

                Column {

                    // 🔥 FIELD CONTAINER (FIXED)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0x261B110E)) // 🔥 SOLID DARK (IMPORTANT FIX)
                            .padding(horizontal = 14.dp, vertical = 16.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Box(modifier = Modifier.weight(1f)) {

                                if (value.isEmpty()) {
                                    Text(
                                        text = placeholder,
                                        color = Color(0xFFBFA79D), // 🔥 muted placeholder
                                        fontSize = 15.sp
                                    )
                                }

                                innerTextField()
                            }

                            // 🔥 PASSWORD EYE ICON
                            if (isPassword) {
                                Icon(
                                    imageVector = if (passwordVisible)
                                        Icons.Default.VisibilityOff
                                    else
                                        Icons.Default.Visibility,

                                    contentDescription = null,
                                    tint = Color(0xFFBFA89E),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }

                    // 🔥 GOLD UNDERLINE (EXACT)
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(Color(0xFFE9C349))
                    )
                }
            }
        )
    }
}