package com.ExaPU2.exam.data.Class

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val email: String,
    val createdAt: Long = System.currentTimeMillis()
)
