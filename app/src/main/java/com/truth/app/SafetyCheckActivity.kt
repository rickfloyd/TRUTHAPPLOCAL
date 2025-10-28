package com.truth.app

import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SafetyCheckActivity : AppCompatActivity() {

    private lateinit var timer: CountDownTimer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_safety_check)

        val buttonYes = findViewById<Button>(R.id.buttonYes)
        val buttonNo = findViewById<Button>(R.id.buttonNo)

        buttonYes.setOnClickListener {
            // User is safe, dismiss the screen
            timer.cancel()
            // TODO: Notify the guardian that the child is safe
            finish()
        }

        buttonNo.setOnClickListener {
            // User needs help, trigger an immediate alert
            timer.cancel()
            NotificationHelper.showHighPriorityAlert(this, "Child Needs Help!", "Your child has indicated they are not safe.", "Child", "Pressed 'No, I Need Help'")
            finish()
        }

        // Start a 30-second timer. If it finishes, the child hasn't responded.
        timer = object : CountDownTimer(30000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                // You could update a countdown timer on the screen here if you wanted
            }

            override fun onFinish() {
                // Timer finished, user did not respond. Trigger escalated alert.
                NotificationHelper.showHighPriorityAlert(this@SafetyCheckActivity, "Child Unresponsive!", "Your child did not respond to a safety check-in.", "Child", "No response to safety check-in")
                finish()
            }
        }.start()
    }
}
