package com.truth.app

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface QuarantinedMessageDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(message: QuarantinedMessage)

    @Query("SELECT * FROM quarantined_messages ORDER BY timestamp DESC")
    fun getAllMessages(): LiveData<List<QuarantinedMessage>>

}
