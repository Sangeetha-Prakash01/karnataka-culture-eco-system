package com.karunada.kala.ui.components.artisan

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Store
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.karunada.kala.ui.theme.GoldPrimary

@Composable
fun QuickActionGrid() {

    Column {

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            ActionButton(
                "Workshop",
                Icons.Default.Event
            )

            ActionButton(
                "Product",
                Icons.Default.Store
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            ActionButton(
                "Registrations",
                Icons.Default.People
            )

            ActionButton(
                "Edit Profile",
                Icons.Default.Add
            )
        }
    }
}

@Composable
fun ActionButton(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {

    Button(
        onClick = { },

        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),

        shape = RoundedCornerShape(18.dp),

        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF2B1B16)
        )
    ) {

        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = GoldPrimary
        )

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = title,
            color = Color.White
        )
    }
}