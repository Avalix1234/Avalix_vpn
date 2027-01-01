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
    // A soft particle torus: the open centre and uneven cloud thickness recreate
    // the floating vortex in the visual reference rather than a latitude sphere.
    val pointCount = 2200
    val center = Offset(size.width / 2f, size.height / 2f)
    val scale = size.minDimension * 0.43f * breathing
    val spin = rotation.toDouble()
    val tilt = -0.34
    val cosTilt = cos(tilt)
    val sinTilt = sin(tilt)

    for (index in 0 until pointCount) {
        val seed = index.toDouble()
        val around = seed * 2.399963229728653 + spin * (0.34 + (index % 13) * 0.003)
        val tube = seed * 1.618033988749895 + sin(seed * 0.071) * 0.34
        val noiseA = sin(seed * 12.9898) * 0.5 + 0.5
        val noiseB = sin(seed * 78.233 + 1.7) * 0.5 + 0.5

        // Concentrate most particles on a thick ring, with wispy outer strands.
        val majorRadius = 0.47 + (noiseA - 0.5) * 0.055
        val tubeRadius = 0.105 + noiseB * 0.105
        val local = majorRadius + tubeRadius * cos(tube)
        val x0 = local * cos(around)
        val z0 = local * sin(around)
        val y0 = tubeRadius * sin(tube) * 0.78 + (noiseA - 0.5) * 0.10

        val yTilted = y0 * cosTilt - z0 * sinTilt
        val zTilted = y0 * sinTilt + z0 * cosTilt
        val depth = ((zTilted + 0.72) / 1.55).coerceIn(0.0, 1.0)
        val perspective = 0.91 + depth * 0.17
        val x = center.x + (x0 * scale * perspective).toFloat()
        val y = center.y + (yTilted * scale * perspective).toFloat()

        val wispy = (0.62 + noiseA * 0.38).toFloat()
        val alpha = ((0.055 + depth * 0.43) * wispy * brightness).toFloat()
            .coerceIn(0.025f, 0.72f)
        val dotRadius = (0.38f + depth.toFloat() * 0.78f) * (size.minDimension / 300f)

        drawCircle(
            color = Color.White.copy(alpha = alpha * 0.13f),
            radius = dotRadius * 3.8f,
            center = Offset(x, y)
        )
        drawCircle(
            color = Color.White.copy(alpha = alpha),
            radius = dotRadius,
            center = Offset(x, y)
        )
    }
}
