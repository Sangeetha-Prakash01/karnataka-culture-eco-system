package com.karunada.kala.presentation.screens.artisan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*

import androidx.compose.material3.Text

import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.karunada.kala.ui.components.home.HomeTopBar

import com.karunada.kala.ui.theme.BackgroundDark
import com.karunada.kala.ui.theme.BackgroundDeep

@Composable
fun ArtisanProductsScreen(

    padding: PaddingValues

) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(

                Brush.verticalGradient(

                    colors = listOf(

                        BackgroundDark,
                        BackgroundDeep
                    )
                )
            )
            .padding(padding)
    ) {



        HomeTopBar()

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Products Marketplace",
            color = Color.White,
            fontSize = 28.sp
        )
    }
}
