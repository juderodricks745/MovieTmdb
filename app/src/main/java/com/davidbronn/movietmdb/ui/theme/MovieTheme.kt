package com.davidbronn.movietmdb.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun MovieTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        darkColorScheme(
            primary = Color(0xFFB49AFF),
            secondary = Color(0xFFFFE066),
            background = Color(0xFF17171C),
            surface = Color(0xFF292931),
            onBackground = Color(0xFFF5F3EA),
            onSurface = Color(0xFFF5F3EA),
            outline = Color(0xFFDAD7E5),
            error = Color(0xFFFF6B6B),
            onError = Color(0xFF08080C)
        )
    } else {
        lightColorScheme(
            primary = Color(0xFF7950F2),
            secondary = Color(0xFFFFE066),
            background = Color(0xFFF7F4EB),
            surface = Color(0xFFFFFFFF),
            onBackground = Color(0xFF191919),
            onSurface = Color(0xFF191919),
            outline = Color(0xFF191919),
            error = Color(0xFFFA5252),
            onError = Color(0xFFFFFFFF)
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}

fun Modifier.neobrutalistShadow(
    shadowColor: Color,
    offsetX: Dp = 4.dp,
    offsetY: Dp = 4.dp
) = this.drawBehind {
    val pxX = offsetX.toPx()
    val pxY = offsetY.toPx()
    drawRect(
        color = shadowColor,
        topLeft = Offset(pxX, pxY),
        size = size
    )
}
