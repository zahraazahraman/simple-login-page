package com.example.loginpage

import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class SplashActivity : AppCompatActivity() {

    override fun attachBaseContext(newBase: Context) {
        val lang = newBase.getSharedPreferences("Settings", Context.MODE_PRIVATE).getString("lang", "en") ?: "en"
        val locale = Locale(lang)
        Locale.setDefault(locale)
        val config = Configuration(newBase.resources.configuration)
        config.setLocale(locale)
        super.attachBaseContext(newBase.createConfigurationContext(config))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val logo = findViewById<View>(R.id.splash_logo)
        val name = findViewById<View>(R.id.splash_app_name)
        val tagline = findViewById<View>(R.id.splash_tagline)

        // Fade in logo
        logo.animate().alpha(1f).setDuration(1000).withEndAction {
            // After logo fades in, fade in name and tagline
            name.animate().alpha(1f).setDuration(500).start()
            tagline.animate().alpha(1f).setDuration(500).withEndAction {
                // Wait for a second then go to MainActivity
                logo.postDelayed({
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                }, 1000)
            }.start()
        }.start()
    }
}
