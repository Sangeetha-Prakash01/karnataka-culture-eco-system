package com.karunada.kala.ui.components.student

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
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

private data class CategoryItem(
    val title: String,
    val lessons: String,
    val image: String,
    val gradient: List<Color>
)

@Composable
fun LearningCategorySection() {

    val categories = listOf(

        CategoryItem(
            "Dance",
            "12 Lessons",
            "https://images.unsplash.com/photo-1508804185872-d7badad00f7d",
            listOf(Color(0xFF3B184C), Color(0xFF241225))
        ),

        CategoryItem(
            "Music",
            "15 Lessons",
            "https://images.unsplash.com/photo-1511379938547-c1f69419868d",
            listOf(Color(0xFF0F5030), Color(0xFF12251B))
        ),

        CategoryItem(
            "Painting",
            "10 Lessons",
            "https://images.unsplash.com/photo-1513364776144-60967b0f800f",
            listOf(Color(0xFF15436D), Color(0xFF12202D))
        ),

        CategoryItem(
            "Heritage",
            "8 Lessons",
            "https://images.unsplash.com/photo-1524492412937-b28074a5d7da",
            listOf(Color(0xFF5B3510), Color(0xFF25160C))
        )
    )

    Column {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),

            horizontalArrangement = Arrangement.SpaceBetween,

            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Learning Categories",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "View All",
                color = GoldPrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            items(categories) { category ->

                Card(
                    modifier = Modifier.width(210.dp),
                    shape = RoundedCornerShape(30.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.Transparent
                    )
                ) {

                    Box(
                        modifier = Modifier
                            .background(
                                Brush.verticalGradient(
                                    category.gradient
                                )
                            )
                    ) {

                        Column(
                            modifier = Modifier.padding(20.dp)
                        ) {

                            AsyncImage(
                                model = category.image,
                                contentDescription = null,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(150.dp)
                                    .clip(RoundedCornerShape(22.dp)),
                                contentScale = ContentScale.Crop
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            Text(
                                text = category.title,
                                color = Color.White,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Text(
                                    text = category.lessons,
                                    color = Color(0xFFD8CAC2),
                                    fontSize = 15.sp
                                )

                                Box(
                                    modifier = Modifier
                                        .size(42.dp)
                                        .background(
                                            Color(0x33FFFFFF),
                                            RoundedCornerShape(50.dp)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {

                                    Icon(
                                        imageVector = Icons.Default.ArrowForward,
                                        contentDescription = null,
                                        tint = Color.White
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}