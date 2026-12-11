package com.aether.app.ui.theme

import android.provider.Settings
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.contentColorFor
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Aether's design foundation.
 *
 * The repository already had a glass renderer (the kyant backdrop library plus
 * [AetherGlass]) and an expressive settings vocabulary. This file adds the
 * missing shared layer around them: one set of spacing, radius, elevation,
 * palette and motion tokens, and a small catalog of native glass primitives
 * that every screen can compose from. Nothing here adds a rendering engine of
 * its own; the primitives all delegate to the existing backdrop renderer and
 * fall back to ordinary Material surfaces when glass is unavailable.
 */

/** Spacing scale. Prefer these over arbitrary dp values in screen code. */
object AetherSpacing {
    val xxs = 2.dp
    val xs = 4.dp
    val sm = 8.dp
    val md = 12.dp
    val lg = 16.dp
    val xl = 20.dp
    val xxl = 24.dp
    val xxxl = 32.dp
    val huge = 48.dp
}

/** Radius scale used by the glass primitives and premium surfaces. */
object AetherRadius {
    val xs = 6.dp
    val sm = 10.dp
    val md = 14.dp
    val lg = 20.dp
    val xl = 28.dp
    val xxl = 36.dp
    val pill = 999.dp
}

/** Elevation tokens. Glass shadows are intentionally quieter than Material's. */
object AetherElevation {
    val xs = 1.dp
    val sm = 4.dp
    val md = 10.dp
    val lg = 20.dp
    val xl = 32.dp
}

/** Blorple-adjacent accents. These are decorative; semantic actions still use Material roles. */
object AetherPalette {
    val blorpleViolet = Color(0xFF7C4DFF)
    val blorpleIndigo = Color(0xFF4F46E5)
    val electricBlue = Color(0xFF42A5F5)
    val cyan = Color(0xFF26C6DA)
    val lavenderHighlight = Color(0xFFE9E7FF)
    val glassWhite = Color(0xFFFFFFFF)
    val glassBlack = Color(0xFF000000)

    /** A restrained violet -> blue -> cyan sweep for empty states and hero accents. */
    val ambient = Brush.linearGradient(
        0f to blorpleViolet.copy(alpha = 0.9f),
        0.55f to electricBlue.copy(alpha = 0.9f),
        1f to cyan.copy(alpha = 0.8f),
    )
}

/**
 * Motion vocabulary. The app deliberately keeps a single motion language:
 * short springs for geometry, eased tweens for opacity and color, and no
 * perpetual motion except the few ambient indicators that represent live work.
 */
object AetherMotion {
    /** Press feedback: fast, almost imperceptible. */
    val microSpatial: FiniteAnimationSpec<Float> = spring(dampingRatio = 0.92f, stiffness = 1400f)
    /** Small controls and chips. */
    val controlSpatial: FiniteAnimationSpec<Float> = spring(dampingRatio = 0.86f, stiffness = 900f)
    /** Cards, sheets and panels. */
    val surfaceSpatial: FiniteAnimationSpec<Float> = spring(dampingRatio = 0.9f, stiffness = 380f)
    /** Large surfaces that travel most of the screen. */
    val navigationSpatial: FiniteAnimationSpec<Float> = spring(dampingRatio = 0.92f, stiffness = 280f)
    /** Opacity, tint and soft highlight transitions. */
    val microEffects: FiniteAnimationSpec<Float> = tween(durationMillis = 160, easing = FastOutSlowInEasing)
    val effects: FiniteAnimationSpec<Float> = tween(durationMillis = 240, easing = FastOutSlowInEasing)
    val enterEffects: FiniteAnimationSpec<Float> = tween(durationMillis = 320, easing = FastOutSlowInEasing)
    val ambientEffects: FiniteAnimationSpec<Float> = tween(durationMillis = 2600, easing = FastOutSlowInEasing)

    /** A zero-duration spec for users who disable system animations. */
    fun <T> instant(): FiniteAnimationSpec<T> = tween(durationMillis = 0)

    /** Spring used when a surface should settle with a little life. */
    fun <T> soft(): FiniteAnimationSpec<T> = spring(dampingRatio = 0.72f, stiffness = 240f)
}

/** Resolved motion preferences for the current composition. */
@Immutable
data class AetherMotionPreferences(
    val reduceMotion: Boolean = false,
    val instant: Boolean = false,
) {
    /** Returns [spec], or a zero-duration replacement when motion is reduced. */
    fun <T> animate(spec: FiniteAnimationSpec<T>): FiniteAnimationSpec<T> =
        if (reduceMotion || instant) AetherMotion.instant() else spec
}

