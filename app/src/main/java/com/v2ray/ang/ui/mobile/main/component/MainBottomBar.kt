package com.v2ray.ang.ui.mobile.main.component

import androidx.compose.foundation.background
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
import com.v2ray.ang.ui.mobile.main.MainAction

private val AkPanel = Color(0xE8171719)
private val AkBorder = Color(0xFF29292D)
private val AkMuted = Color(0xFF85858B)

@Composable
fun MainConnectionHero(
    displayText: String,
    isRunning: Boolean,
    subtitle: String,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val haptics = androidx.compose.ui.platform.LocalHapticFeedback.current
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        ParticleSphereView(
            connected = isRunning,
            modifier = Modifier
                .size(292.dp)
                .clip(CircleShape)
                .clickable {
                    haptics.performHapticFeedback(
                        androidx.compose.ui.hapticfeedback.HapticFeedbackType.LongPress
                    )
                    onToggle()
                },
            diameter = 292.dp
        )
        Text(
            text = displayText,
            color = Color(0xFFF0F0F2),
            fontSize = 19.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(top = 18.dp)
        )
        Text(
            text = if (isRunning) subtitle else "Swipe card to connect",
            color = AkMuted,
            fontSize = 12.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 8.dp, start = 28.dp, end = 28.dp)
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
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp)
                .clickable(onClick = onOpenServers),
            shape = RoundedCornerShape(22.dp),
            color = AkPanel,
            border = androidx.compose.foundation.BorderStroke(1.dp, AkBorder)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 17.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    modifier = Modifier.size(42.dp),
                    shape = RoundedCornerShape(14.dp),
                    color = Color(0xFF242427)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_subscriptions_24dp),
                        contentDescription = null,
                        tint = Color(0xFFE9E9EB),
                        modifier = Modifier.padding(10.dp)
                    )
                }
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 14.dp)
                ) {
                    Text(
                        text = serverLabel.takeIf { it.isNotBlank() } ?: "Choose location",
                        color = Color(0xFFF4F4F5),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(5.dp))
                    Text(
                        text = "SERVER LOCATION  ·  TAP TO CHANGE",
                        color = AkMuted,
                        fontSize = 9.sp,
                        letterSpacing = 1.1.sp,
                        maxLines = 1
                    )
                }
                Icon(
                    painter = painterResource(R.drawable.ic_chevron_right_24dp),
                    contentDescription = "Choose server",
                    tint = AkMuted,
                    modifier = Modifier.size(19.dp)
                )
            }
        }

        Spacer(Modifier.height(14.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 72.dp),
            shape = CircleShape,
            color = Color(0xE8202022),
            border = androidx.compose.foundation.BorderStroke(1.dp, AkBorder)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                DockItem(
                    icon = R.drawable.ic_subscriptions_24dp,
                    label = "Servers",
                    selected = true,
                    onClick = onOpenServers
                )
                DockItem(
                    icon = R.drawable.ic_routing_24dp,
                    label = "Network",
                    selected = false,
                    onClick = { onNavigate(MainDestination.Routing) }
                )
                DockItem(
                    icon = R.drawable.ic_settings_24dp,
                    label = "Settings",
                    selected = false,
                    onClick = { onNavigate(MainDestination.Settings) }
                )
            }
        }
    }
}

@Composable
private fun DockItem(
    icon: Int,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 3.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = label,
            tint = if (selected) Color.White else AkMuted,
            modifier = Modifier.size(18.dp)
        )
        Spacer(Modifier.height(3.dp))
        Text(
            text = label,
            color = if (selected) Color.White else AkMuted,
            fontSize = 9.sp,
            fontWeight = if (selected) FontWeight.Medium else FontWeight.Normal
        )
    }
}
