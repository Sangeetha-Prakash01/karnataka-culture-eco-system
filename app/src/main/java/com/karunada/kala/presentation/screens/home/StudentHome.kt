package com.karunada.kala.presentation.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp

import com.karunada.kala.ui.theme.BackgroundDark
import com.karunada.kala.ui.theme.BackgroundDeep

import com.karunada.kala.ui.components.home.HomeTopBar

import com.karunada.kala.ui.components.student.StudentGreetingSection
import com.karunada.kala.ui.components.student.StudentHeroSection
import com.karunada.kala.ui.components.student.StudentProgressSection
import com.karunada.kala.ui.components.student.LearningCategorySection
import com.karunada.kala.ui.components.student.StudentGoalSection

@Composable
fun StudentHome() {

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
            .verticalScroll(rememberScrollState())
    ) {

        Spacer(modifier = Modifier.height(14.dp))

        HomeTopBar()

        Spacer(modifier = Modifier.height(14.dp))

        StudentGreetingSection()

        Spacer(modifier = Modifier.height(16.dp))

        StudentHeroSection()

        Spacer(modifier = Modifier.height(16.dp))

        StudentProgressSection()

        Spacer(modifier = Modifier.height(22.dp))

        LearningCategorySection()

        Spacer(modifier = Modifier.height(22.dp))

        StudentGoalSection()

        Spacer(modifier = Modifier.height(110.dp))
    }
}