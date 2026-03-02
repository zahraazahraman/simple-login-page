package com.example.loginpage

import android.content.Context
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.content.res.Configuration
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatDelegate
import com.google.android.material.textfield.TextInputLayout
import com.google.android.material.textfield.TextInputEditText
import java.util.Locale

class MainActivity : AppCompatActivity() {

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
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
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
        langToggleBtn.setOnClickListener {
            toggleLanguage()
        }

        // --- UI Components ---
        val usernameInputLayout = findViewById<TextInputLayout>(R.id.usernameInputLayout)
        val passwordInputLayout = findViewById<TextInputLayout>(R.id.passwordInputLayout)
        val usernameEditText = findViewById<TextInputEditText>(R.id.usernameEditText)
        val passwordEditText = findViewById<TextInputEditText>(R.id.passwordEditText)
        val loginButton = findViewById<Button>(R.id.loginBtn)
        val signupLink = findViewById<TextView>(R.id.signupLink)

        loginButton.isEnabled = false

        signupLink.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }

        fun checkInput(){
            val username = usernameEditText.text.toString()
            val password = passwordEditText.text.toString()
            loginButton.isEnabled = username.isNotEmpty() && password.isNotEmpty()
            
            // Clear errors when user starts typing again
            usernameInputLayout.error = null
            passwordInputLayout.error = null
        }

        usernameEditText.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) { checkInput() }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        passwordEditText.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) { checkInput() }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        loginButton.setOnClickListener {
            val username = usernameEditText.text.toString()
            val password = passwordEditText.text.toString()

            val sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
            val savedPassword = sharedPref.getString(username, null)

            // Validate against SharedPreferences
            if (savedPassword != null) {
                if (savedPassword == password) {
                    navigateToSecond(username)
                } else {
                    passwordInputLayout.error = getString(R.string.error_message)
                }
                return@setOnClickListener
            }

            // Validate against Static Resources
            val credentialsArray = resources.getStringArray(R.array.credentials)
            val credentialsMap = credentialsArray.associate {
                val parts = it.split(":")
                parts[0] to parts[1]
            }

            if (credentialsMap.containsKey(username)) {
                if (credentialsMap[username] == password) {
                    navigateToSecond(username)
                } else {
                    passwordInputLayout.error = getString(R.string.error_message)
                }
            } else {
                usernameInputLayout.error = getString(R.string.error_message)
            }
        }
    }

    private fun toggleLanguage() {
        val currentLocale = resources.configuration.locales[0]
        val newLang = if (currentLocale.language == "ar") "en" else "ar"
        
        getSharedPreferences("Settings", Context.MODE_PRIVATE).edit().putString("lang", newLang).apply()
        recreate()
    }

    private fun updateMusicButtonUI(btn: ImageButton) {
        btn.alpha = if (MusicManager.isMusicActive()) 1.0f else 0.5f
    }

    private fun navigateToSecond(username: String) {
        val intent = Intent(this, SecondActivity::class.java).apply {
            putExtra("USERNAME", username)
        }
        startActivity(intent)
    }

    private fun updateThemeIcon(btn: ImageButton) {
        val isDarkMode = AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES
        btn.setImageResource(if (isDarkMode) R.drawable.day_mode else R.drawable.night_mode)
    }
}
