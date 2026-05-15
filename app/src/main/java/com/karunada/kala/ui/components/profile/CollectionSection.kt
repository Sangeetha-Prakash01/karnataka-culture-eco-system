package com.karunada.kala.ui.components.profile

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.karunada.kala.ui.theme.GoldPrimary
import com.karunada.kala.ui.theme.Playfair

@Composable
fun CollectionSection(
    onNavigateToFavorites: () -> Unit
) {

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {

        // 🔥 SMALL LABEL
        Text(
            text = "YOUR COLLECTION",
            color = GoldPrimary,
            fontSize = 12.sp,
            letterSpacing = 2.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Default,
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Spacer(modifier = Modifier.height(22.dp))

        // 🔥 TITLE ROW
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {

            Text(
                text = "Saved\nExhibitions",
                color = Color.White,
                fontSize = 42.sp,
                lineHeight = 44.sp,
                fontFamily = Playfair,
                fontWeight = FontWeight.Medium
            )

            Column(
                horizontalAlignment = Alignment.End
            ) {

                Text(
                    text = "VIEW",
                    color = GoldPrimary,
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Default,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "ALL",
                    color = GoldPrimary,
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Default,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(34.dp))

        // 🔥 EXHIBITION CARDS
        ExhibitionCard(
            imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuA01KG7AgciXqlUICfXbPyWdJeSfrwMqLLDSapQykGrog_0xlu1zeTnfo8_k5NSV7okOynsuQgfI4-weVNOrUr_vebKOlnfXugduIUxfyQYRTcTNU6voNg3LPB7I4ia1H_3TqRhOHODn_D56iGVpRrRY3lxSjPEQbRQauM3K_SsEuUpemkuo_mjnPpxWMUivWmbM048-K6Fg0hce8poulBrcymHjUYiNUyuF55qg1Zwm65820Ric6BAqeN9m5xNwmPC3v9wLhN_QtI",
            category = "TEXTILES",
            title = "The Silk of Kings",
            description = "Exploring the 500-year history of royal silk weaving in the heart of Karnataka."
        )

        Spacer(modifier = Modifier.height(26.dp))

        ExhibitionCard(
            imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuCkE__qzFmw9ac1gEAAxTA_PiPyvpTA6MpZMHLXuYZyUbL84XPtifBtD1jEvQKlFpVNTZ5eDE7zxZS9UxDsWjXh1KmA-R4GHb2atzCN3E8QiKm7YzRZtZy1i-VlaBBZFpMuyfqK58qS_RBuYyuV0ocUu3l8uRM7Nk5X1NT3Be8trC3YQ58UL8-80dDwkOC8UREA8SrGTlxSHLpFZTVNw2W1VqGYis_Uf349c5KLE9s7V3CgHpra0HIMB3xluheSuNHvDtO3S77RxtA",
            category = "ARCHITECTURE",
            title = "Stone Symphonies",
            description = "A photographic journey through the rhythmic carvings of the ancient temples."
        )
    }
}
