package com.deyimsandigi.app

import androidx.compose.runtime.Composable
import androidx.compose.ui.window.ComposeUIViewController
import platform.Foundation.NSUserDefaults

private object IosDepo : Depo {
    override fun oku() = NSUserDefaults.standardUserDefaults.stringForKey("favoriler").orEmpty()
    override fun yaz(metin: String) = NSUserDefaults.standardUserDefaults.setObject(metin, "favoriler")
}

/** iOS uygulaması ekranı buradan açar. */
fun MainViewController() = ComposeUIViewController { Tema { App(IosDepo) } }

@Composable
actual fun GeriTusu(geri: () -> Unit) = Unit
