package com.v2ray.ang.ui.mobile.main.component

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

@Composable
fun ParticleSphereView(
    connected: Boolean,
    modifier: Modifier = Modifier,
    diameter: Dp = 184.dp
) {
    val transition = rememberInfiniteTransition(label = "ak-particle-sphere")
    val rotation by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(if (connected) 9000 else 18000, easing = LinearEasing)),
        label = "rotation"
    )
    val breathing by transition.animateFloat(
        initialValue = 0.965f,
        targetValue = 1.035f,
        animationSpec = infiniteRepeatable(tween(1900), RepeatMode.Reverse),
        label = "breathing"
    )

    Canvas(modifier = modifier.size(diameter)) {
        drawParticleSphere(rotation, if (connected) 1f else 0.68f, breathing)
    }
}

private fun DrawScope.drawParticleSphere(rotation: Float, brightness: Float, breathing: Float) {
    // Layered spiral rings create the soft, deep vortex shown in the AK reference.
    // The deterministic distribution keeps the particle field stable between frames.
    val pointCount = 1450
    val center = Offset(size.width / 2f, size.height / 2f)
    val maxRadius = size.minDimension * 0.455f * breathing
    val spin = rotation.toDouble()
    val golden = PI * (3.0 - sqrt(5.0))

    for (index in 0 until pointCount) {
        val t = (index + 0.5) / pointCount.toDouble()
        val band = (index % 7) / 6.0
        val jitter = sin(index * 12.9898) * 0.045
        val radialWave = 0.58 + 0.23 * sin(t * PI * 11.0 + spin * 1.4 + band * 1.7)
        val radiusRatio = (radialWave + jitter + (t - 0.5) * 0.10).coerceIn(0.10, 0.98)
        val angle = index * golden + spin * (0.32 + t * 0.88) + sin(t * PI * 4.0) * 0.55
        val xNorm = cos(angle) * radiusRatio
        val yNorm = sin(angle) * radiusRatio * (0.72 + 0.18 * cos(angle * 2.0))
        val depth = (0.5 + 0.5 * sin(angle * 1.7 + t * 18.0)).toFloat()
        val x = center.x + (xNorm * maxRadius).toFloat()
        val y = center.y + (yNorm * maxRadius).toFloat()
        val edgeFade = (1.0 - radiusRatio * 0.38).toFloat()
        val alpha = ((0.12f + depth * 0.48f) * edgeFade * brightness).coerceIn(0.035f, 0.78f)
        val dotRadius = (0.45f + depth * 0.95f) * (size.minDimension / 292f)

        drawCircle(
            color = Color.White.copy(alpha = alpha * 0.10f),
            radius = dotRadius * 3.2f,
            center = Offset(x, y)
        )
        drawCircle(
            color = Color.White.copy(alpha = alpha),
            radius = dotRadius,
            center = Offset(x, y)
        )
    }
}
