package com.example.smartfood

object CartManager {

    private val items = mutableListOf<CartItem>()

    fun getItems(): List<CartItem> = items

    fun remove(meal: Meal) {
        items.removeAll {
            it.meal.name == meal.name && it.meal.restaurant == meal.restaurant
        }
    }

    fun addMeal(meal: Meal) {
        val existing = items.find { it.meal.name == meal.name && it.meal.restaurant == meal.restaurant }
        if (existing != null) {
            existing.quantity += 1
        } else {
            items.add(CartItem(meal, 1))
        }
    }

    fun increase(meal: Meal) {
        items.find { it.meal.name == meal.name && it.meal.restaurant == meal.restaurant }?.let {
            it.quantity += 1
        }
    }

    fun decrease(meal: Meal) {
        val item = items.find { it.meal.name == meal.name && it.meal.restaurant == meal.restaurant } ?: return
        item.quantity -= 1
        if (item.quantity <= 0) items.remove(item)
    }

    fun clear() {
        items.clear()
    }

    private fun parsePrice(price: String): Double {
        return price.replace("$", "").trim().toDoubleOrNull() ?: 0.0
    }

    fun getTotal(): Double {
        return items.sumOf { parsePrice(it.meal.price) * it.quantity }
    }
}
