package com.example

import com.example.data.model.UzbekAlphabet
import com.example.data.model.WordBank
import com.example.data.model.WordCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HangmanLogicTest {

    @Test
    fun tokenizeHandlesSpecialUzbekLettersCorrectly() {
        assertEquals(
            listOf("O‘", "Q", "I", "T", "U", "V", "CH", "I"),
            UzbekAlphabet.tokenize("O‘QITUVCHI")
        )
        assertEquals(
            listOf("Q", "A", "L", "D", "I", "R", "G‘", "O", "CH"),
            UzbekAlphabet.tokenize("QALDIRG‘OCH")
        )
        assertEquals(
            listOf("SH", "A", "F", "T", "O", "L", "I"),
            UzbekAlphabet.tokenize("SHAFTOLI")
        )
    }

    @Test
    fun allWordBankEntriesTokenizeIntoValidKeyboardKeys() {
        val validCodes = UzbekAlphabet.keyboardRows.flatten().map { it.code }.toSet()
        WordBank.entries.forEach { entry ->
            val tokens = UzbekAlphabet.tokenize(entry.word)
            assertTrue("Word ${entry.word} should not be empty", tokens.isNotEmpty())
            tokens.forEach { token ->
                assertTrue(
                    "Invalid token '$token' in word '${entry.word}'",
                    token in validCodes
                )
            }
        }
    }

    @Test
    fun wordBankContainsRequiredCategoriesWithWords() {
        assertTrue(WordBank.countForCategory(WordCategory.HAYVONLAR) >= 10)
        assertTrue(WordBank.countForCategory(WordCategory.MEVALAR) >= 10)
        assertTrue(WordBank.countForCategory(WordCategory.KASBLAR) >= 10)
    }
}
