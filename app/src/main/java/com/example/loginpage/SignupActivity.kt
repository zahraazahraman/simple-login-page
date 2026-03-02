package com.example.loginpage

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SignupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)

        val backBtn = findViewById<ImageButton>(R.id.backBtn)
        val usernameET = findViewById<EditText>(R.id.usernameEditText)
        val passwordET = findViewById<EditText>(R.id.passwordEditText)
        val confirmPasswordET = findViewById<EditText>(R.id.confirmPasswordEditText)
        val signupBtn = findViewById<Button>(R.id.signupBtn)

        backBtn.setOnClickListener {
            finish() // Closes this activity and returns to the previous one
        }

        signupBtn.setOnClickListener {
            val user = usernameET.text.toString()
            val pass = passwordET.text.toString()
            val conf = confirmPasswordET.text.toString()

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (pass != conf) {
                Toast.makeText(this, getString(R.string.passwords_dont_match), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
            if (sharedPref.contains(user)) {
                Toast.makeText(this, getString(R.string.user_exists), Toast.LENGTH_SHORT).show()
            } else {
                sharedPref.edit().putString(user, pass).apply()
                Toast.makeText(this, getString(R.string.signup_success), Toast.LENGTH_SHORT).show()
                finish() // Go back to login
            }
        }
    }
}
