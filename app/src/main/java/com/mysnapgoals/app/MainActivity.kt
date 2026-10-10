package com.mysnapgoals.app

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.mysnapgoals.app.ui.home.HomeScreen
import com.mysnapgoals.app.ui.theme.SnapGoalsTheme
import com.mysnapgoals.app.ui.theme.isAppInDarkTheme
import com.mysnapgoals.app.settings.PomodoroSettings
import com.mysnapgoals.app.settings.SettingsRepository
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current
            val settingsRepository = remember { SettingsRepository(context) }
            val settings by settingsRepository.settingsFlow.collectAsState(initial = PomodoroSettings())

            // The app theme can differ from the system theme, so system bar icons must follow
            // the app theme or they become invisible (dark icons on a dark background).
            val darkTheme = isAppInDarkTheme(settings.appTheme)
            DisposableEffect(darkTheme) {
                val style = if (darkTheme) {
                    SystemBarStyle.dark(Color.TRANSPARENT)
                } else {
                    SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
                }
                enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
                onDispose {}
            }

            SnapGoalsTheme(themeOption = settings.appTheme) {
                HomeScreen()
            }
        }
    }
}
