package com.tx24.spicyplayer.ui.components

import androidx.compose.runtime.staticCompositionLocalOf
import com.kyant.backdrop.backdrops.LayerBackdrop

/**
 * What glass surfaces blur and bend. A screen marks its backdrop (background, lyrics) with
 * `Modifier.layerBackdrop(backdrop)` and provides it here; glass without one falls back to its
 * translucent fill. Glass must never sit inside the content it samples.
 */
val LocalBackdrop = staticCompositionLocalOf<LayerBackdrop?> { null }
