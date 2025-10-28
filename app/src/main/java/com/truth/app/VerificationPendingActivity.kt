package com.truth.app

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import io.supabase.gotrue.gotrue
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class VerificationPendingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verification_pending)

        startVerificationCheck()
    }

    private fun startVerificationCheck() {
        lifecycleScope.launch {
            while (true) {
                try {
                    // In a real app, you would fetch the user's profile from your database
                    // and check a custom 'is_verified' field.
                    // For this example, we'll simulate the check.
                    val isVerified = checkVerificationStatus()

                    if (isVerified) {
                        Toast.makeText(this@VerificationPendingActivity, "Verification successful!", Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this@VerificationPendingActivity, ModeSelectionActivity::class.java))
                        finish()
                        break // Exit the loop
                    } else {
                        // Wait for 5 seconds before checking again
                        delay(5000)
                    }
                } catch (e: Exception) {
                    Toast.makeText(this@VerificationPendingActivity, "Error checking verification: ${e.message}", Toast.LENGTH_SHORT).show()
                    // Optionally, you might want to stop checking after a few errors
                    delay(10000) // Wait longer after an error
                }
            }
        }
    }

    // This is a placeholder function. You would replace this with a real check to your backend.
    private suspend fun checkVerificationStatus(): Boolean {
        // For demonstration, we'll just check if the user session is still valid
        // and assume verification happens after a delay.
        // In your real app, this would be an API call to get the user's profile.
        delay(2000) // Simulate network delay
        val user = SupabaseClient.goTrue.currentUser()
        // Replace 'user != null' with a check on a custom user metadata field like 'user.userMetadata?.get("is_verified") == true'
        return user != null 
    }
}
