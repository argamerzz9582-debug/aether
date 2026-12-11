package com.aether.app.data

/** Keep unfinished features out of both the interface and assistant discovery. */
internal object FeatureAvailability {
    /**
     * Aether Glass is now part of the default experience. The renderer still
     * gates itself by platform capability (Android 12+ for frosted glass,
     * Android 13+ for the liquid lens), so older devices keep a fully opaque,
     * readable UI instead of a partial effect.
     */
    const val AETHER_GLASS = true
}
