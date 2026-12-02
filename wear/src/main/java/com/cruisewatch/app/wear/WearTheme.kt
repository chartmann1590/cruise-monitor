package com.cruisewatch.app.wear

import androidx.compose.ui.graphics.Color
import androidx.wear.compose.material.Colors

val OceanDeep = Color(0xFF012A4A)
val Teal = Color(0xFF00B4A6)
val Coral = Color(0xFFFF6B57)
val Gold = Color(0xFFFFC94D)

val CruiseWatchWearColors = Colors(
    primary = Teal,
    primaryVariant = OceanDeep,
    secondary = Coral,
    secondaryVariant = Color(0xFFB8442E),
    error = Color(0xFFFF8A80),
    // WO-V13: Wear backgrounds must be pure black (#000000) — OLED power and
    // the Wear App Quality guideline. Component surfaces (chips/cards) keep
    // their dark tints; only the screen background is black.
    background = Color.Black,
    surface = Color(0xFF0C2333),
    onPrimary = Color.Black,
    onSecondary = Color.White,
    onBackground = Color.White,
    onSurface = Color.White,
    onError = Color.Black,
)
