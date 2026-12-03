package com.colman.lostfound.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class Spacing(
    val xs: Dp = 4.dp,
    val s: Dp = 8.dp,
    val m: Dp = 12.dp,
    val l: Dp = 16.dp,
    val xl: Dp = 24.dp,
    val xxl: Dp = 32.dp,
)

val LocalSpacing = staticCompositionLocalOf { Spacing() }

val MaterialTheme.spacing: Spacing
    @Composable
    @ReadOnlyComposable
    get() = LocalSpacing.current

/** Maximum content width on wide screens (tablets and landscape). */
val ContentMaxWidth: Dp = 600.dp

/** Minimum accessible touch target size per Material guidelines. */
val MinTouchTarget: Dp = 48.dp

/** Bottom list padding to keep the last row clear of the FloatingActionButton. */
val FabBottomClearance: Dp = 88.dp
