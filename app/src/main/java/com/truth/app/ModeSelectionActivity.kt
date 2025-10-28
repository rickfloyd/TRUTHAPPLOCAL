package com.truth.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ModeSelectionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mode_selection)

        val familyMessengerButton: Button = findViewById(R.id.buttonFamilyMessenger)
        val smsClientButton: Button = findViewById(R.id.buttonSmsClient)

        familyMessengerButton.setOnClickListener {
            // This launches the secure, in-app chat we built earlier.
            startActivity(Intent(this, ChatActivity::class.java))
        }

        smsClientButton.setOnClickListener {
            // This launches the full SMS/MMS client we built.
            startActivity(Intent(this, SmsHomeActivity::class.java))
        }
    }
}
