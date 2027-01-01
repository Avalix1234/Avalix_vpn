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
    // Fibonacci distribution avoids the visible horizontal latitude bands of a
    // latitude/longitude grid and gives the sphere a more natural particle field.
    val pointCount = 520
    val goldenAngle = PI * (3.0 - sqrt(5.0))
    val radius = size.minDimension * 0.405f * breathing
    val center = Offset(size.width / 2f, size.height / 2f)
    val cosRotation = cos(rotation.toDouble())
    val sinRotation = sin(rotation.toDouble())

    for (index in 0 until pointCount) {
        val y3 = 1.0 - 2.0 * (index + 0.5) / pointCount
        val ringRadius = sqrt((1.0 - y3 * y3).coerceAtLeast(0.0))
        val angle = goldenAngle * index
        val x0 = ringRadius * cos(angle)
        val z0 = ringRadius * sin(angle)

        // Rotate around the vertical axis and add a slight perspective projection.
        val x3 = x0 * cosRotation + z0 * sinRotation
        val z3 = -x0 * sinRotation + z0 * cosRotation
        val depth = ((z3 + 1.0) / 2.0).toFloat()
        val perspective = 0.88f + depth * 0.16f
        val x = center.x + (x3.toFloat() * radius * perspective)
        val y = center.y + (y3.toFloat() * radius * perspective)
        val alpha = ((0.20f + depth * 0.72f) * brightness).coerceIn(0.08f, 0.96f)
        val dotRadius = (0.85f + depth * 1.25f) * (size.minDimension / 184f)

        // A faint halo gives the brighter foreground particles a restrained glow.
        drawCircle(
            color = Color.White.copy(alpha = alpha * 0.12f),
            radius = dotRadius * 2.3f,
            center = Offset(x, y)
        )
        drawCircle(
            color = Color.White.copy(alpha = alpha),
            radius = dotRadius,
            center = Offset(x, y)
        )
    }
}