/**
 * Reads the system "Remove animations" scale (0f) once per composition. The
 * value is stable for the lifetime of the process in practice, so remembering
 * it per context is both cheap and sufficient.
 */
@Composable
internal fun rememberAetherMotionPreferences(): AetherMotionPreferences {
    val context = androidx.compose.ui.platform.LocalContext.current
    val reduceMotion = remember(context) { aetherAnimationsOff(context) }
    return remember(reduceMotion) { AetherMotionPreferences(reduceMotion = reduceMotion) }
}

/** Non-composable counterpart for helpers that run outside composition. */
internal fun aetherAnimationsOff(context: android.content.Context): Boolean = runCatching {
    Settings.Global.getFloat(context.contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, 1f) == 0f
}.getOrDefault(false)

internal val LocalAetherMotionPreferences = androidx.compose.runtime.staticCompositionLocalOf { AetherMotionPreferences() }

/**
 * A configurable glass surface description.
 *
 * `tint` and `clear` are additive to the app-wide glass style: a caller can
 * ask for a clear pane or a tinted pane without changing the global mode. The
 * renderer still owns the actual blur/lens implementation.
 */
@Immutable
data class AetherGlassSpec(
    /** An explicit tint. `Color.Unspecified` (alpha 0) means "use the theme surface". */
    val tint: Color = Color.Unspecified,
    /** Per-surface transparency override. Null follows the app setting. */
    val transparency: Float? = null,
    /** Per-surface blur override. Null follows the renderer default. */
    val blurRadius: Dp? = null,
    /** Clear glass: less blur, a lighter fill and a crisper edge. */
    val clear: Boolean = false,
    /** Marks a surface as interactive; press feedback is added by the caller. */
    val interactive: Boolean = false,
    /** Grouped glass: adjacent children share one silhouette and backdrop. */
    val grouped: Boolean = false,
    /** Multiplier for the specular edge highlight. */
    val highlight: Float = 1f,
    /** Adds a soft ambient shadow behind the pane. */
    val shadow: Boolean = false,
    /** Fallback fill used when glass is unavailable. */
    val fallbackColor: Color = Color.Unspecified,
    /** Optional border drawn by the surrounding Surface. */
    val borderColor: Color? = null,
    val borderWidth: Dp = 1.dp,
) {
    /** The transparency value after validation, in 0..1. */
    val level: Float
        get() = (transparency ?: 0.5f).let { value -> if (value.isFinite()) value.coerceIn(0f, 1f) else 0.5f }

    companion object {
        val Regular = AetherGlassSpec()
        val Clear = AetherGlassSpec(clear = true, transparency = 0.72f)
        val Tinted = AetherGlassSpec(transparency = 0.55f)
        val Interactive = AetherGlassSpec(interactive = true)
    }
}

/**
 * The shared glass surface. With glass active the backdrop is sampled through
 * the existing renderer; otherwise the composable falls back to a regular
 * Material surface using [AetherGlassSpec.fallbackColor] (or the theme's
 * surface container).
 */
@Composable
internal fun GlassSurface(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(AetherRadius.md),
    spec: AetherGlassSpec = AetherGlassSpec(),
    contentColor: Color = MaterialTheme.colorScheme.onSurface,
    border: BorderStroke? = null,
    content: @Composable () -> Unit,
) {
    val active = LocalAetherGlass.current.mode != AetherGlassMode.OFF &&
        LocalAetherGlassBackdrop.current != null
    val fallback = spec.fallbackColor.takeIf { it.alpha > 0f }
        ?: MaterialTheme.colorScheme.surfaceContainer
    Surface(
        modifier = if (active) modifier.aetherGlassSpec(spec, shape) else modifier,
        shape = shape,
        color = if (active) Color.Transparent else fallback,
        contentColor = contentColor,
        border = border,
        tonalElevation = 0.dp,
        shadowElevation = if (active) 0.dp else AetherElevation.xs,
        content = content,
    )
}

