package com.karunada.kala.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.karunada.kala.presentation.viewmodel.MainViewModel

@Composable
fun FavoritesScreen(
    viewModel: MainViewModel,
    onNavigateToDetail: (String) -> Unit
) {
    val favorites = viewModel.favorites

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "My Collection",
            style = MaterialTheme.typography.displayMedium,
            fontSize = 32.sp
        )

        Text(
            text = "SAVED CULTURAL HERITAGES",
            style = MaterialTheme.typography.labelSmall,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (favorites.isEmpty()) {
            EmptyFavorites()
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(24.dp),
                contentPadding = PaddingValues(bottom = 100.dp)
            ) {
                items(favorites) { art ->
                    DiscoveryCard(
                        title = art.name,
                        imageUrl = art.imageUrl,
                        onClick = { onNavigateToDetail(art.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun EmptyFavorites() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            Icons.Default.Favorite,
            contentDescription = null,
            modifier = Modifier.size(80.dp),
            tint = Color.LightGray.copy(alpha = 0.3f)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Your collection is empty",
            style = MaterialTheme.typography.titleLarge,
            color = Color.LightGray
        )

        Text(
            text = "Save art forms that inspire you.",
            style = MaterialTheme.typography.bodyLarge,
            color = Color.Gray
        )
    }
}