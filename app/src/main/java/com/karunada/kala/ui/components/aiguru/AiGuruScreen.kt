package com.karunada.kala.ui.components.aiguru

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

import androidx.compose.runtime.*

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.unit.dp

import kotlinx.coroutines.launch

import com.karunada.kala.BuildConfig
import com.karunada.kala.network.*

import com.karunada.kala.ui.components.home.HomeTopBar
import com.karunada.kala.ui.theme.BackgroundDark

@Composable
fun AiGuruScreen() {

    ////////////////////////////////////////////////////////////
    // COROUTINE
    ////////////////////////////////////////////////////////////

    val scope = rememberCoroutineScope()

    ////////////////////////////////////////////////////////////
    // CHAT STATE
    ////////////////////////////////////////////////////////////

    var messages by remember {

        mutableStateOf(

            listOf(

                ChatMessage(

                    text =
                        "Namaskara! I am your AI Guru. Ask me anything about Karnataka heritage, arts, festivals, temples, traditions and culture.",

                    isUser = false
                )
            )
        )
    }

    ////////////////////////////////////////////////////////////
    // USER INPUT
    ////////////////////////////////////////////////////////////

    var userInput by remember {

        mutableStateOf("")
    }

    ////////////////////////////////////////////////////////////
    // LOADING
    ////////////////////////////////////////////////////////////

    var loading by remember {

        mutableStateOf(false)
    }

    ////////////////////////////////////////////////////////////
    // SEND MESSAGE
    ////////////////////////////////////////////////////////////

    fun sendMessage(question: String) {

        if (
            question.isBlank() ||
            loading
        ) return

        ////////////////////////////////////////////////////////
        // ADD USER MESSAGE
        ////////////////////////////////////////////////////////

        messages = messages + ChatMessage(

            text = question,

            isUser = true
        )

        ////////////////////////////////////////////////////////
        // CLEAR INPUT
        ////////////////////////////////////////////////////////

        userInput = ""

        ////////////////////////////////////////////////////////
        // START LOADING
        ////////////////////////////////////////////////////////

        loading = true

        ////////////////////////////////////////////////////////
        // API CALL
        ////////////////////////////////////////////////////////

        scope.launch {

            try {

                val response =

                    RetrofitClient.api.chat(

                        authorization =
                            "Bearer ${BuildConfig.OPENROUTER_API_KEY}",

                        request =

                            OpenRouterRequest(

                                model =
                                    "deepseek/deepseek-v4-flash:free",

                                messages = listOf(

                                    Message(

                                        role = "user",

                                        content =
                                            """
                                            You are AI Guru for Karnataka heritage app.

                                            Answer ONLY about:
                                            - Karnataka culture
                                            - Karnataka heritage
                                            - temples
                                            - festivals
                                            - dance
                                            - music
                                            - tourism
                                            - food
                                            - artisans
                                            - traditions

                                            Keep answers concise and elegant.

                                            User Question:
                                            $question
                                            """.trimIndent()
                                    )
                                )
                            )
                    )

                ////////////////////////////////////////////////////
                // SUCCESS
                ////////////////////////////////////////////////////

                if (response.isSuccessful) {

                    val aiText =

                        response.body()
                            ?.choices
                            ?.firstOrNull()
                            ?.message
                            ?.content

                            ?: "No response generated."

                    messages = messages + ChatMessage(

                        text = aiText,

                        isUser = false
                    )

                } else {

                    ////////////////////////////////////////////////////
                    // SHOW REAL ERROR
                    ////////////////////////////////////////////////////

                    val errorText =
                        response.errorBody()?.string()

                    messages = messages + ChatMessage(

                        text =
                            "OpenRouter Error:\n$errorText",

                        isUser = false
                    )
                }

            } catch (e: Exception) {

                ////////////////////////////////////////////////////
                // SHOW EXCEPTION
                ////////////////////////////////////////////////////

                e.printStackTrace()

                messages = messages + ChatMessage(

                    text =
                        "Exception:\n${e.message}",

                    isUser = false
                )
            }

            ////////////////////////////////////////////////////
            // STOP LOADING
            ////////////////////////////////////////////////////

            loading = false
        }
    }

    ////////////////////////////////////////////////////////////
    // MAIN UI
    ////////////////////////////////////////////////////////////

    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(

                Brush.verticalGradient(

                    colors = listOf(

                        Color.Black,
                        Color(0xFF090909),
                        Color(0xFF140907)
                    )
                )
            )
    ) {

        ////////////////////////////////////////////////////////
        // CONTENT
        ////////////////////////////////////////////////////////

        Column(

            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(
                    rememberScrollState()
                )
                .padding(bottom = 120.dp)
        ) {

            ////////////////////////////////////////////////////
            // TOP BAR
            ////////////////////////////////////////////////////

            HomeTopBar()

            Spacer(
                modifier = Modifier.height(4.dp)
            )

            ////////////////////////////////////////////////////
            // HERO
            ////////////////////////////////////////////////////

            AiHeroSection()

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            ////////////////////////////////////////////////////
            // SUGGESTIONS
            ////////////////////////////////////////////////////

            AiSuggestedSection(

                onSuggestionClick = {

                    sendMessage(it)
                }
            )

            Spacer(
                modifier = Modifier.height(22.dp)
            )

            ////////////////////////////////////////////////////
            // LOADING
            ////////////////////////////////////////////////////

            if (loading) {

                Box(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 18.dp),

                    contentAlignment =
                        Alignment.Center
                ) {

                    androidx.compose.material3.Text(

                        text = "AI Guru is thinking...",

                        color = Color.White
                    )
                }
            }

            ////////////////////////////////////////////////////
            // CHAT
            ////////////////////////////////////////////////////

            AiChatSection(

                messages = messages
            )

            Spacer(
                modifier = Modifier.height(30.dp)
            )
        }

        ////////////////////////////////////////////////////////
        // INPUT BAR
        ////////////////////////////////////////////////////////

        Box(

            modifier = Modifier
                .align(
                    Alignment.BottomCenter
                )
                .fillMaxWidth()
                .background(
                    BackgroundDark
                )
                .padding(

                    horizontal = 12.dp,
                    vertical = 10.dp
                )
        ) {

            AiInputBar(

                value = userInput,

                onValueChange = {

                    userInput = it
                },

                onSend = {

                    sendMessage(userInput)
                }
            )
        }
    }
}