/** Clickable variant of [GlassSurface] that keeps Material's press semantics. */
@Composable
internal fun GlassSurface(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = RoundedCornerShape(AetherRadius.md),
    spec: AetherGlassSpec = AetherGlassSpec(),
    contentColor: Color = MaterialTheme.colorScheme.onSurface,
    interactionSource: MutableInteractionSource? = null,
    border: BorderStroke? = null,
    content: @Composable () -> Unit,
) {
    val active = LocalAetherGlass.current.mode != AetherGlassMode.OFF &&
        LocalAetherGlassBackdrop.current != null
    val fallback = spec.fallbackColor.takeIf { it.alpha > 0f }
        ?: MaterialTheme.colorScheme.surfaceContainer
    Surface(
        onClick = onClick,
        enabled = enabled,
        modifier = if (active) modifier.aetherGlassSpec(spec, shape) else modifier,
        shape = shape,
        color = if (active) Color.Transparent else fallback,
        contentColor = contentColor,
        interactionSource = interactionSource,
        border = border,
        tonalElevation = 0.dp,
        shadowElevation = if (active) 0.dp else AetherElevation.xs,
        content = content,
    )
}

/** A padded card with consistent inner spacing. */
@Composable
internal fun GlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(AetherRadius.lg),
    spec: AetherGlassSpec = AetherGlassSpec(),
    contentPadding: PaddingValues = PaddingValues(AetherSpacing.lg),
    content: @Composable ColumnScope.() -> Unit,
) {
    GlassSurface(modifier, shape, spec) {
        Column(Modifier.padding(contentPadding), content = content)
    }
}

/** A glass-filled button. Falls back to a tonal Material button when glass is off. */
@Composable
internal fun GlassButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = RoundedCornerShape(AetherRadius.pill),
    spec: AetherGlassSpec = AetherGlassSpec(interactive = true),
    content: @Composable RowScope.() -> Unit,
) {
    val active = LocalAetherGlass.current.mode != AetherGlassMode.OFF &&
        LocalAetherGlassBackdrop.current != null
    val fallback = spec.fallbackColor.takeIf { it.alpha > 0f }
        ?: MaterialTheme.colorScheme.primaryContainer
    val modifier = if (active) modifier.aetherGlassChrome(fallback, shape) else modifier
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier,
        shape = shape,
        colors = if (active) {
            ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = contentColorFor(fallback))
        } else {
            ButtonDefaults.buttonColors(containerColor = fallback, contentColor = contentColorFor(fallback))
        },
        contentPadding = PaddingValues(horizontal = AetherSpacing.xl, vertical = AetherSpacing.sm),
        content = content,
    )
}

/** A circular or shaped glass icon button. */
@Composable
internal fun GlassIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = CircleShape,
    spec: AetherGlassSpec = AetherGlassSpec(interactive = true),
    content: @Composable () -> Unit,
) {
    val active = LocalAetherGlass.current.mode != AetherGlassMode.OFF &&
        LocalAetherGlassBackdrop.current != null
    val fallback = spec.fallbackColor.takeIf { it.alpha > 0f }
        ?: MaterialTheme.colorScheme.surfaceContainerHigh
    val modifier = if (active) modifier.aetherGlassChrome(fallback, shape) else modifier
    IconButton(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier,
        colors = if (active) {
            IconButtonDefaults.iconButtonColors(containerColor = Color.Transparent, contentColor = contentColorFor(fallback))
        } else {
            IconButtonDefaults.iconButtonColors(containerColor = fallback, contentColor = contentColorFor(fallback))
        },
        content = content,
    )
}

/** A floating glass navigation bar. */
@Composable
internal fun GlassNavigationBar(
    modifier: Modifier = Modifier,
    spec: AetherGlassSpec = AetherGlassSpec(clear = true),
    content: @Composable RowScope.() -> Unit,
) {
    val active = LocalAetherGlass.current.mode != AetherGlassMode.OFF &&
        LocalAetherGlassBackdrop.current != null
    NavigationBar(
        modifier = if (active) modifier.aetherGlassOverlay(RoundedCornerShape(AetherRadius.xl)) else modifier,
        containerColor = if (active) Color.Transparent else MaterialTheme.colorScheme.surfaceContainer,
        contentColor = MaterialTheme.colorScheme.onSurface,
        content = content,
    )
}

