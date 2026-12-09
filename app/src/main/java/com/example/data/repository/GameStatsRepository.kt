package com.example.data.repository

import com.example.data.local.GameResultDao
import com.example.data.local.GameResultEntity
import com.example.data.model.WordCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

data class CategoryStats(
    val category: WordCategory,
    val totalGames: Int,
    val wins: Int,
    val losses: Int
) {
    val winRatePercent: Int
        get() = if (totalGames == 0) 0 else (wins * 100) / totalGames
}

data class GameStatistics(
    val totalGames: Int = 0,
    val wins: Int = 0,
    val losses: Int = 0,
    val winRatePercent: Int = 0,
    val currentStreak: Int = 0,
    val bestStreak: Int = 0,
    val totalScore: Int = 0,
    val categoryStats: List<CategoryStats> = emptyList(),
    val recentResults: List<GameResultEntity> = emptyList()
)

class GameStatsRepository(private val dao: GameResultDao) {

    val statistics: Flow<GameStatistics> = dao.observeAllResults().map { results ->
        computeStatistics(results)
    }

    suspend fun recordGameResult(
        word: String,
        category: WordCategory,
        isWon: Boolean,
        wrongGuesses: Int,
        hintUsed: Boolean,
        scoreEarned: Int
    ) {
        dao.insertResult(
            GameResultEntity(
                word = word,
                categoryId = category.id,
                isWon = isWon,
                wrongGuesses = wrongGuesses,
                hintUsed = hintUsed,
                scoreEarned = scoreEarned
            )
        )
    }

    suspend fun clearAllStats() {
        dao.clearAll()
    }

    private fun computeStatistics(resultsDesc: List<GameResultEntity>): GameStatistics {
        val total = resultsDesc.size
        val wins = resultsDesc.count { it.isWon }
        val losses = total - wins
        val winRate = if (total == 0) 0 else (wins * 100) / total
        val totalScore = resultsDesc.sumOf { it.scoreEarned }

        var currentStreak = 0
        for (item in resultsDesc) {
            if (item.isWon) currentStreak++ else break
        }

        var bestStreak = 0
        var running = 0
        for (item in resultsDesc.asReversed()) {
            if (item.isWon) {
                running++
                if (running > bestStreak) bestStreak = running
            } else {
                running = 0
            }
        }

        val perCategory = WordCategory.entries.map { category ->
            val catResults = resultsDesc.filter { it.categoryId == category.id }
            val catWins = catResults.count { it.isWon }
            CategoryStats(
                category = category,
                totalGames = catResults.size,
                wins = catWins,
                losses = catResults.size - catWins
            )
        }

        return GameStatistics(
            totalGames = total,
            wins = wins,
            losses = losses,
            winRatePercent = winRate,
            currentStreak = currentStreak,
            bestStreak = bestStreak,
            totalScore = totalScore,
            categoryStats = perCategory,
            recentResults = resultsDesc.take(15)
        )
    }
}
