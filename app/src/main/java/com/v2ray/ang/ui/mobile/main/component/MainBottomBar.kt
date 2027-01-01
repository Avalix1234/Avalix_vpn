package com.v2ray.ang.ui.mobile.main.component

import androidx.compose.foundation.background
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
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.v2ray.ang.R
import com.v2ray.ang.ui.mobile.main.MainAction

private val AkCard = Color(0xF0141416)
private val AkDivider = Color(0xFF262629)
private val AkSecondary = Color(0xFF8E8E93)

@Composable
fun MainConnectionHero(
    displayText: String,
    isRunning: Boolean,
    subtitle: String,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val haptics = LocalHapticFeedback.current
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        ParticleSphereView(
            connected = isRunning,
            modifier = Modifier
                .size(244.dp)
                .clip(CircleShape)
                .clickable {
                    haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                    onToggle()
                },
            diameter = 244.dp
        )
        Text(
            text = displayText,
            color = Color(0xFFE7E7EA),
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(top = 12.dp)
        )
        if (subtitle.isNotBlank()) {
            Text(
                text = subtitle,
                color = AkSecondary,
                fontSize = 13.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(top = 6.dp, start = 28.dp, end = 28.dp)
            )
        }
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
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .background(AkCard)
            .padding(horizontal = 18.dp, vertical = 7.dp)
    ) {
        ControlRow(
            icon = R.drawable.ic_subscriptions_24dp,
            title = "Сервер / Подписка",
            subtitle = serverLabel,
            onClick = onOpenServers
        )
        androidx.compose.material3.HorizontalDivider(
            color = AkDivider,
            thickness = 1.dp,
            modifier = Modifier.padding(start = 48.dp)
        )
        ControlRow(
            icon = R.drawable.ic_routing_24dp,
            title = "Маршрутизация",
            subtitle = "Режим прокси и правила трафика",
            onClick = { onNavigate(MainDestination.Routing) }
        )
        androidx.compose.material3.HorizontalDivider(
            color = AkDivider,
            thickness = 1.dp,
            modifier = Modifier.padding(start = 48.dp)
        )
        ControlRow(
            icon = R.drawable.ic_per_apps_24dp,
            title = "Прокси для приложений",
            subtitle = "Раздельное туннелирование",
            onClick = { onNavigate(MainDestination.PerAppProxy) }
        )
        androidx.compose.material3.HorizontalDivider(
            color = AkDivider,
            thickness = 1.dp,
            modifier = Modifier.padding(start = 48.dp)
        )
        ControlRow(
            icon = R.drawable.ic_settings_24dp,
            title = "Настройки",
            subtitle = "Параметры клиента",
            onClick = { onNavigate(MainDestination.Settings) }
        )
    }
}

@Composable
private fun ControlRow(
    icon: Int,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            modifier = Modifier.size(34.dp),
            shape = RoundedCornerShape(11.dp),
            color = Color(0xFF202022)
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = null,
                tint = Color(0xFFE6E6E8),
                modifier = Modifier.padding(8.dp)
            )
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 13.dp)
        ) {
            Text(title, color = Color(0xFFF4F4F5), fontSize = 15.sp, fontWeight = FontWeight.Medium)
            Spacer(Modifier.height(3.dp))
            Text(subtitle, color = AkSecondary, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        Icon(
            painter = painterResource(R.drawable.ic_chevron_right_24dp),
            contentDescription = null,
            tint = AkSecondary,
            modifier = Modifier.size(19.dp)
        )
    }
}
