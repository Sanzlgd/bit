package com.example.ui.components

import android.view.HapticFeedbackConstants
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Standard Glassmorphic card surface with frosted-glass effect:
 * - High backdrop-blur (simulated layer styling plus soft highlights)
 * - Transparent frosted fill (white with extremely low opacity)
 * - Refractive double-border gradient (for premium edge highlights)
 */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(24.dp),
    borderWidth: Dp = 1.dp,
    frostedOpacity: Float = 0.08f,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .shadow(elevation = 6.dp, shape = shape, clip = false)
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = frostedOpacity + 0.05f),
                        Color.White.copy(alpha = frostedOpacity)
                    )
                )
            )
            .border(
                width = borderWidth,
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.25f),
                        Color.White.copy(alpha = 0.05f),
                        Color.Black.copy(alpha = 0.15f)
                    ),
                    start = Offset(0f, 0f),
                    end = Offset(100f, 400f)
                ),
                shape = shape
            )
    ) {
        content()
    }
}

/**
 * A highly immersive iOS/Apple-style micro-interaction modifier that:
 * 1. Scales down slightly on press
 * 2. Triggers professional haptic feedback upon down and up actions
 * 3. Quickly springs back with physical bouncy elastic response (Medium Dampening)
 */
@Composable
fun Modifier.appleSpringClick(
    onClick: () -> Unit
): Modifier {
    val view = LocalView.current
    var isPressed by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.92f else 1.0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "clickScale"
    )

    return this
        .scale(scale)
        .pointerInput(Unit) {
            detectTapGestures(
                onPress = {
                    isPressed = true
                    // Light click haptic on press down
                    view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
                    try {
                        awaitRelease()
                    } finally {
                        isPressed = false
                        // Tactile confirmation haptic on release
                        view.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
                        onClick()
                    }
                }
            )
        }
}

/**
 * Adds an elegant shimmering premium metallic sweep across components.
 */
@Composable
fun Modifier.shimmerMetallicSheen(): Modifier {
    val infiniteTransition = rememberInfiniteTransition(label = "shimmer")
    val translationX by infiniteTransition.animateFloat(
        initialValue = -600f,
        targetValue = 1200f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = EaseInOutSine),
            repeatMode = RepeatMode.Restart
        ),
        label = "sheenPos"
    )

    return this.drawBehind {
        val shimmerWidth = size.width * 0.4f
        val gradientBrush = Brush.linearGradient(
            colors = listOf(
                Color.Transparent,
                Color.White.copy(alpha = 0.0f),
                Color.White.copy(alpha = 0.35f), // Shimming bright metallic core highlight
                Color.White.copy(alpha = 0.0f),
                Color.Transparent
            ),
            start = Offset(translationX, 0f),
            end = Offset(translationX + shimmerWidth, size.height)
        )
        drawRect(brush = gradientBrush)
    }
}
