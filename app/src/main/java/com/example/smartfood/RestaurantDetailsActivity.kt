package com.example.smartfood
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.appcompat.app.AppCompatDelegate
class RestaurantDetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        AppCompatDelegate.setDefaultNightMode(
            if (ThemePrefs.isDark(this)) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_restaurant_details)
        val restaurant = intent.getSerializableExtra("restaurant") as Restaurant
        val imgRestaurant = findViewById<ImageView>(R.id.imgRestaurant)
        val tvName = findViewById<TextView>(R.id.tvName)
        val tvDescription = findViewById<TextView>(R.id.tvDescription)
        val tvInfo = findViewById<TextView>(R.id.tvInfo)
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        imgRestaurant.setImageResource(restaurant.image)
        tvName.text = restaurant.name
        tvDescription.text = restaurant.description
        tvInfo.text = "⏱ ${restaurant.time}   ⭐ ${restaurant.rating} (500+)"
        val tag1 = findViewById<TextView>(R.id.tag1)
        val tag2 = findViewById<TextView>(R.id.tag2)
        val cats = restaurant.categories.split("•")
        if (cats.isNotEmpty()) tag1.text = cats[0].trim()
        if (cats.size > 1) tag2.text = cats[1].trim()
        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
        val rvMeals = findViewById<RecyclerView>(R.id.rvMeals)
        val meals = MealData.meals.filter {
            it.restaurant == restaurant.name
        }
        rvMeals.layoutManager = LinearLayoutManager(this)
        rvMeals.adapter = MealDetailsAdapter(meals) { meal ->
            CartManager.addMeal(meal)
            Toast.makeText(this, "Added to cart", Toast.LENGTH_SHORT).show()
        }
    }
}