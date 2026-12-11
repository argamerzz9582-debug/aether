package com.aether.app.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Google-blue–seeded Material 3 palettes.
 *
 * These are the fallback schemes used when wallpaper dynamic color is unavailable or
 * disabled (pre-Android 12 devices, or dynamicColor off). The seed is the Google Blue
 * (#0B57D0) used across Google's Material 3 apps.
 *
 * The tertiary ramp is deliberately a neutral slate instead of the default purple,
 * the UI does not use tertiary for branding, and a purple accent leaking through
 * chips/badges is exactly what made the old design feel noisy.
 */

internal val LightColors = lightColorScheme(
    primary = Color(0xFF0B57D0),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD4E3FF),
    onPrimaryContainer = Color(0xFF001A41),
    secondary = Color(0xFF555F71),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFD9E2F9),
    onSecondaryContainer = Color(0xFF121C2B),
    tertiary = Color(0xFF4A5560),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFD9DFE6),
    onTertiaryContainer = Color(0xFF141B22),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    background = Color(0xFFF9F9FF),
    onBackground = Color(0xFF1A1B20),
    surface = Color(0xFFFAFAFC),
    onSurface = Color(0xFF191C20),
    surfaceVariant = Color(0xFFE0E2EC),
    onSurfaceVariant = Color(0xFF44474E),
    outline = Color(0xFF75777F),
    outlineVariant = Color(0xFFC4C6D0),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF3F4FA),
    surfaceContainer = Color(0xFFEDEEF4),
    surfaceContainerHigh = Color(0xFFE7E9EF),
    surfaceContainerHighest = Color(0xFFE2E2E9),
    inverseSurface = Color(0xFF2E3036),
    inverseOnSurface = Color(0xFFF1F0F7),
    inversePrimary = Color(0xFFA8C7FA),
    scrim = Color(0xFF000000),
)

internal val DarkColors = darkColorScheme(
    primary = Color(0xFFA8C7FA),
    onPrimary = Color(0xFF062168),
    primaryContainer = Color(0xFF0B57D0),
    onPrimaryContainer = Color(0xFFD1E4FF),
    secondary = Color(0xFFBCC7DC),
    onSecondary = Color(0xFF263141),
    secondaryContainer = Color(0xFF3C4758),
    onSecondaryContainer = Color(0xFFD8E3F9),
    tertiary = Color(0xFFB9C2CD),
    onTertiary = Color(0xFF232B33),
    tertiaryContainer = Color(0xFF39424C),
    onTertiaryContainer = Color(0xFFD8DEE6),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF111318),
    onBackground = Color(0xFFE2E2E9),
    surface = Color(0xFF111318),
    onSurface = Color(0xFFE2E2E9),
    surfaceVariant = Color(0xFF44474E),
    onSurfaceVariant = Color(0xFFC4C6D0),
    outline = Color(0xFF8E9099),
    outlineVariant = Color(0xFF44474E),
    surfaceContainerLowest = Color(0xFF0C0E13),
    surfaceContainerLow = Color(0xFF191C21),
    surfaceContainer = Color(0xFF1D2025),
    surfaceContainerHigh = Color(0xFF272A30),
    surfaceContainerHighest = Color(0xFF32353B),
    inverseSurface = Color(0xFFE2E2E9),
    inverseOnSurface = Color(0xFF2E3036),
    inversePrimary = Color(0xFF0B57D0),
    scrim = Color(0xFF000000),
)

/**
 * The Blorple palette: a violet primary, an electric-blue secondary and a
 * cyan tertiary over the existing near-black charcoal surface ramp. It keeps
 * the same tonal structure as the other generated palettes so the glass
 * renderer can derive tints without special cases.
 */
