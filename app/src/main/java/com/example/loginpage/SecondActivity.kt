package com.example.loginpage

import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Load saved language before setting content view
        loadLocale()
        
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- Music Logic ---
        val musicToggleBtn = findViewById<ImageButton>(R.id.musicToggleBtn)
        updateMusicButtonUI(musicToggleBtn)

        musicToggleBtn.setOnClickListener {
            MusicManager.toggleMusic(this)
            updateMusicButtonUI(musicToggleBtn)
        }

        // --- Theme Toggle Logic ---
        val themeToggleBtn = findViewById<ImageButton>(R.id.themeToggleBtn)
        updateThemeIcon(themeToggleBtn)

        themeToggleBtn.setOnClickListener {
            val isDarkMode = AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES
            AppCompatDelegate.setDefaultNightMode(
                if (isDarkMode) AppCompatDelegate.MODE_NIGHT_NO else AppCompatDelegate.MODE_NIGHT_YES
            )
        }

        // --- Language Toggle Logic ---
        val langToggleBtn = findViewById<ImageButton>(R.id.langToggleBtn)
        langToggleBtn?.setOnClickListener {
            toggleLanguage()
        }

        val welcomeTextView = findViewById<TextView>(R.id.welcomeTextView)
        val todayTextView = findViewById<TextView>(R.id.todayTextView2)

        val username = intent.getStringExtra("USERNAME")
        welcomeTextView.text = getString(R.string.welcoming_message, username)

        val currentDay = SimpleDateFormat("EEEE", Locale.getDefault())
            .format(Calendar.getInstance().time)
        todayTextView.text = getString(R.string.today_is, currentDay)
    }

    private fun toggleLanguage() {
        val currentLocale = resources.configuration.locales[0]
        val newLang = if (currentLocale.language == "ar") "en" else "ar"
        setLocale(newLang)
        recreate()
    }

    private fun setLocale(lang: String) {
        val locale = Locale(lang)
        Locale.setDefault(locale)
        val config = Configuration()
        config.setLocale(locale)
        baseContext.resources.updateConfiguration(config, baseContext.resources.displayMetrics)
        
        getSharedPreferences("Settings", Context.MODE_PRIVATE).edit().putString("lang", lang).apply()
    }

    private fun loadLocale() {
        val lang = getSharedPreferences("Settings", Context.MODE_PRIVATE).getString("lang", "en") ?: "en"
        val locale = Locale(lang)
        Locale.setDefault(locale)
        val config = Configuration()
        config.setLocale(locale)
        baseContext.resources.updateConfiguration(config, baseContext.resources.displayMetrics)
    }

    private fun updateMusicButtonUI(btn: ImageButton) {
        btn.alpha = if (MusicManager.isMusicActive()) 1.0f else 0.5f
    }

    private fun updateThemeIcon(btn: ImageButton) {
        val isDarkMode = AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES
        btn.setImageResource(if (isDarkMode) R.drawable.day_mode else R.drawable.night_mode)
    }
}
