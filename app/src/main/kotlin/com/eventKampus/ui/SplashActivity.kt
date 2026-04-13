package com.eventKampus.ui

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.eventKampus.R

class SplashActivity : AppCompatActivity() {

    companion object {
        private const val SPLASH_DELAY_MS = 2500L
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Animasi masuk logo dan teks
        val imgLogo    = findViewById<ImageView>(R.id.imgSplashLogo)
        val tvAppName  = findViewById<TextView>(R.id.tvSplashAppName)
        val tvTagline  = findViewById<TextView>(R.id.tvSplashTagline)

        val fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)
        imgLogo.startAnimation(fadeIn)
        tvAppName.startAnimation(fadeIn)
        tvTagline.startAnimation(fadeIn)

        // Berpindah ke MainActivity setelah SPLASH_DELAY_MS
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // Tutup SplashActivity agar tidak bisa di-Back
        }, SPLASH_DELAY_MS)
    }
}
