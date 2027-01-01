package com.v2ray.ang.ui.mobile.main.component

import androidx.compose.animation.animateColorAsState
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
        animationSpec = infiniteRepeatable(
            tween(if (connected) 52000 else 68000, easing = LinearEasing)
        ),
        label = "rotation"
    )
    val breathing by transition.animateFloat(
        initialValue = 0.985f,
        targetValue = 1.015f,
        animationSpec = infiniteRepeatable(tween(2400), RepeatMode.Reverse),
        label = "breathing"
    )

    Canvas(modifier = modifier.size(diameter)) {
        val particleColor by animateColorAsState(
            targetValue = if (connected) Color(0xFFBDA9E8) else Color.White,
            animationSpec = tween(durationMillis = 900),
            label = "sphere-connection-color"
        )
        val brightness = if (connected) 0.46f else 0.40f
        drawParticleSphere(rotation, brightness, breathing, particleColor)
    }
}

/** Uniform Fibonacci point distribution on a true 3D spherical shell. */
private fun DrawScope.drawParticleSphere(
    rotation: Float,
    brightness: Float,
    breathing: Float,
    particleColor: Color
) {
    val pointCount = 1850
    val center = Offset(size.width / 2f, size.height / 2f)
    val radius = size.minDimension * 0.465f * breathing
    val spin = rotation.toDouble()
    val goldenAngle = PI * (3.0 - sqrt(5.0))

    for (index in 0 until pointCount) {
        val t = (index + 0.5) / pointCount.toDouble()
        val y = 1.0 - 2.0 * t
        val ringRadius = sqrt((1.0 - y * y).coerceAtLeast(0.0))
        val angle = index * goldenAngle
        val x0 = cos(angle) * ringRadius
        val z0 = sin(angle) * ringRadius

        // Rotate around the vertical axis; the projected silhouette stays circular.
        val x3 = x0 * cos(spin) - z0 * sin(spin)
        val z3 = x0 * sin(spin) + z0 * cos(spin)
        val depth = ((z3 + 1.0) / 2.0).coerceIn(0.0, 1.0)
        val perspective = 0.94 + depth * 0.06
        val x = center.x + (x3 * radius * perspective).toFloat()
        val yPos = center.y + (y * radius * perspective).toFloat()

        val edgeFade = (0.28 + depth * 0.72).toFloat()
        val alpha = (brightness * edgeFade * 0.62f).coerceIn(0.035f, 0.34f)
        val dotRadius = (0.58f + depth.toFloat() * 0.38f) * (size.minDimension / 316f)

        drawCircle(
            color = particleColor.copy(alpha = alpha * 0.045f),
            radius = dotRadius * 2.2f,
            center = Offset(x, yPos)
        )
        drawCircle(
            color = particleColor.copy(alpha = alpha),
            radius = dotRadius,
            center = Offset(x, yPos)
        )
    }
}
