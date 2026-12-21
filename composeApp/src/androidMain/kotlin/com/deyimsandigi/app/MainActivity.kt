package com.deyimsandigi.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        val tercihler = getSharedPreferences("deyim", MODE_PRIVATE)
        val depo = object : Depo {
            override fun oku() = tercihler.getString("favoriler", "").orEmpty()
            override fun yaz(metin: String) = tercihler.edit().putString("favoriler", metin).apply()
        }
        setContent { Tema { App(depo) } }
    }
}

@Composable
actual fun GeriTusu(geri: () -> Unit) = BackHandler(onBack = geri)
