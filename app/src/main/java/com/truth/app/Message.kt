package com.truth.app

import android.net.Uri

data class Message(
    val text: String?,
    val imageUri: Uri?,
    val isSentByUser: Boolean
)
