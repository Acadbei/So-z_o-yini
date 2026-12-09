package com.example.ui.game

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SentimentDissatisfied
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.HangmanCanvas
import com.example.ui.components.UzbekKeyboard
import com.example.ui.home.categoryVisuals
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.OutfitFontFamily

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GameScreen(
    gameState: GameUiState,
    currentStreak: Int,
    onKeyTap: (String) -> Unit,
    onHintClick: () -> Unit,
    onNextWord: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current
    LaunchedEffect(gameState.status) {
        if (gameState.status == GameStatus.WON || gameState.status == GameStatus.LOST) {
            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp)
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 14.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Game Header
            GameTopBar(
                gameState = gameState,
                onBackClick = onBackClick,
                onHintClick = onHintClick
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Attempts / Lives Indicator
            AttemptsRow(
                wrongGuesses = gameState.wrongGuesses,
                maxWrongGuesses = gameState.maxWrongGuesses
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Progressive Hangman Drawing Area
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
                tonalElevation = 2.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .heightIn(min = 148.dp)
            ) {
                HangmanCanvas(
                    wrongGuesses = gameState.wrongGuesses,
                    status = gameState.status,
                    contentDescriptionText = stringResource(R.string.cd_hangman_canvas),
                    modifier = Modifier.padding(12.dp)
                )
            }

            // Optional Hint Banner
            AnimatedVisibility(visible = gameState.hintRevealed) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.45f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Lightbulb,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = gameState.currentEntry.hint,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Word Tiles
            val tileWidth: Dp
            val tileHeight: Dp
            val fontSizeSp: Int
            when {
                gameState.wordTokens.size <= 6 -> {
                    tileWidth = 42.dp
                    tileHeight = 50.dp
                    fontSizeSp = 22
                }
                gameState.wordTokens.size <= 8 -> {
                    tileWidth = 36.dp
                    tileHeight = 45.dp
                    fontSizeSp = 19
                }
                else -> {
                    tileWidth = 32.dp
                    tileHeight = 42.dp
                    fontSizeSp = 17
                }
            }

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                gameState.wordTokens.forEach { token ->
                    val isGuessed = token in gameState.guessedLetters
                    val isMissedReveal = !isGuessed && gameState.status == GameStatus.LOST
                    WordLetterTile(
                        token = token,
                        isRevealed = isGuessed,
                        isMissedReveal = isMissedReveal,
                        width = tileWidth,
                        height = tileHeight,
                        fontSizeSp = fontSizeSp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Uzbek Custom Keyboard
            UzbekKeyboard(
                correctLetters = gameState.correctLetters,
                wrongLetters = gameState.wrongLetters,
                enabled = gameState.status == GameStatus.PLAYING,
                onKeyTap = onKeyTap
            )

            Spacer(modifier = Modifier.height(6.dp))
        }

        // Win / Loss Result Overlay
        AnimatedVisibility(
            visible = gameState.status != GameStatus.PLAYING,
            enter = fadeIn(tween(220)) + scaleIn(initialScale = 0.92f, animationSpec = tween(250)),
            exit = fadeOut(tween(150)) + scaleOut(targetScale = 0.95f)
        ) {
            GameResultOverlay(
                gameState = gameState,
                currentStreak = currentStreak,
                onNextWord = onNextWord,
                onBackToCategories = onBackClick
            )
        }
    }
}

@Composable
private fun GameTopBar(
    gameState: GameUiState,
    onBackClick: () -> Unit,
    onHintClick: () -> Unit
) {
    val (categoryIcon, categoryColor) = categoryVisuals(gameState.category)

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.surfaceVariant
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("game_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.cd_back),
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        Surface(
            shape = RoundedCornerShape(50),
            color = categoryColor.copy(alpha = 0.14f),
            border = BorderStroke(1.dp, categoryColor.copy(alpha = 0.35f))
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = categoryIcon,
                    contentDescription = null,
                    tint = categoryColor,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = gameState.category.titleUz,
                    style = MaterialTheme.typography.titleSmall,
                    color = categoryColor
                )
            }
        }

        Surface(
            onClick = onHintClick,
            enabled = !gameState.hintRevealed && gameState.status == GameStatus.PLAYING,
            shape = RoundedCornerShape(50),
            color = if (gameState.hintRevealed) {
                MaterialTheme.colorScheme.tertiaryContainer
            } else {
                MaterialTheme.colorScheme.surface
            },
            border = BorderStroke(
                1.dp,
                if (gameState.hintRevealed) {
                    MaterialTheme.colorScheme.tertiary
                } else {
                    MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)
                }
            ),
            modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("hint_button")
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = if (gameState.hintRevealed) Icons.Filled.Lightbulb else Icons.Outlined.Lightbulb,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = stringResource(R.string.hint_button),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
private fun AttemptsRow(
    wrongGuesses: Int,
    maxWrongGuesses: Int
) {
    val remaining = (maxWrongGuesses - wrongGuesses).coerceAtLeast(0)
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = "${stringResource(R.string.remaining_attempts)} ",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.width(6.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            repeat(maxWrongGuesses) { index ->
                val isAlive = index < remaining
                val tint by animateColorAsState(
                    targetValue = if (isAlive) {
                        if (remaining <= 2) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.error
                    } else {
                        MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
                    },
                    animationSpec = tween(220),
                    label = "heartTint"
                )
                Icon(
                    imageVector = if (isAlive) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = null,
                    tint = tint,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "$remaining/$maxWrongGuesses",
            style = MaterialTheme.typography.labelLarge,
            color = if (remaining <= 2) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun WordLetterTile(
    token: String,
    isRevealed: Boolean,
    isMissedReveal: Boolean,
    width: Dp,
    height: Dp,
    fontSizeSp: Int
) {
    val showText = isRevealed || isMissedReveal
    val scale by animateFloatAsState(
        targetValue = if (showText) 1f else 0.96f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "tileScale"
    )
    val bgColor by animateColorAsState(
        targetValue = when {
            isRevealed -> MaterialTheme.colorScheme.primaryContainer
            isMissedReveal -> MaterialTheme.colorScheme.errorContainer
            else -> MaterialTheme.colorScheme.surface
        },
        animationSpec = tween(200),
        label = "tileBg"
    )
    val borderColor = when {
        isRevealed -> MaterialTheme.colorScheme.primary
        isMissedReveal -> MaterialTheme.colorScheme.error
        else -> MaterialTheme.colorScheme.outline
    }
    val textColor = when {
        isRevealed -> MaterialTheme.colorScheme.onPrimaryContainer
        isMissedReveal -> MaterialTheme.colorScheme.error
        else -> Color.Transparent
    }

    Surface(
        shape = RoundedCornerShape(11.dp),
        color = bgColor,
        border = BorderStroke(if (showText) 1.6.dp else 1.2.dp, borderColor),
        tonalElevation = if (showText) 2.dp else 0.dp,
        modifier = Modifier
            .size(width = width, height = height)
            .scale(scale)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = if (showText) token else "",
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = if (token.length > 1) (fontSizeSp - 2).sp else fontSizeSp.sp,
                color = textColor,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun GameResultOverlay(
    gameState: GameUiState,
    currentStreak: Int,
    onNextWord: () -> Unit,
    onBackToCategories: () -> Unit
) {
    val isWon = gameState.status == GameStatus.WON
    val accentColor = if (isWon) EmeraldSuccess else MaterialTheme.colorScheme.error

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.55f))
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp,
            shadowElevation = 12.dp,
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 420.dp)
                .testTag(if (isWon) "win_dialog" else "loss_dialog")
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .background(accentColor.copy(alpha = 0.14f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isWon) {
                            Icons.Filled.EmojiEvents
                        } else {
                            Icons.Filled.SentimentDissatisfied
                        },
                        contentDescription = null,
                        tint = accentColor,
                        modifier = Modifier.size(38.dp)
                    )
                }

                Text(
                    text = stringResource(if (isWon) R.string.win_title else R.string.loss_title),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = stringResource(if (isWon) R.string.win_subtitle else R.string.loss_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                if (isWon) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = EmeraldSuccess.copy(alpha = 0.14f)
                        ) {
                            Text(
                                text = "+${gameState.lastScoreEarned} ball",
                                style = MaterialTheme.typography.labelLarge,
                                color = EmeraldSuccess,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                        if (currentStreak > 0) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = MaterialTheme.colorScheme.tertiaryContainer
                            ) {
                                Text(
                                    text = "Seriya: $currentStreak",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.hidden_word_label),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = gameState.currentEntry.word,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = gameState.currentEntry.hint,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Button(
                    onClick = onNextWord,
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    contentPadding = PaddingValues(vertical = 14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("next_word_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Refresh,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.next_word),
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                OutlinedButton(
                    onClick = onBackToCategories,
                    shape = RoundedCornerShape(16.dp),
                    contentPadding = PaddingValues(vertical = 13.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("back_categories_button")
                ) {
                    Text(
                        text = stringResource(R.string.back_categories),
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}
