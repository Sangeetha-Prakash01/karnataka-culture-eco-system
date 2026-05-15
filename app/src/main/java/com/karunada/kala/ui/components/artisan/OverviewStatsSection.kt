package com.karunada.kala.ui.components.artisan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.karunada.kala.domain.model.Artisan
import com.karunada.kala.ui.theme.GoldPrimary

@Composable
fun OverviewStatsSection(

    artisan: Artisan

) {

    Column {

        //////////////////////////////////////////////////////
        // FIRST ROW
        //////////////////////////////////////////////////////

        Row(
            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement =
                Arrangement.spacedBy(14.dp)
        ) {

            StatsCard(
                number = artisan.totalWorkshops.toString(),

                label = "Workshops",

                modifier = Modifier.weight(1f)
            )

            StatsCard(
                number = artisan.totalRegistrations.toString(),

                label = "Registrations",

                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        //////////////////////////////////////////////////////
        // SECOND ROW
        //////////////////////////////////////////////////////

        Row(
            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement =
                Arrangement.spacedBy(14.dp)
        ) {

            StatsCard(
                number = artisan.totalProducts.toString(),

                label = "Products",

                modifier = Modifier.weight(1f)
            )

            StatsCard(
                number = artisan.totalOrders.toString(),

                label = "Orders",

                modifier = Modifier.weight(1f)
            )
        }
    }
}

////////////////////////////////////////////////////////////
// STATS CARD
////////////////////////////////////////////////////////////

@Composable
fun StatsCard(

    number: String,

    label: String,

    modifier: Modifier = Modifier

) {

    Card(
        modifier = modifier.height(120.dp),

        shape = RoundedCornerShape(20.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E120F)
        )
    ) {

        Column(
            modifier = Modifier.fillMaxSize(),

            verticalArrangement =
                Arrangement.Center,

            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            Text(
                text = number,

                color = GoldPrimary,

                fontWeight = FontWeight.Bold,

                fontSize = 30.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = label,

                color = Color.White,

                fontSize = 14.sp
            )
        }
    }
}