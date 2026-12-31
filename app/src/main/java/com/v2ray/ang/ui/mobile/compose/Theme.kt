package com.v2ray.ang.ui.mobile.compose

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.v2ray.ang.AppConfig
import com.v2ray.ang.handler.AppNotificationManager
import com.v2ray.ang.handler.MmkvManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

private val AkMonochrome = darkColorScheme(
    primary = Color(0xFFFFFFFF),
    onPrimary = Color(0xFF0A0A0A),
    primaryContainer = Color(0xFF292929),
    onPrimaryContainer = Color(0xFFFFFFFF),
    secondary = Color(0xFFB0B0B5),
    onSecondary = Color(0xFF0A0A0A),
    secondaryContainer = Color(0xFF242426),
    onSecondaryContainer = Color(0xFFE8E8EA),
    tertiary = Color(0xFF8E8E93),
    onTertiary = Color(0xFF0A0A0A),
    error = Color(0xFFB8B8BC),
    onError = Color(0xFF0A0A0A),
    background = Color(0xFF0A0A0A),
    onBackground = Color(0xFFF5F5F7),
    surface = Color(0xFF141414),
    onSurface = Color(0xFFF5F5F7),
    surfaceVariant = Color(0xFF1C1C1E),
    onSurfaceVariant = Color(0xFFB0B0B5),
    outline = Color(0xFF38383A),
    outlineVariant = Color(0xFF262629),
    inverseSurface = Color(0xFFE5E5E7),
    inverseOnSurface = Color(0xFF111111),
    inversePrimary = Color(0xFF333333),
    scrim = Color(0xCC000000),
    surfaceTint = Color(0x00000000),
    surfaceContainerLowest = Color(0xFF090909),
    surfaceContainerLow = Color(0xFF111111),
    surfaceContainer = Color(0xFF161616),
    surfaceContainerHigh = Color(0xFF1C1C1E),
    surfaceContainerHighest = Color(0xFF242426)
)

val colorPing = Color(0xFFB0B0B5)
val colorPingRed = Color(0xFF8E8E93)
val colorConfigType = Color(0xFFB0B0B5)
val colorFabActive = Color(0xFFFFFFFF)
val colorFabInactiveLight = Color(0xFF77777C)
val colorFabInactiveDark = Color(0xFF77777C)
val dividerColorLight = Color(0xFF2A2A2E)
val dividerColorDark = Color(0xFF222225)

object ThemeManager {
    private val _themeMode = MutableStateFlow("2")
    val themeMode: StateFlow<String> = _themeMode.asStateFlow()
    private val _dynamicColorEnabled = MutableStateFlow(false)
    val dynamicColorEnabled: StateFlow<Boolean> = _dynamicColorEnabled.asStateFlow()

    fun setThemeMode(mode: String) {
        MmkvManager.encodeSettings(AppConfig.PREF_UI_MODE_NIGHT, "2")
        _themeMode.value = "2"
    }

    fun setDynamicColorEnabled(enabled: Boolean) {
        MmkvManager.encodeSettings(AppConfig.PREF_DYNAMIC_COLOR, false)
        _dynamicColorEnabled.value = false
    }

    fun refresh() {
        _themeMode.value = "2"
        _dynamicColorEnabled.value = false
    }
}

@Composable
fun resolveDarkTheme(): Boolean = true

val LocalDarkTheme = compositionLocalOf { true }

@Composable
fun AppTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val activity = view.context as? Activity ?: return@SideEffect
            val window = activity.window
            window.statusBarColor = android.graphics.Color.rgb(10, 10, 10)
            window.navigationBarColor = android.graphics.Color.rgb(10, 10, 10)
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = false
                isAppearanceLightNavigationBars = false
            }
        }
    }

    CompositionLocalProvider(
        LocalDarkTheme provides true,
        LocalAppNotification provides AppNotificationManager
    ) {
        MaterialTheme(colorScheme = AkMonochrome) {
            Box(modifier = Modifier.fillMaxSize()) {
                AppNotificationBridge()
                content()
            }
        }
    }
}
