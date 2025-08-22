package com.example.suraksha_shield

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.suraksha_shield.login.getin

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val logo = findViewById<android.widget.ImageView>(R.id.logoImage)
        val appName = findViewById<android.widget.TextView>(R.id.appName)
        val tagline = findViewById<android.widget.TextView>(R.id.tagline)

        // Apply animations
        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        val slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up)

        logo.startAnimation(fadeIn)
        appName.startAnimation(slideUp)
        tagline.startAnimation(slideUp)


        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, getin::class.java))
            finish()
        }, 2500)
    }
}