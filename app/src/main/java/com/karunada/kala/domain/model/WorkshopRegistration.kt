package com.karunada.kala.domain.model

data class WorkshopRegistration(

    val registrationId: String = "",

    val workshopId: String = "",

    val workshopTitle: String = "",

    val artisanId: String = "",

    val userId: String = "",

    val attendeeName: String = "",

    val attendeeEmail: String = "",

    val seats: Int = 1,

    val timestamp: Long =
        System.currentTimeMillis()
)
