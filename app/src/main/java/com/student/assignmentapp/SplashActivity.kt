package com.student.assignmentapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Views
        val logoLayout = findViewById<LinearLayout>(R.id.logoLayout)
        val tvAppName = findViewById<TextView>(R.id.tvAppName)
        val tvTagline = findViewById<TextView>(R.id.tvTagline)

        // Animations
        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        val slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up)

        logoLayout.startAnimation(fadeIn)

        Handler(Looper.getMainLooper()).postDelayed({
            tvAppName.startAnimation(slideUp)
            tvAppName.visibility = android.view.View.VISIBLE
        }, 500)

        Handler(Looper.getMainLooper()).postDelayed({
            tvTagline.startAnimation(slideUp)
            tvTagline.visibility = android.view.View.VISIBLE
        }, 900)

        // Go to MainActivity
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.slide_out_left)
            finish()
        }, 2800)
    }
}