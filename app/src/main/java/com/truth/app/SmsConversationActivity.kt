package com.truth.app

import android.net.Uri
import android.os.Bundle
import android.provider.Telephony
import android.telephony.SmsManager
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SmsConversationActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var messageAdapter: MessageAdapter
    private val messageList = mutableListOf<Message>()
    private var threadId: Long = -1
    private var recipientAddress: String? = null

    companion object {
        const val EXTRA_THREAD_ID = "EXTRA_THREAD_ID"
        const val EXTRA_ADDRESS = "EXTRA_ADDRESS"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sms_conversation)

        threadId = intent.getLongExtra(EXTRA_THREAD_ID, -1)
        recipientAddress = intent.getStringExtra(EXTRA_ADDRESS)

        recyclerView = findViewById(R.id.recyclerViewMessages)
        recyclerView.layoutManager = LinearLayoutManager(this).apply {
            stackFromEnd = true
        }

        if (threadId != -1L) {
            loadMessages()
        }

        val buttonSend: Button = findViewById(R.id.buttonSend)
        val editTextMessage: EditText = findViewById(R.id.editTextMessage)

        buttonSend.setOnClickListener {
            val messageText = editTextMessage.text.toString()
            if (messageText.isNotBlank() && recipientAddress != null) {
                sendSms(recipientAddress!!, messageText)
                editTextMessage.text.clear()
                messageList.add(Message(messageText, null, true))
                messageAdapter.notifyItemInserted(messageList.size - 1)
                recyclerView.scrollToPosition(messageList.size - 1)
            }
        }
    }

    private fun loadMessages() {
        val allMessages = mutableListOf<Pair<Long, Message>>()

        // Load SMS
        val smsCursor = contentResolver.query(
            Telephony.Sms.CONTENT_URI, null, "thread_id = ?", arrayOf(threadId.toString()), null
        )
        smsCursor?.use {
            while (it.moveToNext()) {
                val date = it.getLong(it.getColumnIndexOrThrow(Telephony.Sms.DATE))
                val body = it.getString(it.getColumnIndexOrThrow(Telephony.Sms.BODY))
                val type = it.getInt(it.getColumnIndexOrThrow(Telephony.Sms.TYPE))
                allMessages.add(Pair(date, Message(body, null, type == Telephony.Sms.MESSAGE_TYPE_SENT)))
            }
        }

        // Load MMS
        val mmsCursor = contentResolver.query(
            Telephony.Mms.CONTENT_URI, null, "thread_id = ?", arrayOf(threadId.toString()), null
        )
        mmsCursor?.use {
            while (it.moveToNext()) {
                val msgId = it.getLong(it.getColumnIndexOrThrow(Telephony.Mms._ID))
                val date = it.getLong(it.getColumnIndexOrThrow(Telephony.Mms.DATE))
                val type = it.getInt(it.getColumnIndexOrThrow(Telephony.Mms.MESSAGE_BOX))
                val partUri = Uri.parse("content://mms/part")
                val partCursor = contentResolver.query(partUri, null, "mid = ?", arrayOf(msgId.toString()), null)
                partCursor?.use {
                    while(it.moveToNext()){
                         val partType = it.getString(it.getColumnIndexOrThrow(Telephony.Mms.Part.CONTENT_TYPE))
                         if(partType.startsWith("image/")){
                            val partId = it.getString(it.getColumnIndexOrThrow(Telephony.Mms.Part._ID))
                            val imageUri = Uri.withAppendedPath(partUri, partId)
                            allMessages.add(Pair(date, Message(null, imageUri, type == Telephony.Mms.MESSAGE_BOX_SENT)))
                         }
                    }
                }
                partCursor?.close()
            }
        }
        mmsCursor?.close()

        allMessages.sortBy { it.first }
        messageList.addAll(allMessages.map { it.second })

        messageAdapter = MessageAdapter(messageList)
        recyclerView.adapter = messageAdapter
        recyclerView.scrollToPosition(messageList.size - 1)
    }


    private fun sendSms(address: String, message: String) {
        try {
            val smsManager = SmsManager.getDefault()
            smsManager.sendTextMessage(address, null, message, null, null)
        } catch (e: Exception) {
            Toast.makeText(this, "SMS failed to send.", Toast.LENGTH_SHORT).show()
        }
    }
}
