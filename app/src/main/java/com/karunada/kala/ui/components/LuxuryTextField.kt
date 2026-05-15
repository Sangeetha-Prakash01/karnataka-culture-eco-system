package com.karunada.kala.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LuxuryTextField(
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    isPassword: Boolean = false,
    passwordVisible: Boolean = false,
    onTogglePassword: () -> Unit = {}
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,

        placeholder = {
            Text(
                text = placeholder,
                color = Color(0xFFDDC0B8)
            )
        },

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(50),

        visualTransformation =
            if (isPassword && !passwordVisible)
                PasswordVisualTransformation()
            else
                VisualTransformation.None,

        trailingIcon = {
            if (isPassword) {
                IconButton(onClick = onTogglePassword) {
                    Icon(
                        imageVector =
                            if (passwordVisible)
                                Icons.Default.Visibility
                            else
                                Icons.Default.VisibilityOff,
                        contentDescription = "Toggle Password",
                        tint = Color(0xFFDDC0B8)
                    )
                }
            }
        },

        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,

            focusedIndicatorColor = Color(0x66E9C349),   // gold line
            unfocusedIndicatorColor = Color(0x3356423C),

            cursorColor = Color(0xFFE9C349),

            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,

            focusedPlaceholderColor = Color(0xFFDDC0B8),
            unfocusedPlaceholderColor = Color(0xFFDDC0B8)
        )
    )
}
@Composable
fun Label(text: String) {
    Text(
        text,
        color = Color(0xFFE9C349),
        fontSize = MaterialTheme.typography.labelSmall.fontSize,
        letterSpacing = 2.sp
    )
}
@Composable
fun UnderlineTextField(
    value: String,
    onChange: (String) -> Unit
) {
    Column {
        BasicTextField(
            value = value,
            onValueChange = onChange,
            modifier = Modifier.fillMaxWidth(),
            textStyle = LocalTextStyle.current.copy(color = Color.White)
        )
        HorizontalDivider(
            color = Color(0x66E9C349),
            thickness = 1.dp
        )
    }
}