internal val BlorpleDarkColors = darkColorScheme(
    primary = Color(0xFFC7B8FF),
    onPrimary = Color(0xFF2E1470),
    primaryContainer = Color(0xFF5E35B1),
    onPrimaryContainer = Color(0xFFEADDFF),
    secondary = Color(0xFF9ECAFF),
    onSecondary = Color(0xFF00305D),
    secondaryContainer = Color(0xFF0A4A72),
    onSecondaryContainer = Color(0xFFD1E9FF),
    tertiary = Color(0xFF80D8FF),
    onTertiary = Color(0xFF00344C),
    tertiaryContainer = Color(0xFF004D66),
    onTertiaryContainer = Color(0xFFC8F1FF),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF12101A),
    onBackground = Color(0xFFE7E2F5),
    surface = Color(0xFF12101A),
    onSurface = Color(0xFFE7E2F5),
    surfaceVariant = Color(0xFF494457),
    onSurfaceVariant = Color(0xFFCDC7E6),
    outline = Color(0xFF9993A8),
    outlineVariant = Color(0xFF494457),
    surfaceContainerLowest = Color(0xFF0C0A12),
    surfaceContainerLow = Color(0xFF1B1824),
    surfaceContainer = Color(0xFF1F1C29),
    surfaceContainerHigh = Color(0xFF2A2637),
    surfaceContainerHighest = Color(0xFF353044),
    inverseSurface = Color(0xFFE7E2F5),
    inverseOnSurface = Color(0xFF12101A),
    inversePrimary = Color(0xFF5E35B1),
    scrim = Color(0xFF000000),
)

internal val BlorpleLightColors = lightColorScheme(
    primary = Color(0xFF5E35B1),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFEADDFF),
    onPrimaryContainer = Color(0xFF220B51),
    secondary = Color(0xFF0A4A72),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFD1E9FF),
    onSecondaryContainer = Color(0xFF00305D),
    tertiary = Color(0xFF004D66),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFC8F1FF),
    onTertiaryContainer = Color(0xFF00344C),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    background = Color(0xFFF7F5FF),
    onBackground = Color(0xFF1A1722),
    surface = Color(0xFFF7F5FF),
    onSurface = Color(0xFF1A1722),
    surfaceVariant = Color(0xFFE2DFF3),
    onSurfaceVariant = Color(0xFF494457),
    outline = Color(0xFF7A7589),
    outlineVariant = Color(0xFFC9C4D8),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF2F0FA),
    surfaceContainer = Color(0xFFECE9F5),
    surfaceContainerHigh = Color(0xFFE6E2F0),
    surfaceContainerHighest = Color(0xFFE0DCF0),
    inverseSurface = Color(0xFF312E3C),
    inverseOnSurface = Color(0xFFF2EFFF),
    inversePrimary = Color(0xFFEADDFF),
    scrim = Color(0xFF000000),
)

/**
 * AMOLED surfaces: the dark scheme with every background role at (or near)
 * true black, where OLED pixels are fully off. Accent and content roles come
 * from the base scheme untouched, so this works over both the static palette
 * and a wallpaper-derived dynamic one.
 */
internal fun ColorScheme.amoledSurfaces(): ColorScheme = copy(
    background = Color.Black,
    surface = Color.Black,
    surfaceVariant = Color(0xFF1B1B1F),
    surfaceContainerLowest = Color.Black,
    surfaceContainerLow = Color(0xFF0A0A0C),
    surfaceContainer = Color(0xFF101014),
    surfaceContainerHigh = Color(0xFF16161A),
    surfaceContainerHighest = Color(0xFF1D1D22),
    outlineVariant = Color(0xFF2C2C31),
)

/**
 * The only hardcoded hues in the app: status colors.
 *
 * M3 has no success/warning roles, and status must read the same regardless of the
 * (dynamic, wallpaper-derived) accent, a green "done" and a red "failed" are
 * universal. Everything else in the UI uses theme roles only.
 */
class StatusColors(val success: Color, val warning: Color)

internal val StatusLight = StatusColors(
    success = Color(0xFF157A3E),
    warning = Color(0xFF9A6A00),
)

internal val StatusDark = StatusColors(
    success = Color(0xFF83D69F),
    warning = Color(0xFFF0C97A),
)

val LocalStatusColors = staticCompositionLocalOf { StatusLight }
