package com.karunada.kala.ui.components.student

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.People
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

import com.karunada.kala.ui.theme.GoldPrimary

data class EventItem(
    val title: String,
    val location: String,
    val attendees: String,
    val imageUrl: String
)

@Composable
fun UpcomingEventsSection() {

    val events = listOf(

        EventItem(
            title = "Mysuru Cultural Festival",
            location = "Mysuru Palace",
            attendees = "2.4K Interested",
            imageUrl = "https://images.unsplash.com/photo-1492684223066-81342ee5ff30"
        ),

        EventItem(
            title = "Yakshagana Night",
            location = "Udupi",
            attendees = "1.1K Interested",
            imageUrl = "https://images.unsplash.com/photo-1503095396549-807759245b35"
        ),

        EventItem(
            title = "Temple Heritage Walk",
            location = "Hampi",
            attendees = "870 Interested",
            imageUrl = "https://images.unsplash.com/photo-1524492412937-b28074a5d7da"
        )
    )

    Column {

        ////////////////////////////////////////////////////////////
        // HEADER
        ////////////////////////////////////////////////////////////

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),

            horizontalArrangement = Arrangement.SpaceBetween,

            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Upcoming Events",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "See All",
                color = GoldPrimary,
                fontSize = 14.sp
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        ////////////////////////////////////////////////////////////
        // EVENTS LIST
        ////////////////////////////////////////////////////////////

        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            items(events) { event ->

                EventCard(event)
            }
        }
    }
}

@Composable
fun EventCard(
    event: EventItem
) {

    Card(
        modifier = Modifier
            .width(300.dp),

        shape = RoundedCornerShape(30.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {

        Column(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF2A1814),
                            Color(0xFF19110E)
                        )
                    )
                )
        ) {

            ////////////////////////////////////////////////////////
            // EVENT IMAGE
            ////////////////////////////////////////////////////////

            AsyncImage(
                model = event.imageUrl,

                contentDescription = null,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(
                        RoundedCornerShape(
                            topStart = 30.dp,
                            topEnd = 30.dp
                        )
                    ),

                contentScale = ContentScale.Crop
            )

            ////////////////////////////////////////////////////////
            // CONTENT
            ////////////////////////////////////////////////////////

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = event.title,
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                ////////////////////////////////////////////////////
                // LOCATION
                ////////////////////////////////////////////////////

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = GoldPrimary,
                        modifier = Modifier.size(18.dp)
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(
                        text = event.location,
                        color = Color(0xFFD0C0B7),
                        fontSize = 13.sp
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                ////////////////////////////////////////////////////
                // ATTENDEES
                ////////////////////////////////////////////////////

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Default.People,
                        contentDescription = null,
                        tint = GoldPrimary,
                        modifier = Modifier.size(18.dp)
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(
                        text = event.attendees,
                        color = Color(0xFFD0C0B7),
                        fontSize = 13.sp
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                ////////////////////////////////////////////////////
                // BUTTON
                ////////////////////////////////////////////////////

                Button(
                    onClick = { },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(18.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = GoldPrimary
                    )
                ) {

                    Text(
                        text = "Explore Event",
                        color = Color.Black,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
