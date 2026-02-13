package com.example.smartfood

import java.io.Serializable

data class Meal(
    val name: String,
    val price: String,
    val image: Int,
    val rating: Double,
    val time: String,
    val restaurant: String
) : Serializable
