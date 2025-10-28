package com.truth.app

import android.content.Context
import android.util.Log

object AiAnalyzer {

    private val TAG = "AiAnalyzer"

    fun shouldQuarantine(text: String): Boolean {
        // In a real app, this would be a sophisticated analysis.
        val quarantineKeywords = listOf("lotto", "winner", "claim your prize", "free money")
        val lowercasedText = text.lowercase()

        for (keyword in quarantineKeywords) {
            if (lowercasedText.contains(keyword)) {
                Log.w(TAG, "Quarantining message: '$text'")
                return true
            }
        }
        return false
    }

    fun analyzeText(context: Context, text: String) {
        val harmfulKeywords = listOf("danger", "threat", "help me", "scared")
        val lowercasedText = text.lowercase()

        for (keyword in harmfulKeywords) {
            if (lowercasedText.contains(keyword)) {
                Log.w(TAG, "Harmful content detected: '$text'")
                val offendingUser = "UnknownUser"
                triggerAlert(context, text, offendingUser)
                break
            }
        }
    }

    private fun triggerAlert(context: Context, text: String, offendingUser: String) {
        Log.e(TAG, "ALERT! Potential danger detected in message: '$text'")
        NotificationHelper.showHighPriorityAlert(
            context,
            "Potential Threat Detected",
            "Tap to view evidence and contact authorities.",
            offendingUser,
            text
        )
    }
}
