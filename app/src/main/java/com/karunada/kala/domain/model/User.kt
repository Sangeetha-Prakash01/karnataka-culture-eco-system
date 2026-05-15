package com.karunada.kala.domain.model

data class User(

    val uid: String = "",

    val name: String = "",

    val email: String = "",

    val role: String = "Visitor",

    val createdAt: Long = System.currentTimeMillis()
)
