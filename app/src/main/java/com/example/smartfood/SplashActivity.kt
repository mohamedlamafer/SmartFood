package com.example.smartfood

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import androidx.appcompat.app.AppCompatDelegate
class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        AppCompatDelegate.setDefaultNightMode(
            if (ThemePrefs.isDark(this)) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val viewPager = findViewById<ViewPager2>(R.id.viewPager)
        val btnNext = findViewById<Button>(R.id.btnNext)
        val btnSkip = findViewById<Button>(R.id.btnSkip)

        val pages = listOf(
            OnboardingItem(
                R.drawable.onboard1,
                "Find Food You Love",
                "Discover the best restaurants near you"
            ),
            OnboardingItem(
                R.drawable.onboard2,
                "Fast Delivery",
                "Get your food delivered quickly"
            ),
            OnboardingItem(
                R.drawable.onboard3,
                "Live Tracking",
                "Track your order in real time"
            )
        )

        viewPager.adapter = OnboardingAdapter(pages)

        btnNext.setOnClickListener {
            if (viewPager.currentItem < pages.size - 1) {
                viewPager.currentItem++
            } else {
                goToLogin()
            }
        }

        btnSkip.setOnClickListener {
            goToLogin()
        }
    }

    private fun goToLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}
