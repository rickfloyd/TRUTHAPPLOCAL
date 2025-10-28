package com.truth.app

data class SmsConversation(
    val address: String,
    val snippet: String,
    val date: Long,
    val threadId: Long
)
