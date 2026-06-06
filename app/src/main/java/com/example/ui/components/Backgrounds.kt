package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import kotlin.math.cos
import kotlin.math.sin

/**
 * A highly futuristic, premium background with moving, soft holographic aurora gradients
 * (neon blues, deep purples, and subtle magentas) shifting smoothly.
 */
@Composable
fun HolographicAuroraBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "aurora")

    // We animate time to drive smooth organic sine/cosine trigonometric movements of the gradient centers.
    val animatedTime1 by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 2 * Math.PI.toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(22000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "auroraTime1"
    )

    val animatedTime2 by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 2 * Math.PI.toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(17000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "auroraTime2"
    )

    val animatedTime3 by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 2 * Math.PI.toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(19000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "auroraTime3"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF070B13)) // Deep dark space velvet canvas
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            if (width > 0 && height > 0) {
                // Glow 1: Neon Cyan/Blue floating on the upper-left
                val x1 = width * (0.3f + 0.15f * cos(animatedTime1))
                val y1 = height * (0.3f + 0.12f * sin(animatedTime1))
                val r1 = width * (0.6f + 0.08f * sin(animatedTime1 * 1.5f))

                drawRadialGlow(
                    center = Offset(x1, y1),
                    radius = r1,
                    color = Color(0xFF00F0FF), // Neon Cyan
                    alpha = 0.28f
                )

                // Glow 2: Deep Magical Purple floating on the bottom-right
                val x2 = width * (0.7f + 0.18f * sin(animatedTime2))
                val y2 = height * (0.6f + 0.15f * cos(animatedTime2))
                val r2 = width * (0.7f + 0.10f * cos(animatedTime2 * 1.2f))

                drawRadialGlow(
                    center = Offset(x2, y2),
                    radius = r2,
                    color = Color(0xFF8F00FF), // Neon Deep Purple
                    alpha = 0.32f
                )

                // Glow 3: Subtle Vibrant Magenta shifting in the center-top
                val x3 = width * (0.5f + 0.12f * cos(animatedTime3 + 1f))
                val y3 = height * (0.2f + 0.10f * sin(animatedTime3 - 1f))
                val r3 = width * (0.5f + 0.05f * sin(animatedTime3))

                drawRadialGlow(
                    center = Offset(x3, y3),
                    radius = r3,
                    color = Color(0xFFFF007F), // Neon Magenta
                    alpha = 0.22f
                )
            }
        }
        content()
    }
}

private fun DrawScope.drawRadialGlow(
    center: Offset,
    radius: Float,
    color: Color,
    alpha: Float
) {
    if (radius <= 0f) return
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                color.copy(alpha = alpha),
                color.copy(alpha = alpha * 0.4f),
                color.copy(alpha = 0f)
            ),
            center = center,
            radius = radius
        ),
        center = center,
        radius = radius
    )
}
