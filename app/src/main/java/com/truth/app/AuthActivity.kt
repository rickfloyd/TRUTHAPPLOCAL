package com.truth.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import io.supabase.gotrue.gotrue
import kotlinx.coroutines.launch

class AuthActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_auth)

        val emailEditText: EditText = findViewById(R.id.emailEditText)
        val passwordEditText: EditText = findViewById(R.id.passwordEditText)
        val loginButton: Button = findViewById(R.id.loginButton)
        val signUpButton: Button = findViewById(R.id.signUpButton)

        signUpButton.setOnClickListener {
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()

            lifecycleScope.launch {
                try {
                    SupabaseClient.goTrue.signUp(email, password)
                    Toast.makeText(this@AuthActivity, "Sign up successful!", Toast.LENGTH_SHORT).show()
                    // Go directly to the main app, skipping selfie verification for now.
                    startActivity(Intent(this@AuthActivity, ModeSelectionActivity::class.java))
                    finish()
                } catch (e: Exception) {
                    Toast.makeText(this@AuthActivity, "Sign up failed: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }

        loginButton.setOnClickListener {
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()

            lifecycleScope.launch {
                try {
                    SupabaseClient.goTrue.login(email, password)
                    // Navigate to the main part of the app on successful login
                    startActivity(Intent(this@AuthActivity, ModeSelectionActivity::class.java))
                    finish()
                } catch (e: Exception) {
                    Toast.makeText(this@AuthActivity, "Login failed: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
