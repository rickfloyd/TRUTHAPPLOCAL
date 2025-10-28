package com.truth.app

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.provider.Telephony
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SmsHomeActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var conversationAdapter: ConversationAdapter
    private val conversationList = mutableListOf<SmsConversation>()

    companion object {
        private const val SMS_PERMISSION_REQUEST_CODE = 101
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sms_home)

        recyclerView = findViewById(R.id.recyclerViewConversations)
        recyclerView.layoutManager = LinearLayoutManager(this)

        if (hasSmsPermissions()) {
            loadSmsConversations()
        } else {
            requestSmsPermissions()
        }
    }

    private fun hasSmsPermissions(): Boolean {
        return ActivityCompat.checkSelfPermission(this, Manifest.permission.READ_SMS) == PackageManager.PERMISSION_GRANTED
    }

    private fun requestSmsPermissions() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(Manifest.permission.READ_SMS, Manifest.permission.SEND_SMS, Manifest.permission.RECEIVE_SMS),
            SMS_PERMISSION_REQUEST_CODE
        )
    }

    private fun loadSmsConversations() {
        val projection = arrayOf("address", "body as snippet", "date", "thread_id")
        val cursor = contentResolver.query(
            Telephony.Sms.Conversations.CONTENT_URI,
            projection,
            null,
            null,
            "date DESC"
        )

        cursor?.use {
            val addressIndex = it.getColumnIndexOrThrow("address")
            val snippetIndex = it.getColumnIndexOrThrow("snippet")
            val dateIndex = it.getColumnIndexOrThrow("date")
            val threadIdIndex = it.getColumnIndexOrThrow("thread_id")

            while (it.moveToNext()) {
                val address = it.getString(addressIndex)
                val snippet = it.getString(snippetIndex)
                val date = it.getLong(dateIndex)
                val threadId = it.getLong(threadIdIndex)
                conversationList.add(SmsConversation(address, snippet, date, threadId))
            }
        }

        conversationAdapter = ConversationAdapter(conversationList)
        recyclerView.adapter = conversationAdapter
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == SMS_PERMISSION_REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults.all { it == PackageManager.PERMISSION_GRANTED }) {
                loadSmsConversations()
            } else {
                Toast.makeText(this, "SMS permissions are required to use this feature.", Toast.LENGTH_LONG).show()
                finish() 
            }
        }
    }
}