/** A floating glass navigation rail for wide windows. */
@Composable
internal fun GlassNavigationRail(
    modifier: Modifier = Modifier,
    spec: AetherGlassSpec = AetherGlassSpec(clear = true),
    header: (@Composable ColumnScope.() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val active = LocalAetherGlass.current.mode != AetherGlassMode.OFF &&
        LocalAetherGlassBackdrop.current != null
    NavigationRail(
        modifier = if (active) modifier.aetherGlassOverlay(RoundedCornerShape(AetherRadius.xl)) else modifier,
        containerColor = if (active) Color.Transparent else MaterialTheme.colorScheme.surfaceContainer,
        contentColor = MaterialTheme.colorScheme.onSurface,
        header = header,
        content = content,
    )
}

/** A compact glass top bar built from the shared tokens. */
@Composable
internal fun GlassTopBar(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    onBack: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
) {
    val active = LocalAetherGlass.current.mode != AetherGlassMode.OFF &&
        LocalAetherGlassBackdrop.current != null
    val fallback = MaterialTheme.colorScheme.surfaceContainerLow
    val shape = RoundedCornerShape(AetherRadius.xl)
    Surface(
        modifier = if (active) modifier.aetherGlassChrome(fallback, shape) else modifier,
        shape = shape,
        color = if (active) Color.Transparent else fallback,
        contentColor = MaterialTheme.colorScheme.onSurface,
    ) {
        Row(
            Modifier.padding(horizontal = AetherSpacing.sm, vertical = AetherSpacing.xs),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (onBack != null) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
            }
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleLarge, maxLines = 1)
                if (subtitle != null) {
                    Text(subtitle, style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                }
            }
            actions()
        }
    }
}

/** A toolbar strip that reads as a single glass surface. */
@Composable
internal fun GlassToolbar(
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit,
) {
    val active = LocalAetherGlass.current.mode != AetherGlassMode.OFF &&
        LocalAetherGlassBackdrop.current != null
    val fallback = MaterialTheme.colorScheme.surfaceContainerLow
    val shape = RoundedCornerShape(AetherRadius.lg)
    Surface(
        modifier = if (active) modifier.aetherGlassChrome(fallback, shape) else modifier,
        shape = shape,
        color = if (active) Color.Transparent else fallback,
        contentColor = MaterialTheme.colorScheme.onSurface,
    ) {
        Row(content = content)
    }
}

/** A modal bottom sheet using the app's glass sheet treatment. */
@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
internal fun GlassBottomSheet(
    onDismissRequest: () -> Unit,
    sheetState: androidx.compose.material3.SheetState,
    modifier: Modifier = Modifier,
    shape: Shape = androidx.compose.material3.BottomSheetDefaults.ExpandedShape,
    content: @Composable ColumnScope.() -> Unit,
) {
    AetherGlassModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        modifier = modifier,
        shape = shape,
        content = content,
    )
}

/** A dialog with the same readable glass material as sheets and menus. */
@Composable
internal fun GlassDialog(
    onDismissRequest: () -> Unit,
    title: @Composable () -> Unit,
    text: (@Composable () -> Unit)? = null,
    confirmButton: @Composable () -> Unit,
    dismissButton: (@Composable () -> Unit)? = null,
) {
    val active = LocalAetherGlass.current.mode != AetherGlassMode.OFF
    val shape = RoundedCornerShape(AetherRadius.xl)
    androidx.compose.material3.AlertDialog(
        onDismissRequest = onDismissRequest,
        confirmButton = confirmButton,
        dismissButton = dismissButton,
        title = title,
        text = text,
        shape = shape,
        modifier = if (active) Modifier.aetherGlassOverlay(shape) else Modifier,
        containerColor = if (active) Color.Transparent else MaterialTheme.colorScheme.surfaceContainerHigh,
        titleContentColor = MaterialTheme.colorScheme.onSurface,
        textContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

/** A search field that keeps the platform's text semantics inside a glass pill. */
@Composable
internal fun GlassSearchField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    contentDescription: String? = null,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
) {
    val active = LocalAetherGlass.current.mode != AetherGlassMode.OFF &&
        LocalAetherGlassBackdrop.current != null
    val fallback = MaterialTheme.colorScheme.surfaceContainerHigh
    val shape = RoundedCornerShape(AetherRadius.pill)
    val surfaceModifier = if (active) {
        Modifier.aetherGlassChrome(fallback, shape)
    } else {
        Modifier.background(fallback, shape)
    }
    Box(
        modifier = modifier
            .then(surfaceModifier)
            .padding(horizontal = AetherSpacing.md, vertical = AetherSpacing.sm)
            .semantics { contentDescription?.let { this.contentDescription = it } },
        contentAlignment = Alignment.CenterStart,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            leadingIcon?.invoke()
            Box(Modifier.weight(1f)) {
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurface),
                    cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                    keyboardOptions = KeyboardOptions(),
                    modifier = Modifier.fillMaxWidth(),
                    decorationBox = { innerTextField ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            if (value.isEmpty() && placeholder.isNotEmpty()) {
                                Text(placeholder, style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                                Spacer(Modifier.width(AetherSpacing.xs))
                            }
                            innerTextField()
                        }
                    },
                )
            }
            trailingIcon?.invoke()
        }
    }
}

