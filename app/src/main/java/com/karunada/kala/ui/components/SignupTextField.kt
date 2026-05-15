package com.karunada.kala.ui.components
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SignupTextField(
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit
) {
    Column {

        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            textStyle = TextStyle(
                color = Color(0xFFF2DED9),
                fontSize = 16.sp
            ),
            modifier = Modifier.fillMaxWidth(),
            decorationBox = { innerTextField ->

                Column {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp) // 🔥 IMPORTANT (HTML match)
                    ) {

                        if (value.isEmpty()) {
                            androidx.compose.material3.Text(
                                placeholder,
                                color = Color(0xFF6E5C55),
                                fontSize = 15.sp
                            )
                        }

                        innerTextField()
                    }

                    // 🔥 ONLY UNDERLINE (NO BOX)
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(Color(0x55E9C349))
                    )
                }
            }
        )
    }
}