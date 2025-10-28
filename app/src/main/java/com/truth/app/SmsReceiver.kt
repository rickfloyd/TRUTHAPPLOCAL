package com.truth.app

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SmsReceiver : BroadcastReceiver() {

    private val TAG = "SmsReceiver"

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Telephony.Sms.Intents.SMS_RECEIVED_ACTION) {
            val messages = Telephony.Sms.Intents.getMessagesFromIntent(intent)
            val db = AppDatabase.getDatabase(context)

            for (smsMessage in messages) {
                val sender = smsMessage.displayOriginatingAddress
                val messageBody = smsMessage.messageBody
                val timestamp = smsMessage.timestampMillis

                if (AiAnalyzer.shouldQuarantine(messageBody)) {
                    Log.w(TAG, "Quarantining message from $sender")
                    
                    CoroutineScope(Dispatchers.IO).launch {
                        db.quarantinedMessageDao().insert(QuarantinedMessage(
                            sender = sender,
                            messageBody = messageBody,
                            timestamp = timestamp
                        ))
                    }

                    abortBroadcast()
                } else {
                    Log.d(TAG, "Allowing message from $sender")
                }
            }
        }
    }
}
