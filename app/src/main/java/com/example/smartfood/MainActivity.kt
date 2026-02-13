package com.example.smartfood
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.appcompat.app.AppCompatDelegate
class MainActivity : AppCompatActivity() {
    private lateinit var bestPager: ViewPager2
    private val handler = Handler(Looper.getMainLooper())
    private var currentPage = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        AppCompatDelegate.setDefaultNightMode(
            if (ThemePrefs.isDark(this)) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val btnCart = findViewById<ImageView>(R.id.btnCart)
        btnCart.setOnClickListener {
            startActivity(Intent(this, PanierActivity::class.java))
        }
        bestPager = findViewById(R.id.bestPager)
        val bestItems = listOf(
            BestPagerAdapter.BestItem(
                R.drawable.food_burger,
                "Yummy Burger",
                "Most ordered this week",
                4.8,
                "15-25 min"
            ),
            BestPagerAdapter.BestItem(
                R.drawable.cat_pizza,
                "Hot Pizza",
                "Customer favorite",
                4.6,
                "20-30 min"
            ),
            BestPagerAdapter.BestItem(
                R.drawable.chicken,
                "Crispy Chicken",
                "Top rated meal",
                4.7,
                "18-28 min"
            )
        )
        bestPager.adapter = BestPagerAdapter(bestItems)
        startAutoSlide(bestItems.size)
        val rvRestaurants = findViewById<RecyclerView>(R.id.rvRestaurants)
        val restaurants = RestaurantData.restaurants
        rvRestaurants.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvRestaurants.adapter = RestaurantsAdapter(restaurants) { restaurant ->
            val intent = Intent(this, RestaurantDetailsActivity::class.java)
            intent.putExtra("restaurant", restaurant)
            startActivity(intent)
        }
        val rvPopularMeals = findViewById<RecyclerView>(R.id.rvPopularMeals)
        val popularMeals = listOf(
            Meal(
                "Big Mac",
                "$6.50",
                R.drawable.food_burger,
                4.7,
                "15-25 min",
                "McDonald's"
            ),
            Meal(
                "Zinger Burger",
                "$7.00",
                R.drawable.chicken,
                4.6,
                "20-30 min",
                "KFC"
            ),
            Meal(
                "Pepperoni Pizza",
                "$9.00",
                R.drawable.cat_pizza,
                4.8,
                "25-35 min",
                "Pizza Hut"
            )
        )
        rvPopularMeals.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvPopularMeals.adapter = PopularMealsAdapter(popularMeals)
        val dealsPager = findViewById<androidx.viewpager2.widget.ViewPager2>(R.id.dealsPager)
        val deals = listOf(
            Deal("20% OFF", "On your first order", "⏰ Limited"),
            Deal("Free Delivery", "For orders over $10", "🔥 Today"),
            Deal("Buy 1 Get 1", "Selected meals only", "🎁 Special")
        )
        dealsPager.adapter = DealsPagerAdapter(deals)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        bottomNav.selectedItemId = R.id.nav_home
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_restaurants -> {
                    startActivity(Intent(this, RestaurantsActivity::class.java))
                    false
                }
                R.id.nav_cart -> {
                    startActivity(Intent(this, PanierActivity::class.java))
                    false
                }
                R.id.nav_settings -> {
                    startActivity(Intent(this, SettingsActivity::class.java))
                    false
                }
                else -> false
            }
        }
    }
    private fun startAutoSlide(size: Int) {
        val runnable = object : Runnable {
            override fun run() {
                if (currentPage == size) currentPage = 0
                bestPager.setCurrentItem(currentPage++, true)
                handler.postDelayed(this, 3000)
            }
        }
        handler.postDelayed(runnable, 3000)
    }
    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacksAndMessages(null)
    }
}