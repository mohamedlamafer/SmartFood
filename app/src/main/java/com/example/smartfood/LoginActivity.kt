package com.example.smartfood

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        AppCompatDelegate.setDefaultNightMode(
            if (ThemePrefs.isDark(this)) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val whiteCard = findViewById<android.view.View>(R.id.whiteCard)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        whiteCard.post {
            val animation = AnimationUtils.loadAnimation(this, R.anim.slide_up)
            whiteCard.startAnimation(animation)
        }

        btnLogin.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
