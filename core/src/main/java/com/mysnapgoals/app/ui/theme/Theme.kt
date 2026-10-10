package com.mysnapgoals.app.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.mysnapgoals.app.settings.AppTheme

private val DarkColorScheme = darkColorScheme(
    background = ChineseBlack,
    surface = BlueAbyssal,
    onSurface = Beige,
    onBackground = Beige,

    primary = MistBlue,
    onPrimary = ChineseBlack,
    primaryContainer = DarkJungle,
    onPrimaryContainer = Beige,

    secondary = SageMist,
    onSecondary = ChineseBlack,
    secondaryContainer = DarkJungle,
    onSecondaryContainer = Beige,

    tertiary = BlueAbyssal,
    onTertiary = Beige,
    tertiaryContainer = Charcoal,
    onTertiaryContainer = Beige,

    surfaceVariant = BlueAbyssal,
    onSurfaceVariant = Beige,

    outline = Beige.copy(alpha = 0.8f),
    outlineVariant = Beige.copy(alpha = 0.55f),
    error = PinkDust,

    surfaceContainerLowest = ChineseBlack,
    surfaceContainerLow = DarkJungle,
    surfaceContainer = BlueAbyssal,
    surfaceContainerHigh = BlueAbyssal,
    surfaceContainerHighest = BlueFantastic
)

private val LightColorScheme = lightColorScheme(
    background = NearWhite,
    surface = NearWhite,
    onSurface = Graphite,
    onBackground = Graphite,

    primary = TaupeDeep,
    onPrimary = NearWhite,
    primaryContainer = Sand,
    onPrimaryContainer = Graphite,

    secondary = SageDeep,
    onSecondary = NearWhite,
    secondaryContainer = Sand,
    onSecondaryContainer = Graphite,

    tertiary = Rose,
    onTertiary = GraphiteDeep,
    tertiaryContainer = NearWhite,
    onTertiaryContainer = Graphite,

    surfaceVariant = Sand,
    onSurfaceVariant = Graphite,

    outline = Graphite,
    outlineVariant = Graphite.copy(alpha = 0.45f),
    error = PinkPlum,

    surfaceContainerLowest = Color.White,
    surfaceContainerLow = NearWhite,
    surfaceContainer = WarmIvory,
    surfaceContainerHigh = WarmIvory,
    surfaceContainerHighest = Sand
)

private val PinkLightColorScheme = lightColorScheme(
    background = PinkCream,
    surface = PinkCream,
    onSurface = PinkPlum,
    onBackground = PinkPlum,

    primary = PinkBerry,
    onPrimary = PinkCream,
    primaryContainer = PinkDust,
    onPrimaryContainer = PinkPlum,

    secondary = PinkWine,
    onSecondary = PinkCream,
    secondaryContainer = PinkBlush,
    onSecondaryContainer = PinkPlum,

    tertiary = PinkBlush,
    onTertiary = PinkPlum,
    tertiaryContainer = PinkCream,
    onTertiaryContainer = PinkPlum,

    surfaceVariant = PinkBlush,
    onSurfaceVariant = PinkPlum,

    outline = PinkPlum,
    outlineVariant = PinkPlum.copy(alpha = 0.45f),
    error = PinkPlum,

    surfaceContainerLowest = Color.White,
    surfaceContainerLow = PinkCream,
    surfaceContainer = PinkBlush,
    surfaceContainerHigh = PinkBlush,
    surfaceContainerHighest = PinkDust
)

private val PinkDarkColorScheme = darkColorScheme(
    background = PinkNight,
    surface = PinkPlum,
    onSurface = PinkCream,
    onBackground = PinkCream,

    primary = PinkDust,
    onPrimary = PinkNight,
    primaryContainer = PinkPlum,
    onPrimaryContainer = PinkCream,

    secondary = PinkDust,
    onSecondary = PinkPlum,
    secondaryContainer = PinkPlum,
    onSecondaryContainer = PinkCream,

    tertiary = PinkBlush,
    onTertiary = PinkPlum,
    tertiaryContainer = PinkPlum,
    onTertiaryContainer = PinkCream,

    surfaceVariant = PinkPlum,
    onSurfaceVariant = PinkCream,

    outline = PinkCream.copy(alpha = 0.8f),
    outlineVariant = PinkCream.copy(alpha = 0.55f),
    error = PinkPetal,

    surfaceContainerLowest = PinkNight,
    surfaceContainerLow = PinkNight,
    surfaceContainer = PinkPlum,
    surfaceContainerHigh = PinkPlum,
    surfaceContainerHighest = PinkPlum
)

