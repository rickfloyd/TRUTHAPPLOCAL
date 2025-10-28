package com.truth.app

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.CompoundButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CoupleModeActivity : AppCompatActivity() {

    private lateinit var checkBoxPartner1: CheckBox
    private lateinit var checkBoxPartner2: CheckBox
    private lateinit var activateButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_couple_mode)

        checkBoxPartner1 = findViewById(R.id.checkBoxPartner1)
        checkBoxPartner2 = findViewById(R.id.checkBoxPartner2)
        activateButton = findViewById(R.id.buttonActivateCoupleMode)

        val checkChangedListener = CompoundButton.OnCheckedChangeListener { _, _ ->
            activateButton.isEnabled = checkBoxPartner1.isChecked && checkBoxPartner2.isChecked
        }

        checkBoxPartner1.setOnCheckedChangeListener(checkChangedListener)
        checkBoxPartner2.setOnCheckedChangeListener(checkChangedListener)

        activateButton.setOnClickListener {
            // In a real app, you would securely record this consent on your backend.
            Toast.makeText(this, "Couple Mode Activated!", Toast.LENGTH_SHORT).show()
            // TODO: Navigate to the Couple Mode dashboard
            finish()
        }
    }
}
