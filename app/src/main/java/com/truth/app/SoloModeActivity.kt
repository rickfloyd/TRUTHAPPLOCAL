package com.truth.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SoloModeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_solo_mode)

        val viewQuarantineButton: Button = findViewById(R.id.buttonViewQuarantine)
        viewQuarantineButton.setOnClickListener {
            startActivity(Intent(this, QuarantineActivity::class.java))
        }
    }
}
