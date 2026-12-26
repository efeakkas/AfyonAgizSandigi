package com.deyimsandigi.app

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Renkler İznik çinilerinden: kobalt mavi, turkuaz ve mercan kırmızısı.
private val acik = lightColorScheme(
    primary = Color(0xFF1D3F94), onPrimary = Color.White,
    secondary = Color(0xFF00707A), tertiary = Color(0xFFB83A24),
    secondaryContainer = Color(0xFFD5E0FA), onSecondaryContainer = Color(0xFF12296A),
    background = Color(0xFFF3F6FB), onBackground = Color(0xFF16203A),
    surface = Color(0xFFF3F6FB), onSurface = Color(0xFF16203A),
    surfaceContainer = Color.White,
    onSurfaceVariant = Color(0xFF515C78), outline = Color(0xFF7A86A3),
)
private val koyu = darkColorScheme(
    primary = Color(0xFF27499F), onPrimary = Color.White,
    secondary = Color(0xFF5CCAD3), tertiary = Color(0xFFFF9B85),
    secondaryContainer = Color(0xFF2B437F), onSecondaryContainer = Color(0xFFDCE6FF),
    background = Color(0xFF0E1526), onBackground = Color(0xFFE5EAF6),
    surface = Color(0xFF0E1526), onSurface = Color(0xFFE5EAF6),
    surfaceContainer = Color(0xFF1A2339),
    onSurfaceVariant = Color(0xFFABB6D0), outline = Color(0xFF7D89A6),
)

@Composable
fun Tema(karanlik: Boolean = isSystemInDarkTheme(), icerik: @Composable () -> Unit) =
    MaterialTheme(colorScheme = if (karanlik) koyu else acik, content = icerik)
