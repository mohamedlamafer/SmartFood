package com.example.smartfood

import java.io.Serializable

data class Restaurant(
    val name: String,
    val image: Int,
    val description: String,
    val rating: Double,
    val time: String,
    val categories: String
) : Serializable
