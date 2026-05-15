package com.karunada.kala.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

import com.karunada.kala.ui.components.explore.ExploreHeader
import com.karunada.kala.ui.components.explore.HeritageCard

import com.karunada.kala.ui.components.home.HomeTopBar

@Composable
fun ExploreScreen(

    onCategoryClick: (String) -> Unit

) {

    ////////////////////////////////////////////////////////////
    // BACKGROUND
    ////////////////////////////////////////////////////////////

    val background =
        Color(0xFF1C1A17)

    ////////////////////////////////////////////////////////////
    // MAIN UI
    ////////////////////////////////////////////////////////////

    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(background)
    ) {

        LazyColumn(

            modifier = Modifier.fillMaxSize(),

            contentPadding = PaddingValues(
                bottom = 16.dp
            ),

            verticalArrangement =
                Arrangement.spacedBy(8.dp)
        ) {

            ////////////////////////////////////////////////////
            // TOP BAR
            ////////////////////////////////////////////////////

            item {

                HomeTopBar()
            }

            ////////////////////////////////////////////////////
            // HEADER
            ////////////////////////////////////////////////////

            item {

                ExploreHeader()
            }

            ////////////////////////////////////////////////////
            // HERITAGE CARDS
            ////////////////////////////////////////////////////

            items(

                getExploreItems()

            ) { item ->

                HeritageCard(

                    imageUrl =
                        item.imageUrl,

                    label =
                        item.label,

                    title =
                        item.title,

                    onClick = {

                        onCategoryClick(
                            item.title
                        )
                    }
                )
            }

            ////////////////////////////////////////////////////
            // BOTTOM SPACE
            ////////////////////////////////////////////////////

            item {

                Spacer(
                    modifier = Modifier.height(120.dp)
                )
            }
        }
    }
}

////////////////////////////////////////////////////////////
// MODEL
////////////////////////////////////////////////////////////

data class ExploreItem(

    val title: String,

    val label: String,

    val imageUrl: String
)

////////////////////////////////////////////////////////////
// STATIC DISCOVERY DATA
////////////////////////////////////////////////////////////

fun getExploreItems(): List<ExploreItem> {

    return listOf(

        ////////////////////////////////////////////////////////
        // MUSIC
        ////////////////////////////////////////////////////////

        ExploreItem(

            title = "Music",

            label = "Aural Traditions",

            imageUrl =
                "https://lh3.googleusercontent.com/aida-public/AB6AXuDHPUVKslbvkTV-YmXEZBgZFIYRxQE2Pv9b0CYnknTDxtsHK5Qlv7Wm_pM3xY11O9Vo2G4urA-XZtGpEOvrkrt-Q96ruEYoPrKo4djB4evnccK7OJ2Vs0ch1wz70VaDRHC3lFzJsG7TqVdPWDr6I9ow5TlL8rSUwCMPVNwBpr-YAYz59jdGMdSkV850NBVmyF8zdM-yLHrDSqgBvgW8orRTcQhPrWYkGtA5vBcxqYcMWihuvYzOYpoAF4CnkEAjRDcXTQwcppZ8qwY"
        ),

        ////////////////////////////////////////////////////////
        // DANCE
        ////////////////////////////////////////////////////////

        ExploreItem(

            title = "Dance",

            label = "The Rhythm of Life",

            imageUrl =
                "https://lh3.googleusercontent.com/aida-public/AB6AXuBzmWlYl9Tx8fBpj6Cf6aaeQ19qeDZr0m0WYhCs30oECmNLU2HKUVMdMnVeLKJBG9iqZVl0adOaND7IDPwQ406YXF6HszGPPhP5H_fKWs_Qakg2MX9-3yO-XD2JGXskX9lqbTwnztMagibWhP7PI6bRvx1OhRg0V5ErIWhRwTUY0goI8N2LVP5NxtTcqyrxwogU2UDUc0J4v3FINJTnczNtqAVfJ2Ulzlycp_RUNA3kwOo1fb9x5puZrDPv7c8tWpjaIvGoNq61AIk"
        ),

        ////////////////////////////////////////////////////////
        // THEATRE
        ////////////////////////////////////////////////////////

        ExploreItem(

            title = "Theatre",

            label = "Ancient Echoes",

            imageUrl =
                "https://lh3.googleusercontent.com/aida-public/AB6AXuBdG0V13gJGbGTNmSfbaQUKfwSWDwdK5Ybn8WNaan8Y2CPI-pbIxF7L0Sp7J8YGVli9funeM2g9nCfL3idNjdjS0Q8JJdJ3RXyW33YKSNeLQWTWLHt7O4jCjzoflh7kWBcKOzDzQiiMvY121__4yPWaVpIYXFvfhjQAs3ySkkALYO7yq4XdF0PnU9YGH_xQYTo4iV9rO3wzlQlEDJXB2TgbCT-DJgboFb2oStp-PNMJHwAk0FKl0D6cZ-Y9O3jF1DcH8qpCV5TH3Ts"
        ),

        ////////////////////////////////////////////////////////
        // FESTIVALS
        ////////////////////////////////////////////////////////

        ExploreItem(

            title = "Festivals",

            label = "Collective Joy",

            imageUrl =
                "https://lh3.googleusercontent.com/aida-public/AB6AXuBy2VBfqtyqBXkLyHSCD7yGshsuuYBKHrcCZ3yO0w21dwxCyvBfZoX5M0Y26E_314OchJS9P0TMH2g2VFTczVHdIU7EoAWVlyfwpwWVz0A9VXQwyq9M0KMbmmPtYk0poBlPvYi5Ti_5esytc4Dhz7ZoFvyGI2vfpae6zgtxaffhnD4ZvmrAymIuaowD6qeKHQoM-wM-ixfGhuOdqyOjMt7S_xyNx0WTfx24Yqw73ODK9fw63BxMk-Ae3h-im19uv6z2v7E9oCwPl98"
        ),

        ////////////////////////////////////////////////////////
        // CRAFTS
        ////////////////////////////////////////////////////////

        ExploreItem(

            title = "Crafts",

            label = "Handcrafted Legacy",

            imageUrl =
                "https://lh3.googleusercontent.com/aida-public/AB6AXuDYEDUoq2yZI8nhaoXtgeUz4unZP-dZoRXHp6LTy5HRxbpFBGkAIqc75w8KVXpMuj_1xr5MYPzq_BRVtMvbjUJkqemMLXe4BOfexa5CeYKkAtfugjTMERff_KjIWx13fr6aoh5McTQnjMob1NxLkff_B4iimlzlw6tY0FAEkGzlGFR6bw1MgA63kD8kSccufI99ya16P4QqX-XG4bArKEiLWQna52ByColcQu3dHqdiBh4t3iZX1mhMxEz-4MG1Lm6Dp--H5jsY2W8"
        )
    )
}