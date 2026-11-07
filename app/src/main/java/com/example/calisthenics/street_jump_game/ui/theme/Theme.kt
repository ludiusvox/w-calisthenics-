package com.example.calisthenics.street_jump_game.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Amber500,
    secondary = Emerald500,
    tertiary = Amber400,
    background = Stone950,
    surface = Stone900,
    surfaceVariant = Stone800,
    onPrimary = Stone950,
    onSecondary = Stone950,
    onTertiary = Stone950,
    onBackground = Stone100,
    onSurface = Stone100,
    onSurfaceVariant = Stone400,
    secondaryContainer = Stone800,
    onSecondaryContainer = Stone100
)

private val LightColorScheme = lightColorScheme(
    primary = Amber500,
    secondary = Emerald500,
    tertiary = Amber400,
    background = Stone50,
    surface = Stone100,
    surfaceVariant = Stone200,
    onPrimary = Stone950,
    onSecondary = Stone950,
    onTertiary = Stone950,
    onBackground = Stone900,
    onSurface = Stone900,
    onSurfaceVariant = Stone700,
    secondaryContainer = Stone200,
    onSecondaryContainer = Stone900
)

@Composable
fun StreetjumpgameTheme(
    darkTheme: Boolean = true,
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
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
