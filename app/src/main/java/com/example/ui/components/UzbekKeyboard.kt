package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.UzbekAlphabet
import com.example.data.model.UzbekKey
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.OutfitFontFamily

private enum class KeyState {
    UNUSED,
    CORRECT,
    WRONG
}

@Composable
fun UzbekKeyboard(
    correctLetters: Set<String>,
    wrongLetters: Set<String>,
    enabled: Boolean,
    onKeyTap: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(7.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val standardRows = listOf(UzbekAlphabet.row1, UzbekAlphabet.row2, UzbekAlphabet.row3)
        standardRows.forEachIndexed { rowIndex, rowKeys ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = if (rowIndex == 2) 24.dp else 0.dp),
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                rowKeys.forEach { key ->
                    val keyState = when (key.code) {
                        in correctLetters -> KeyState.CORRECT
                        in wrongLetters -> KeyState.WRONG
                        else -> KeyState.UNUSED
                    }
                    KeyboardKeyButton(
                        key = key,
                        keyState = keyState,
                        enabled = enabled && keyState == KeyState.UNUSED,
                        onClick = {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onKeyTap(key.code)
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = stringResource(R.string.special_letters_label),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            UzbekAlphabet.specialRow.forEach { key ->
                val keyState = when (key.code) {
                    in correctLetters -> KeyState.CORRECT
                    in wrongLetters -> KeyState.WRONG
                    else -> KeyState.UNUSED
                }
                KeyboardKeyButton(
                    key = key,
                    keyState = keyState,
                    enabled = enabled && keyState == KeyState.UNUSED,
                    onClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onKeyTap(key.code)
                    },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun KeyboardKeyButton(
    key: UzbekKey,
    keyState: KeyState,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val targetBg = when (keyState) {
        KeyState.CORRECT -> EmeraldSuccess
        KeyState.WRONG -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.55f)
        KeyState.UNUSED -> if (key.isSpecial) {
            MaterialTheme.colorScheme.secondaryContainer
        } else {
            MaterialTheme.colorScheme.surface
        }
    }

    val targetContent = when (keyState) {
        KeyState.CORRECT -> Color.White
        KeyState.WRONG -> MaterialTheme.colorScheme.error.copy(alpha = 0.65f)
        KeyState.UNUSED -> if (key.isSpecial) {
            MaterialTheme.colorScheme.onSecondaryContainer
        } else {
            MaterialTheme.colorScheme.onSurface
        }
    }

    val targetBorder = when (keyState) {
        KeyState.CORRECT -> EmeraldSuccess
        KeyState.WRONG -> MaterialTheme.colorScheme.error.copy(alpha = 0.25f)
        KeyState.UNUSED -> if (key.isSpecial) {
            MaterialTheme.colorScheme.secondary.copy(alpha = 0.6f)
        } else {
            MaterialTheme.colorScheme.outline.copy(alpha = 0.75f)
        }
    }

    val bgColor by animateColorAsState(targetBg, tween(180), label = "keyBg")
    val contentColor by animateColorAsState(targetContent, tween(180), label = "keyText")
    val borderColor by animateColorAsState(targetBorder, tween(180), label = "keyBorder")
    val scale by animateFloatAsState(
        targetValue = if (keyState == KeyState.WRONG) 0.94f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "keyScale"
    )

    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(if (key.isSpecial) 14.dp else 10.dp),
        color = bgColor,
        contentColor = contentColor,
        border = BorderStroke(if (key.isSpecial) 1.5.dp else 1.dp, borderColor),
        tonalElevation = if (keyState == KeyState.UNUSED) 2.dp else 0.dp,
        shadowElevation = if (keyState == KeyState.UNUSED) 1.5.dp else 0.dp,
        modifier = modifier
            .scale(scale)
            .heightIn(min = 48.dp)
            .testTag("key_${key.code}")
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(horizontal = 2.dp, vertical = 6.dp)
        ) {
            Text(
                text = key.label,
                fontFamily = OutfitFontFamily,
                fontWeight = if (key.isSpecial || keyState == KeyState.CORRECT) {
                    FontWeight.Bold
                } else {
                    FontWeight.SemiBold
                },
                fontSize = if (key.isSpecial) 16.sp else 17.sp,
                maxLines = 1
            )
        }
    }
}
