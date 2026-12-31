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
    val radius = size.minDimension * 0.405f * breathing
    val center = Offset(size.width / 2f, size.height / 2f)
    val latitudeSteps = 22
    val longitudeSteps = 42

    for (latIndex in 1 until latitudeSteps) {
        val latitude = -PI / 2.0 + PI * latIndex / latitudeSteps
        val ringRadius = cos(latitude)
        for (lonIndex in 0 until longitudeSteps) {
            val longitude = 2.0 * PI * lonIndex / longitudeSteps + rotation
            val x3 = ringRadius * cos(longitude)
            val y3 = sin(latitude)
            val z3 = ringRadius * sin(longitude)
            val perspective = 0.82f + ((z3 + 1.0) * 0.18).toFloat()
            val x = center.x + (x3.toFloat() * radius * perspective)
            val y = center.y + (y3.toFloat() * radius * perspective)
            val depth = ((z3 + 1.0) / 2.0).toFloat()
            val alpha = ((0.18f + depth * 0.72f) * brightness).coerceIn(0.08f, 0.96f)
            val dotRadius = (1.0f + depth * 1.15f) * (size.minDimension / 184f)
            drawCircle(
                color = Color.White.copy(alpha = alpha),
                radius = dotRadius,
                center = Offset(x, y)
            )
        }
    }
}
