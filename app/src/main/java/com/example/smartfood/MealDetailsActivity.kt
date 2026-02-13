package com.example.smartfood

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
class MealDetailsActivity : AppCompatActivity() {

    private var quantity = 1
    private var priceUnit = 0.0

    private lateinit var tvPrice: TextView
    private lateinit var btnAdd: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        AppCompatDelegate.setDefaultNightMode(
            if (ThemePrefs.isDark(this)) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_meal_details)

        val meal = intent.getSerializableExtra("meal") as Meal

        val img = findViewById<ImageView>(R.id.imgMeal)
        val name = findViewById<TextView>(R.id.tvName)
        val desc = findViewById<TextView>(R.id.tvDesc)
        val rating = findViewById<TextView>(R.id.tvRating)
        val qty = findViewById<TextView>(R.id.tvQty)
        val btnPlus = findViewById<ImageView>(R.id.btnPlus)
        val btnMinus = findViewById<ImageView>(R.id.btnMinus)
        val tvTime = findViewById<TextView>(R.id.tvTime)
        val btnBack = findViewById<ImageView>(R.id.btnBack)

        btnAdd = findViewById(R.id.btnAdd)
        tvPrice = findViewById(R.id.tvPrice)


        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        img.setImageResource(meal.image)
        name.text = meal.name
        desc.text = "Delicious ${meal.name} prepared with love"
        rating.text = "⭐ ${meal.rating}"
        tvTime.text = "⏱ ${meal.time}"

        priceUnit = meal.price.replace("$", "").toDouble()
        qty.text = quantity.toString()

        updateButton()

        btnPlus.setOnClickListener {
            quantity++
            qty.text = quantity.toString()
            updateButton()
        }

        btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                qty.text = quantity.toString()
                updateButton()
            }
        }

        btnAdd.setOnClickListener {
            repeat(quantity) {
                CartManager.addMeal(meal)
            }
            finish()
        }
    }

    private fun updateButton() {
        val total = priceUnit * quantity
        btnAdd.text = "Add to cart ($%.2f)".format(total)
        tvPrice.text = "$%.2f".format(total)
    }
}
