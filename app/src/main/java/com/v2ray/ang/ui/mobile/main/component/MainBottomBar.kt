package com.v2ray.ang.ui.mobile.main.component

import androidx.compose.foundation.background
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.v2ray.ang.R
import kotlinx.coroutines.delay

private val AkText = Color(0xFFF1F1F2)
private val AkMuted = Color(0xFF85858B)
private val AkLine = Color(0xFF252528)

@Composable
fun MainConnectionHero(
    displayText: String,
    isRunning: Boolean,
    subtitle: String,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
    locationLabel: String = "CHOOSE LOCATION",
    onOpenServers: () -> Unit = {},
    onImport: () -> Unit = {},
    downloadSpeed: String = "—",
    uploadSpeed: String = "—",
    pingValue: String = "—"
) {
    val haptics = androidx.compose.ui.platform.LocalHapticFeedback.current
    val sphereInteraction = remember { MutableInteractionSource() }
    val spherePressed by sphereInteraction.collectIsPressedAsState()
    val sphereScale by animateFloatAsState(
        targetValue = if (spherePressed) 0.94f else 1f,
        animationSpec = tween(durationMillis = 170, easing = FastOutSlowInEasing),
        label = "sphere-press-scale"
    )
    var elapsedSeconds by remember { mutableIntStateOf(0) }

    LaunchedEffect(isRunning) {
        if (!isRunning) {
            elapsedSeconds = 0
        } else {
            while (true) {
                delay(1000)
                elapsedSeconds++
            }
        }
    }

    val timer = "%02d:%02d:%02d".format(
        elapsedSeconds / 3600,
        (elapsedSeconds / 60) % 60,
        elapsedSeconds % 60
    )

    Column(
        modifier = modifier.padding(horizontal = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(9.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(18.dp))
                    .clickable(onClick = onOpenServers)
                    .padding(vertical = 7.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("◉", color = AkMuted, fontSize = 10.sp)
                    Text(
                        text = locationLabel.uppercase(),
                        color = AkMuted,
                        fontSize = 10.sp,
                        letterSpacing = 1.5.sp,
                        modifier = Modifier.padding(start = 7.dp),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Icon(
                        painter = painterResource(R.drawable.ic_chevron_right_24dp),
                        contentDescription = "Choose location",
                        tint = AkMuted,
                        modifier = Modifier.size(14.dp)
                    )
                }
                Text(
                    text = locationLabel.substringAfterLast("·").trim().uppercase()
                        .ifBlank { "SELECT SERVER" },
                    color = AkText,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Light,
                    letterSpacing = 2.4.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 5.dp)
                )
            }
            Surface(
                modifier = Modifier.height(42.dp).clickable(onClick = onImport),
                shape = RoundedCornerShape(22.dp),
                color = Color(0xFF151517),
                border = androidx.compose.foundation.BorderStroke(1.dp, AkLine)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_add_24dp),
                        contentDescription = "Добавить сервер или подписку",
                        tint = AkText,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        "Avalix VPN",
                        color = AkText,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(start = 7.dp)
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 19.dp, start = 10.dp, end = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            MetricItem("DOWNLOAD", downloadSpeed, "Mbps")
            MetricItem("UPLOAD", uploadSpeed, "Mbps")
            MetricItem("PING", pingValue, "ms")
        }

        Surface(
            modifier = Modifier
                .padding(top = 20.dp)
                .clip(RoundedCornerShape(22.dp))
                .clickable(onClick = onOpenServers),
            shape = RoundedCornerShape(22.dp),
            color = Color(0xFF151517),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF303034))
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 11.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("⌖", color = AkMuted, fontSize = 17.sp)
                Column(modifier = Modifier.padding(start = 10.dp, end = 18.dp)) {
                    Text(
                        "ВЫБРАТЬ ЛОКАЦИЮ",
                        color = AkMuted,
                        fontSize = 9.sp,
                        letterSpacing = 1.4.sp
                    )
                    Text(
                        locationLabel,
                        color = AkText,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(top = 3.dp)
                    )
                }
                Icon(
                    painter = painterResource(R.drawable.ic_chevron_right_24dp),
                    contentDescription = "Выбрать локацию",
                    tint = AkMuted,
                    modifier = Modifier.size(16.dp)
                )
            }
        }

        Spacer(Modifier.weight(1f, fill = true))

        ParticleSphereView(
            connected = isRunning,
            modifier = Modifier
                .size(250.dp)
                .graphicsLayer {
                    scaleX = sphereScale
                    scaleY = sphereScale
                }
                .clip(CircleShape)
                .clickable(
                    interactionSource = sphereInteraction,
                    indication = null
                ) {
                    haptics.performHapticFeedback(
                        androidx.compose.ui.hapticfeedback.HapticFeedbackType.LongPress
                    )
                    onToggle()
                },
            diameter = 250.dp
        )

        Spacer(Modifier.weight(1f, fill = true))

        Text(
            text = if (isRunning) timer else displayText.uppercase(),
            color = AkText,
            fontSize = 16.sp,
            letterSpacing = 2.1.sp,
            fontWeight = FontWeight.Light,
            modifier = Modifier.padding(top = 13.dp)
        )
        Text(
            text = if (isRunning) subtitle else "TAP TO CONNECT",
            color = AkMuted,
            fontSize = 10.sp,
            letterSpacing = 1.4.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 6.dp, bottom = 10.dp)
        )
    }
}

@Composable
private fun MetricItem(label: String, value: String, unit: String) {
    Column(horizontalAlignment = Alignment.Start) {
        Text(label, color = AkMuted, fontSize = 9.sp, letterSpacing = 1.1.sp)
        Row(verticalAlignment = Alignment.Bottom, modifier = Modifier.padding(top = 5.dp)) {
            Text(value, color = AkText, fontSize = 19.sp, fontWeight = FontWeight.Light)
            Text(
                unit,
                color = AkMuted,
                fontSize = 9.sp,
                modifier = Modifier.padding(start = 4.dp, bottom = 3.dp)
            )
        }
    }
}

@Composable
private fun BoxConnectButton(isRunning: Boolean) {
    androidx.compose.foundation.layout.Box(
        modifier = Modifier.size(76.dp),
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .size(11.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(if (isRunning) Color.White else Color(0xFFB8B8BC))
        )
    }
}

@Composable
fun MainBottomBar(
    serverLabel: String,
    onOpenServers: () -> Unit,
    onNavigate: (MainDestination) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 48.dp, vertical = 5.dp),
        shape = RoundedCornerShape(32.dp),
        color = Color(0xD9101012),
        border = androidx.compose.foundation.BorderStroke(1.dp, AkLine)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 11.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            DockIcon(R.drawable.ic_subscriptions_24dp, "Servers", true, onOpenServers)
            DockIcon(R.drawable.ic_routing_24dp, "Network", false) {
                onNavigate(MainDestination.Routing)
            }
            DockIcon(R.drawable.ic_settings_24dp, "Settings", false) {
                onNavigate(MainDestination.Settings)
            }
        }
    }
}

@Composable
private fun DockIcon(icon: Int, label: String, selected: Boolean, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .clip(CircleShape)
            .clickable(onClick = onClick)
            .padding(horizontal = 17.dp, vertical = 2.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = label,
            tint = if (selected) Color.White else Color(0xFF68686E),
            modifier = Modifier.size(21.dp)
        )
    }
}
