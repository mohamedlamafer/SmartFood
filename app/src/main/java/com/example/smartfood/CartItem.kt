package com.example.smartfood

data class CartItem(
    val meal: Meal,
    var quantity: Int = 1
)
