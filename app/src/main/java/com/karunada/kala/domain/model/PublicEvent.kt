package com.karunada.kala.domain.model

data class PublicEvent(

    val eventId: String = "",

    val artisanId: String = "",

    val category: String = "",

    val title: String = "",

    val subtitle: String = "",

    val description: String = "",

    val imageUrl: String = "",

    val date: String = "",

    val location: String = "",

    val attire: String = "",

    val tags: List<String> = emptyList()
)
