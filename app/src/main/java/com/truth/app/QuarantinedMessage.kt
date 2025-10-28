package com.truth.app

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quarantined_messages")
data class QuarantinedMessage(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val sender: String,
    val messageBody: String,
    val timestamp: Long
)
