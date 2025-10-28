package com.truth.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.DateFormat
import java.util.Date

class EvidenceSummaryActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_OFFENDING_USER = "EXTRA_OFFENDING_USER"
        const val EXTRA_OFFENDING_MESSAGE = "EXTRA_OFFENDING_MESSAGE"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_evidence_summary)

        val offendingUser = intent.getStringExtra(EXTRA_OFFENDING_USER) ?: "Unknown"
        val offendingMessage = intent.getStringExtra(EXTRA_OFFENDING_MESSAGE) ?: "No message found"
        val timestamp = DateFormat.getDateTimeInstance().format(Date())

        findViewById<TextView>(R.id.textViewOffendingUser).text = "Offending User: $offendingUser"
        findViewById<TextView>(R.id.textViewOffendingMessage).text = "Message: \"$offendingMessage\""
        findViewById<TextView>(R.id.textViewTimestamp).text = "Timestamp: $timestamp"

        val buttonCall911 = findViewById<Button>(R.id.buttonCall911)
        buttonCall911.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:911")
            }
            startActivity(intent)
        }

        val buttonFindNonEmergency = findViewById<Button>(R.id.buttonFindNonEmergency)
        buttonFindNonEmergency.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse("https://www.google.com/search?q=local+police+non+emergency+number")
            }
            startActivity(intent)
        }
    }
}
