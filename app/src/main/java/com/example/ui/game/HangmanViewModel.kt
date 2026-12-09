package com.example.ui.game

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.model.UzbekAlphabet
import com.example.data.model.WordBank
import com.example.data.model.WordCategory
import com.example.data.model.WordEntry
import com.example.data.repository.GameStatistics
import com.example.data.repository.GameStatsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class GameStatus {
    PLAYING,
    WON,
    LOST
}

data class GameUiState(
    val category: WordCategory = WordCategory.HAYVONLAR,
    val currentEntry: WordEntry = WordBank.wordsForCategory(WordCategory.HAYVONLAR).first(),
    val wordTokens: List<String> = emptyList(),
    val guessedLetters: Set<String> = emptySet(),
    val wrongGuesses: Int = 0,
    val maxWrongGuesses: Int = MAX_WRONG_GUESSES,
    val hintRevealed: Boolean = false,
    val status: GameStatus = GameStatus.PLAYING,
    val lastScoreEarned: Int = 0,
    val lastGuessWasCorrect: Boolean? = null,
    val roundNumber: Int = 1
) {
    val remainingAttempts: Int
        get() = (maxWrongGuesses - wrongGuesses).coerceAtLeast(0)

    val wrongLetters: Set<String>
        get() = guessedLetters.filter { it !in wordTokens }.toSet()

    val correctLetters: Set<String>
        get() = guessedLetters.filter { it in wordTokens }.toSet()

    companion object {
        const val MAX_WRONG_GUESSES = 6
    }
}

class HangmanViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: GameStatsRepository by lazy {
        val dao = AppDatabase.getInstance(application).gameResultDao()
        GameStatsRepository(dao)
    }

    val statistics: StateFlow<GameStatistics> = repository.statistics
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = GameStatistics()
        )

    private val _gameState = MutableStateFlow(GameUiState())
    val gameState: StateFlow<GameUiState> = _gameState.asStateFlow()

    private val _isDarkTheme = MutableStateFlow(false)
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme.asStateFlow()

    private val playedWordsByCategory = mutableMapOf<WordCategory, MutableSet<String>>()

    init {
        startNewGame(WordCategory.HAYVONLAR)
    }

    fun toggleTheme() {
        _isDarkTheme.update { !it }
    }

    fun startNewGame(category: WordCategory) {
        val pool = WordBank.wordsForCategory(category)
        val played = playedWordsByCategory.getOrPut(category) { mutableSetOf() }
        var available = pool.filter { it.word !in played }
        if (available.isEmpty()) {
            played.clear()
            available = pool
        }
        val selected = available.random()
        played.add(selected.word)

        val tokens = UzbekAlphabet.tokenize(selected.word)
        _gameState.update { prev ->
            GameUiState(
                category = category,
                currentEntry = selected,
                wordTokens = tokens,
                guessedLetters = emptySet(),
                wrongGuesses = 0,
                maxWrongGuesses = GameUiState.MAX_WRONG_GUESSES,
                hintRevealed = false,
                status = GameStatus.PLAYING,
                lastScoreEarned = 0,
                lastGuessWasCorrect = null,
                roundNumber = prev.roundNumber + 1
            )
        }
    }

    fun revealHint() {
        _gameState.update { state ->
            if (state.status != GameStatus.PLAYING || state.hintRevealed) state
            else state.copy(hintRevealed = true)
        }
    }

    fun guessLetter(letterCode: String) {
        val current = _gameState.value
        if (current.status != GameStatus.PLAYING) return
        if (letterCode in current.guessedLetters) return

        val updatedGuessed = current.guessedLetters + letterCode
        val isCorrect = letterCode in current.wordTokens

        if (isCorrect) {
            val allRevealed = current.wordTokens.all { it in updatedGuessed }
            if (allRevealed) {
                val hintPenalty = if (current.hintRevealed) 20 else 0
                val streakBonus = (statistics.value.currentStreak.coerceAtMost(5)) * 10
                val score = (100 - current.wrongGuesses * 12 - hintPenalty + streakBonus)
                    .coerceAtLeast(25)

                _gameState.update {
                    it.copy(
                        guessedLetters = updatedGuessed,
                        status = GameStatus.WON,
                        lastScoreEarned = score,
                        lastGuessWasCorrect = true
                    )
                }
                recordResult(
                    entry = current.currentEntry,
                    isWon = true,
                    wrongGuesses = current.wrongGuesses,
                    hintUsed = current.hintRevealed,
                    scoreEarned = score
                )
            } else {
                _gameState.update {
                    it.copy(
                        guessedLetters = updatedGuessed,
                        lastGuessWasCorrect = true
                    )
                }
            }
        } else {
            val newWrong = current.wrongGuesses + 1
            val isLost = newWrong >= current.maxWrongGuesses
            _gameState.update {
                it.copy(
                    guessedLetters = updatedGuessed,
                    wrongGuesses = newWrong,
                    status = if (isLost) GameStatus.LOST else GameStatus.PLAYING,
                    lastScoreEarned = 0,
                    lastGuessWasCorrect = false
                )
            }
            if (isLost) {
                recordResult(
                    entry = current.currentEntry,
                    isWon = false,
                    wrongGuesses = newWrong,
                    hintUsed = current.hintRevealed,
                    scoreEarned = 0
                )
            }
        }
    }

    fun clearAllStatistics() {
        viewModelScope.launch {
            repository.clearAllStats()
        }
    }

    private fun recordResult(
        entry: WordEntry,
        isWon: Boolean,
        wrongGuesses: Int,
        hintUsed: Boolean,
        scoreEarned: Int
    ) {
        viewModelScope.launch {
            repository.recordGameResult(
                word = entry.word,
                category = entry.category,
                isWon = isWon,
                wrongGuesses = wrongGuesses,
                hintUsed = hintUsed,
                scoreEarned = scoreEarned
            )
        }
    }
}
