package com.davidbronn.movietmdb.ui

import androidx.compose.runtime.staticCompositionLocalOf

val LocalOnThemeChange = staticCompositionLocalOf<() -> Unit> {
    error("LocalOnThemeChange not provided")
}