private val CoffeeLightColorScheme = lightColorScheme(
    background = CoffeeCream,
    surface = CoffeeCream,
    onSurface = CoffeeMocha,
    onBackground = CoffeeMocha,

    primary = CoffeeRoast,
    onPrimary = CoffeeCream,
    primaryContainer = CoffeeLatte,
    onPrimaryContainer = CoffeeMocha,

    secondary = CoffeeSage,
    onSecondary = CoffeeCream,
    secondaryContainer = CoffeeMilk,
    onSecondaryContainer = CoffeeMocha,

    tertiary = CoffeeMilk,
    onTertiary = CoffeeMocha,
    tertiaryContainer = CoffeeCream,
    onTertiaryContainer = CoffeeMocha,

    surfaceVariant = CoffeeMilk,
    onSurfaceVariant = CoffeeMocha,

    outline = CoffeeMocha,
    outlineVariant = CoffeeMocha.copy(alpha = 0.45f),
    error = PinkPlum,

    surfaceContainerLowest = Color.White,
    surfaceContainerLow = CoffeeCream,
    surfaceContainer = CoffeeMilk,
    surfaceContainerHigh = CoffeeMilk,
    surfaceContainerHighest = CoffeeLatte
)

private val CoffeeDarkColorScheme = darkColorScheme(
    background = CoffeeEspresso,
    surface = CoffeeEspresso,
    onSurface = CoffeeCream,
    onBackground = CoffeeCream,

    primary = CoffeeLatte,
    onPrimary = CoffeeEspresso,
    primaryContainer = CoffeeEspresso,
    onPrimaryContainer = CoffeeCream,

    secondary = CoffeeCaramel,
    onSecondary = CoffeeEspresso,
    secondaryContainer = CoffeeEspresso,
    onSecondaryContainer = CoffeeCream,

    tertiary = CoffeeLatte,
    onTertiary = CoffeeMocha,
    tertiaryContainer = CoffeeEspresso,
    onTertiaryContainer = CoffeeCream,

    surfaceVariant = CoffeeEspresso,
    onSurfaceVariant = CoffeeCream,

    outline = CoffeeCream.copy(alpha = 0.7f),
    outlineVariant = CoffeeCream.copy(alpha = 0.45f),
    error = PinkDust,

    surfaceContainerLowest = CoffeeEspresso,
    surfaceContainerLow = CoffeeEspresso,
    surfaceContainer = CoffeeEspresso,
    surfaceContainerHigh = CoffeeMocha,
    surfaceContainerHighest = CoffeeMocha
)

/** Whether [themeOption] renders dark. Also drives the status/navigation bar icon color. */
@Composable
fun isAppInDarkTheme(themeOption: AppTheme): Boolean = when (themeOption) {
    AppTheme.DARK -> true
    AppTheme.LIGHT -> false
    AppTheme.PINK -> isSystemInDarkTheme()
    AppTheme.COFFEE -> isSystemInDarkTheme()
}

@Composable
fun SnapGoalsTheme(
    dynamicColor: Boolean = false,
    themeOption: AppTheme = AppTheme.LIGHT,
    content: @Composable () -> Unit
) {
    val darkTheme = isAppInDarkTheme(themeOption)

    val colorScheme = when {
        themeOption == AppTheme.PINK -> if (darkTheme) PinkDarkColorScheme else PinkLightColorScheme
        themeOption == AppTheme.COFFEE -> if (darkTheme) CoffeeDarkColorScheme else CoffeeLightColorScheme
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

