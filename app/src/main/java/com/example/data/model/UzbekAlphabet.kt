package com.example.data.model

data class UzbekKey(
    val code: String,
    val label: String,
    val isSpecial: Boolean = false
)

object UzbekAlphabet {
    val row1 = listOf(
        UzbekKey("Q", "Q"),
        UzbekKey("E", "E"),
        UzbekKey("R", "R"),
        UzbekKey("T", "T"),
        UzbekKey("Y", "Y"),
        UzbekKey("U", "U"),
        UzbekKey("I", "I"),
        UzbekKey("O", "O"),
        UzbekKey("P", "P")
    )

    val row2 = listOf(
        UzbekKey("A", "A"),
        UzbekKey("S", "S"),
        UzbekKey("D", "D"),
        UzbekKey("F", "F"),
        UzbekKey("G", "G"),
        UzbekKey("H", "H"),
        UzbekKey("J", "J"),
        UzbekKey("K", "K"),
        UzbekKey("L", "L")
    )

    val row3 = listOf(
        UzbekKey("Z", "Z"),
        UzbekKey("X", "X"),
        UzbekKey("V", "V"),
        UzbekKey("B", "B"),
        UzbekKey("N", "N"),
        UzbekKey("M", "M")
    )

    val specialRow = listOf(
        UzbekKey("O‘", "O‘", isSpecial = true),
        UzbekKey("G‘", "G‘", isSpecial = true),
        UzbekKey("SH", "Sh", isSpecial = true),
        UzbekKey("CH", "Ch", isSpecial = true)
    )

    val keyboardRows = listOf(row1, row2, row3, specialRow)

    private val digraphs = setOf("O‘", "G‘", "SH", "CH")

    fun normalize(input: String): String {
        return input
            .uppercase()
            .replace('\'', '‘')
            .replace('’', '‘')
            .replace('ʻ', '‘')
            .replace('ʼ', '‘')
            .replace('`', '‘')
    }

    fun tokenize(word: String): List<String> {
        val normalized = normalize(word)
        val tokens = mutableListOf<String>()
        var index = 0
        while (index < normalized.length) {
            if (index + 1 < normalized.length) {
                val pair = normalized.substring(index, index + 2)
                if (pair in digraphs) {
                    tokens.add(pair)
                    index += 2
                    continue
                }
            }
            tokens.add(normalized[index].toString())
            index += 1
        }
        return tokens
    }

    fun displayLabelForCode(code: String): String {
        return when (code) {
            "SH" -> "Sh"
            "CH" -> "Ch"
            else -> code
        }
    }
}