/** A labeled single-line glass text field. */
@Composable
internal fun GlassTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "",
    singleLine: Boolean = true,
) {
    GlassSearchField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        placeholder = label,
        contentDescription = label.takeIf { it.isNotBlank() },
        leadingIcon = null,
        trailingIcon = null,
    )
}

/** A compact pill chip. Selected chips use a stronger tint but keep the same hit area. */
@Composable
internal fun GlassChip(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    label: @Composable () -> Unit,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
) {
    val active = LocalAetherGlass.current.mode != AetherGlassMode.OFF &&
        LocalAetherGlassBackdrop.current != null
    val fallback = if (selected) MaterialTheme.colorScheme.primaryContainer
        else MaterialTheme.colorScheme.surfaceContainerHigh
    val shape = RoundedCornerShape(AetherRadius.pill)
    val surfaceModifier = if (active) {
        Modifier.aetherGlassChrome(fallback, shape)
    } else {
        Modifier.background(fallback, shape)
    }
    Box(
        modifier = modifier
            .then(surfaceModifier)
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
            .heightIn(min = 40.dp)
            .padding(horizontal = AetherSpacing.md),
        contentAlignment = Alignment.Center,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(AetherSpacing.xs)) {
            leadingIcon?.invoke()
            label()
            trailingIcon?.invoke()
        }
    }
}

/** A glass floating action button. */
@Composable
internal fun GlassFloatingActionButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = CircleShape,
    spec: AetherGlassSpec = AetherGlassSpec(interactive = true),
    content: @Composable () -> Unit,
) {
    val active = LocalAetherGlass.current.mode != AetherGlassMode.OFF &&
        LocalAetherGlassBackdrop.current != null
    val fallback = spec.fallbackColor.takeIf { it.alpha > 0f }
        ?: MaterialTheme.colorScheme.primaryContainer
    FloatingActionButton(
        onClick = onClick,
        modifier = if (active) modifier.aetherGlassChrome(fallback, shape) else modifier,
        shape = shape,
        containerColor = if (active) Color.Transparent else fallback,
        contentColor = contentColorFor(fallback),
        content = content,
    )
}

/**
 * A single grouped glass silhouette. Children share one backdrop and one
 * clip, which is how adjacent cards read as one continuous sheet instead of
 * several floating panes.
 */
@Composable
internal fun GlassGroup(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(AetherRadius.xl),
    spec: AetherGlassSpec = AetherGlassSpec(grouped = true),
    content: @Composable () -> Unit,
) {
    GlassSurface(modifier, shape, spec, content = content)
}

/** A transparent scaffold for screens that draw their own glass chrome. */
@Composable
internal fun GlassScaffold(
    topBar: @Composable () -> Unit,
    content: @Composable (androidx.compose.foundation.layout.PaddingValues) -> Unit,
) {
    Scaffold(containerColor = Color.Transparent, topBar = topBar, content = content)
}

/** Press highlight that paints over the existing glass without changing its layout. */
@Composable
internal fun Modifier.aetherGlassInteractive(interactionSource: MutableInteractionSource): Modifier {
    val pressed by interactionSource.collectIsPressedAsState()
    if (!pressed) return this
    return drawWithCache {
        val radius = size.minDimension * 0.55f
        val brush = Brush.radialGradient(
            0f to Color.White.copy(alpha = 0.18f),
            0.45f to Color.White.copy(alpha = 0.05f),
            1f to Color.Transparent,
            center = Offset(size.width / 2f, size.height / 2f),
            radius = radius,
        )
        onDrawBehind { drawRect(brush) }
    }
}

/** A small decorative glass badge used by empty states and settings heroes. */
@Composable
internal fun GlassBadge(
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    shape: Shape = CircleShape,
    spec: AetherGlassSpec = AetherGlassSpec(clear = true),
    content: @Composable () -> Unit,
) {
    GlassSurface(modifier.size(size), shape, spec, content = content)
}
