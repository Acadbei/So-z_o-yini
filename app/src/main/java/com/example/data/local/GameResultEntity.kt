package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "game_results")
data class GameResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val word: String,
    val categoryId: String,
    val isWon: Boolean,
    val wrongGuesses: Int,
    val hintUsed: Boolean,
    val scoreEarned: Int,
    val timestamp: Long = System.currentTimeMillis()
)
