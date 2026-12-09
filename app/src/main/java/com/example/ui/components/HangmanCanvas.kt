package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.example.ui.game.GameStatus
import kotlin.math.cos
import kotlin.math.sin

private data class ConfettiParticle(
    val xFraction: Float,
    val speed: Float,
    val phase: Float,
    val radius: Float,
    val colorIndex: Int
)

@Composable
fun HangmanCanvas(
    wrongGuesses: Int,
    status: GameStatus,
    contentDescriptionText: String,
    modifier: Modifier = Modifier
) {
    val headProgress by animateFloatAsState(
        targetValue = if (wrongGuesses >= 1) 1f else 0f,
        animationSpec = tween(320, easing = FastOutSlowInEasing),
        label = "head"
    )
    val bodyProgress by animateFloatAsState(
        targetValue = if (wrongGuesses >= 2) 1f else 0f,
        animationSpec = tween(280, easing = FastOutSlowInEasing),
        label = "body"
    )
    val leftArmProgress by animateFloatAsState(
        targetValue = if (wrongGuesses >= 3) 1f else 0f,
        animationSpec = tween(260, easing = FastOutSlowInEasing),
        label = "leftArm"
    )
    val rightArmProgress by animateFloatAsState(
        targetValue = if (wrongGuesses >= 4) 1f else 0f,
        animationSpec = tween(260, easing = FastOutSlowInEasing),
        label = "rightArm"
    )
    val leftLegProgress by animateFloatAsState(
        targetValue = if (wrongGuesses >= 5) 1f else 0f,
        animationSpec = tween(260, easing = FastOutSlowInEasing),
        label = "leftLeg"
    )
    val rightLegProgress by animateFloatAsState(
        targetValue = if (wrongGuesses >= 6) 1f else 0f,
        animationSpec = tween(260, easing = FastOutSlowInEasing),
        label = "rightLeg"
    )

    val infiniteTransition = rememberInfiniteTransition(label = "sway")
    val swayAngle by infiniteTransition.animateFloat(
        initialValue = -1.6f,
        targetValue = 1.6f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "swayAngle"
    )

    val confettiProgress = remember { Animatable(0f) }
    LaunchedEffect(status) {
        if (status == GameStatus.WON) {
            confettiProgress.snapTo(0f)
            confettiProgress.animateTo(1f, animationSpec = tween(1800, easing = LinearEasing))
        } else {
            confettiProgress.snapTo(0f)
        }
    }

    val particles = remember {
        List(24) { idx ->
            ConfettiParticle(
                xFraction = ((idx * 37) % 100) / 100f,
                speed = 0.7f + ((idx * 19) % 10) * 0.06f,
                phase = ((idx * 53) % 100) / 100f * 6.28f,
                radius = 4f + (idx % 4) * 1.5f,
                colorIndex = idx % 4
            )
        }
    }

    val gallowsColor = MaterialTheme.colorScheme.outline
    val postColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.72f)
    val ropeColor = MaterialTheme.colorScheme.secondary
    val figureColor = when {
        status == GameStatus.LOST -> MaterialTheme.colorScheme.error
        wrongGuesses >= 4 -> MaterialTheme.colorScheme.error.copy(alpha = 0.9f)
        else -> MaterialTheme.colorScheme.primary
    }
    val backdropColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
    val confettiColors = listOf(
        MaterialTheme.colorScheme.primary,
        MaterialTheme.colorScheme.secondary,
        MaterialTheme.colorScheme.tertiary,
        Color(0xFF1F8A5B)
    )

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .semantics { contentDescription = contentDescriptionText }
    ) {
        val w = size.width
        val h = size.height
        val strokeWidth = (minOf(w, h) * 0.028f).coerceIn(4f, 10f)
        val figureStroke = (minOf(w, h) * 0.025f).coerceIn(4f, 9f)

        // Subtle decorative arch/halo behind gallows
        drawCircle(
            color = backdropColor,
            radius = minOf(w, h) * 0.40f,
            center = Offset(w * 0.52f, h * 0.50f)
        )

        // Gallows coordinates
        val baseY = h * 0.88f
        val baseStartX = w * 0.16f
        val baseEndX = w * 0.52f
        val postX = w * 0.28f
        val topY = h * 0.12f
        val beamEndX = w * 0.64f
        val ropeBottomY = h * 0.24f

        // Base platform
        drawLine(
            color = postColor,
            start = Offset(baseStartX, baseY),
            end = Offset(baseEndX, baseY),
            strokeWidth = strokeWidth * 1.15f,
            cap = StrokeCap.Round
        )
        // Ground tick accent
        drawLine(
            color = gallowsColor.copy(alpha = 0.5f),
            start = Offset(w * 0.12f, baseY + strokeWidth * 0.6f),
            end = Offset(w * 0.88f, baseY + strokeWidth * 0.6f),
            strokeWidth = strokeWidth * 0.45f,
            cap = StrokeCap.Round
        )
        // Vertical post
        drawLine(
            color = postColor,
            start = Offset(postX, baseY),
            end = Offset(postX, topY),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round
        )
        // Top beam
        drawLine(
            color = postColor,
            start = Offset(postX, topY),
            end = Offset(beamEndX, topY),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round
        )
        // Corner brace
        drawLine(
            color = postColor,
            start = Offset(postX, topY + h * 0.14f),
            end = Offset(postX + w * 0.12f, topY),
            strokeWidth = strokeWidth * 0.8f,
            cap = StrokeCap.Round
        )

        val pivot = Offset(beamEndX, topY)
        val effectiveAngle = if (wrongGuesses > 0 && status == GameStatus.PLAYING) swayAngle else 0f

        rotate(degrees = effectiveAngle, pivot = pivot) {
            // Rope
            drawLine(
                color = ropeColor,
                start = pivot,
                end = Offset(beamEndX, ropeBottomY),
                strokeWidth = strokeWidth * 0.65f,
                cap = StrokeCap.Round
            )

            val headRadius = minOf(w, h) * 0.085f
            val headCenterY = ropeBottomY + headRadius

            // Stage 1: Head
            if (headProgress > 0f) {
                drawArc(
                    color = figureColor,
                    startAngle = -90f,
                    sweepAngle = 360f * headProgress,
                    useCenter = false,
                    topLeft = Offset(beamEndX - headRadius, ropeBottomY),
                    size = Size(headRadius * 2f, headRadius * 2f),
                    style = Stroke(width = figureStroke, cap = StrokeCap.Round)
                )

                // Facial expression once head is mostly drawn
                if (headProgress > 0.85f) {
                    val eyeOffsetX = headRadius * 0.34f
                    val eyeY = headCenterY - headRadius * 0.16f
                    val eyeRadius = headRadius * 0.11f

                    if (status == GameStatus.LOST) {
                        val crossSize = headRadius * 0.16f
                        // Left X eye
                        drawLine(
                            color = figureColor,
                            start = Offset(beamEndX - eyeOffsetX - crossSize, eyeY - crossSize),
                            end = Offset(beamEndX - eyeOffsetX + crossSize, eyeY + crossSize),
                            strokeWidth = figureStroke * 0.55f,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = figureColor,
                            start = Offset(beamEndX - eyeOffsetX + crossSize, eyeY - crossSize),
                            end = Offset(beamEndX - eyeOffsetX - crossSize, eyeY + crossSize),
                            strokeWidth = figureStroke * 0.55f,
                            cap = StrokeCap.Round
                        )
                        // Right X eye
                        drawLine(
                            color = figureColor,
                            start = Offset(beamEndX + eyeOffsetX - crossSize, eyeY - crossSize),
                            end = Offset(beamEndX + eyeOffsetX + crossSize, eyeY + crossSize),
                            strokeWidth = figureStroke * 0.55f,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = figureColor,
                            start = Offset(beamEndX + eyeOffsetX + crossSize, eyeY - crossSize),
                            end = Offset(beamEndX + eyeOffsetX - crossSize, eyeY + crossSize),
                            strokeWidth = figureStroke * 0.55f,
                            cap = StrokeCap.Round
                        )
                        // Sad mouth arc
                        drawArc(
                            color = figureColor,
                            startAngle = 200f,
                            sweepAngle = 140f,
                            useCenter = false,
                            topLeft = Offset(beamEndX - headRadius * 0.34f, headCenterY + headRadius * 0.25f),
                            size = Size(headRadius * 0.68f, headRadius * 0.42f),
                            style = Stroke(width = figureStroke * 0.55f, cap = StrokeCap.Round)
                        )
                    } else {
                        // Normal or worried eyes
                        drawCircle(
                            color = figureColor,
                            radius = eyeRadius,
                            center = Offset(beamEndX - eyeOffsetX, eyeY)
                        )
                        drawCircle(
                            color = figureColor,
                            radius = eyeRadius,
                            center = Offset(beamEndX + eyeOffsetX, eyeY)
                        )
                        if (status == GameStatus.WON) {
                            // Happy smile
                            drawArc(
                                color = figureColor,
                                startAngle = 20f,
                                sweepAngle = 140f,
                                useCenter = false,
                                topLeft = Offset(beamEndX - headRadius * 0.35f, headCenterY + headRadius * 0.05f),
                                size = Size(headRadius * 0.70f, headRadius * 0.45f),
                                style = Stroke(width = figureStroke * 0.55f, cap = StrokeCap.Round)
                            )
                        } else if (wrongGuesses >= 4) {
                            // Tense straight/wavy mouth
                            drawLine(
                                color = figureColor,
                                start = Offset(beamEndX - headRadius * 0.28f, headCenterY + headRadius * 0.34f),
                                end = Offset(beamEndX + headRadius * 0.28f, headCenterY + headRadius * 0.34f),
                                strokeWidth = figureStroke * 0.55f,
                                cap = StrokeCap.Round
                            )
                        }
                    }
                }
            }

            val neckY = ropeBottomY + headRadius * 2f
            val hipY = neckY + h * 0.23f

            // Stage 2: Torso
            if (bodyProgress > 0f) {
                val currentEndY = neckY + (hipY - neckY) * bodyProgress
                drawLine(
                    color = figureColor,
                    start = Offset(beamEndX, neckY),
                    end = Offset(beamEndX, currentEndY),
                    strokeWidth = figureStroke,
                    cap = StrokeCap.Round
                )
            }

            val shoulderY = neckY + h * 0.05f
            val armSpanX = w * 0.11f
            val armEndY = shoulderY + h * 0.11f

            // Stage 3: Left Arm
            if (leftArmProgress > 0f) {
                drawLine(
                    color = figureColor,
                    start = Offset(beamEndX, shoulderY),
                    end = Offset(
                        beamEndX - armSpanX * leftArmProgress,
                        shoulderY + (armEndY - shoulderY) * leftArmProgress
                    ),
                    strokeWidth = figureStroke,
                    cap = StrokeCap.Round
                )
            }

            // Stage 4: Right Arm
            if (rightArmProgress > 0f) {
                drawLine(
                    color = figureColor,
                    start = Offset(beamEndX, shoulderY),
                    end = Offset(
                        beamEndX + armSpanX * rightArmProgress,
                        shoulderY + (armEndY - shoulderY) * rightArmProgress
                    ),
                    strokeWidth = figureStroke,
                    cap = StrokeCap.Round
                )
            }

            val legSpanX = w * 0.10f
            val legEndY = hipY + h * 0.15f

            // Stage 5: Left Leg
            if (leftLegProgress > 0f) {
                drawLine(
                    color = figureColor,
                    start = Offset(beamEndX, hipY),
                    end = Offset(
                        beamEndX - legSpanX * leftLegProgress,
                        hipY + (legEndY - hipY) * leftLegProgress
                    ),
                    strokeWidth = figureStroke,
                    cap = StrokeCap.Round
                )
            }

            // Stage 6: Right Leg
            if (rightLegProgress > 0f) {
                val path = Path().apply {
                    moveTo(beamEndX, hipY)
                    lineTo(
                        beamEndX + legSpanX * rightLegProgress,
                        hipY + (legEndY - hipY) * rightLegProgress
                    )
                }
                drawPath(
                    path = path,
                    color = figureColor,
                    style = Stroke(
                        width = figureStroke,
                        cap = StrokeCap.Round,
                        join = StrokeJoin.Round
                    )
                )
            }
        }

        // Win confetti overlay
        val cp = confettiProgress.value
        if (status == GameStatus.WON && cp > 0f && cp < 1f) {
            val alpha = (1f - cp).coerceIn(0f, 1f)
            particles.forEach { p ->
                val px = w * p.xFraction + sin(cp * 8f + p.phase) * 18f
                val py = (h * 0.1f) + (cp * p.speed * h * 0.85f)
                val pyWrapped = py % h
                drawCircle(
                    color = confettiColors[p.colorIndex].copy(alpha = alpha * 0.9f),
                    radius = p.radius + cos(cp * 6f + p.phase) * 1.5f,
                    center = Offset(px, pyWrapped)
                )
            }
        }
    }
}
